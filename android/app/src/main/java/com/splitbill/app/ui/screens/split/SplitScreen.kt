package com.splitbill.app.ui.screens.split

import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.splitbill.app.ui.components.GlowingActionButton
import com.splitbill.app.ui.components.NeonGlowCard
import com.splitbill.app.ui.components.SecondaryGlassButton
import com.splitbill.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplitScreen(
    receiptId: String,
    onNavigateBack: () -> Unit
) {
    var splitType by remember { mutableStateOf<SplitType>(SplitType.Equal) }
    var participants by remember { mutableStateOf(listOf("You", "Friend 1", "Friend 2")) }
    var totalAmount by remember { mutableStateOf(1250.0) }
    var customAmounts by remember { mutableStateOf<Map<String, Double>>(emptyMap()) }

    val perPersonAmount = when (splitType) {
        SplitType.Equal -> totalAmount / participants.size
        SplitType.Custom -> customAmounts[participants.firstOrNull()] ?: 0.0
        SplitType.ItemWise -> totalAmount / participants.size // Simplified
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Split Bill", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                NeonGlowCard(
                    title = "Total Amount",
                    subtitle = "Bill to split",
                    accentColor = NeonPurple
                ) {
                    Text(
                        text = "₹${String.format("%.2f", totalAmount)}",
                        style = MaterialTheme.typography.displayMedium,
                        color = SoftWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            item {
                Text(
                    text = "Split Type",
                    style = MaterialTheme.typography.titleLarge,
                    color = SoftWhite,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SplitTypeChip(
                        label = "Equal",
                        icon = Icons.Rounded.Equalizer,
                        selected = splitType == SplitType.Equal,
                        modifier = Modifier.weight(1f),
                        onClick = { splitType = SplitType.Equal }
                    )
                    SplitTypeChip(
                        label = "Custom",
                        icon = Icons.Rounded.Tune,
                        selected = splitType == SplitType.Custom,
                        modifier = Modifier.weight(1f),
                        onClick = { splitType = SplitType.Custom }
                    )
                    SplitTypeChip(
                        label = "Items",
                        icon = Icons.Rounded.List,
                        selected = splitType == SplitType.ItemWise,
                        modifier = Modifier.weight(1f),
                        onClick = { splitType = SplitType.ItemWise }
                    )
                }
            }

            item {
                Text(
                    text = "Participants (${participants.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = SoftWhite,
                    fontWeight = FontWeight.Bold
                )
            }

            items(participants) { participant ->
                ParticipantCard(
                    name = participant,
                    amount = when (splitType) {
                        SplitType.Equal -> perPersonAmount
                        SplitType.Custom -> customAmounts[participant] ?: 0.0
                        SplitType.ItemWise -> perPersonAmount
                    },
                    isCustom = splitType == SplitType.Custom,
                    onAmountChange = { newAmount ->
                        customAmounts = customAmounts + (participant to newAmount)
                    }
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SecondaryGlassButton(
                        label = "Add Person",
                        icon = Icons.Rounded.PersonAdd,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            participants = participants + "Friend ${participants.size}"
                        }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                NeonGlowCard(
                    title = "Per Person",
                    subtitle = "Amount each person owes",
                    accentColor = MintGreen
                ) {
                    Text(
                        text = "₹${String.format("%.2f", perPersonAmount)}",
                        style = MaterialTheme.typography.displaySmall,
                        color = SoftWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SecondaryGlassButton(
                        label = "Share",
                        icon = Icons.Rounded.Share,
                        modifier = Modifier.weight(1f),
                        onClick = { /* TODO: Share via WhatsApp */ }
                    )
                    GlowingActionButton(
                        label = "Pay via UPI",
                        icon = Icons.Rounded.Payment,
                        modifier = Modifier.weight(1f),
                        onClick = { /* TODO: Open UPI app */ }
                    )
                }
            }
        }
    }
}

@Composable
private fun SplitTypeChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(16.dp),
        color = if (selected) {
            NeonPurple.copy(alpha = 0.3f)
        } else {
            MaterialTheme.colorScheme.surface.copy(alpha = 0.3f)
        },
        onClick = onClick,
        border = androidx.compose.foundation.BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) NeonPurple else Color.White.copy(alpha = 0.2f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) NeonPurple else SoftWhite.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) SoftWhite else SoftWhite.copy(alpha = 0.7f),
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}

@Composable
private fun ParticipantCard(
    name: String,
    amount: Double,
    isCustom: Boolean,
    onAmountChange: (Double) -> Unit
) {
    var editableAmount by remember { mutableStateOf(amount.toString()) }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
        tonalElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = AquaBlue.copy(alpha = 0.3f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Rounded.Person,
                            contentDescription = null,
                            tint = AquaBlue,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftWhite,
                        fontWeight = FontWeight.SemiBold
                    )
                    if (isCustom) {
                        OutlinedTextField(
                            value = editableAmount,
                            onValueChange = {
                                editableAmount = it
                                it.toDoubleOrNull()?.let { onAmountChange(it) }
                            },
                            modifier = Modifier.width(120.dp).padding(top = 4.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = SoftWhite,
                                unfocusedTextColor = SoftWhite.copy(alpha = 0.7f),
                                focusedBorderColor = MintGreen,
                                unfocusedBorderColor = Color.White.copy(alpha = 0.3f)
                            ),
                            shape = RoundedCornerShape(8.dp),
                            singleLine = true
                        )
                    }
                }
            }
            Text(
                text = "₹${String.format("%.2f", amount)}",
                style = MaterialTheme.typography.titleLarge,
                color = if (isCustom) MintGreen else SoftWhite,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

private enum class SplitType {
    Equal, Custom, ItemWise
}
