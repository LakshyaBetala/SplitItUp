package com.splitbill.app.ui.screens.receipt

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.splitbill.app.data.local.entities.ReceiptEntity
import com.splitbill.app.data.local.entities.ReceiptItem
import com.splitbill.app.data.repository.ReceiptRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ReceiptCaptureViewModel @Inject constructor(
    application: Application,
    private val receiptRepository: ReceiptRepository
) : AndroidViewModel(application) {

    private val textRecognizer by lazy {
        TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    }

    private val _uiState = MutableStateFlow(ReceiptCaptureUiState())
    val uiState: StateFlow<ReceiptCaptureUiState> = _uiState.asStateFlow()

    fun onImageCaptured(uri: Uri) {
        _uiState.update { it.copy(capturedImageUri = uri, errorMessage = null) }
        processReceipt(uri)
    }

    fun resetResult() {
        _uiState.update { it.copy(receiptId = null, totalAmount = null, items = emptyList()) }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private fun processReceipt(uri: Uri) {
        viewModelScope.launch {
            _uiState.update { it.copy(isProcessing = true, errorMessage = null) }
            val appContext = getApplication<Application>()

            try {
                val receiptId = UUID.randomUUID().toString()
                val inputImage = withContext(Dispatchers.IO) {
                    InputImage.fromFilePath(appContext, uri)
                }

                val visionText = textRecognizer.process(inputImage).await()
                val parsedResult = parseReceiptText(visionText.text)

                val imagePath = copyImageToInternalStorage(receiptId, uri)

                val entity = ReceiptEntity(
                    id = receiptId,
                    userId = LOCAL_USER_ID,
                    totalAmount = parsedResult.totalAmount,
                    items = parsedResult.items.map {
                        ReceiptItem(
                            name = it.name,
                            price = it.price,
                            quantity = it.quantity
                        )
                    },
                    merchantName = parsedResult.merchantName,
                    imagePath = imagePath,
                    createdAt = parsedResult.createdAt
                )

                receiptRepository.saveReceipt(entity)

                _uiState.update {
                    it.copy(
                        isProcessing = false,
                        totalAmount = parsedResult.totalAmount,
                        items = parsedResult.items,
                        merchantName = parsedResult.merchantName,
                        receiptId = receiptId
                    )
                }
            } catch (ex: Exception) {
                _uiState.update {
                    it.copy(
                        isProcessing = false,
                        errorMessage = ex.message ?: "Failed to process receipt"
                    )
                }
            }
        }
    }

    private suspend fun copyImageToInternalStorage(receiptId: String, uri: Uri): String? =
        withContext(Dispatchers.IO) {
            val context = getApplication<Application>()
            val contentResolver = context.contentResolver
            val dir = File(context.filesDir, "receipts").apply { if (!exists()) mkdirs() }

            val mimeType = contentResolver.getType(uri) ?: "image/jpeg"
            val extension = when {
                mimeType.contains("png") -> "png"
                mimeType.contains("webp") -> "webp"
                else -> "jpg"
            }

            val destFile = File(dir, "$receiptId.$extension")
            contentResolver.openInputStream(uri)?.use { inputStream ->
                FileOutputStream(destFile).use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            } ?: return@withContext null

            destFile.absolutePath
        }

    private fun parseReceiptText(text: String): ParsedReceipt {
        val lines = text
            .lines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        val merchantName = lines.firstOrNull()
        val items = mutableListOf<ReceiptItemData>()
        val pricePattern = Regex("([₹Rs\\.\\s]*)?(\\d+[\\d,]*\\.?\\d{0,2})$")
        val totalKeywords = listOf("total", "grand total", "amount due", "balance")

        var detectedTotal: Double? = null

        lines.forEach { line ->
            val lower = line.lowercase()
            val matcher = pricePattern.find(line)

            if (matcher != null) {
                val price = matcher.groupValues[2].replace(",", "").toDoubleOrNull()

                if (price != null) {
                    val namePart = line.substring(0, matcher.range.first).trim()

                    if (totalKeywords.any { lower.contains(it) }) {
                        detectedTotal = price
                    } else if (namePart.length > 1) {
                        items.add(
                            ReceiptItemData(
                                name = namePart,
                                price = price,
                                quantity = 1
                            )
                        )
                    }
                }
            }
        }

        if (detectedTotal == null) {
            detectedTotal = items.maxOfOrNull { it.price }
        }

        val total = detectedTotal ?: 0.0

        return ParsedReceipt(
            totalAmount = total,
            items = items,
            merchantName = merchantName,
            createdAt = java.util.Date()
        )
    }

    override fun onCleared() {
        textRecognizer.close()
        super.onCleared()
    }

    companion object {
        private const val LOCAL_USER_ID = "local-user"
    }
}

data class ReceiptCaptureUiState(
    val isProcessing: Boolean = false,
    val errorMessage: String? = null,
    val capturedImageUri: Uri? = null,
    val totalAmount: Double? = null,
    val merchantName: String? = null,
    val items: List<ReceiptItemData> = emptyList(),
    val receiptId: String? = null
)

data class ReceiptItemData(
    val name: String,
    val price: Double,
    val quantity: Int = 1
)

private data class ParsedReceipt(
    val totalAmount: Double,
    val items: List<ReceiptItemData>,
    val merchantName: String?,
    val createdAt: java.util.Date
)

