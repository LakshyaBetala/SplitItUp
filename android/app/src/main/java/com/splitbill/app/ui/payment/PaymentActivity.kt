package com.splitbill.app.ui.payment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.splitbill.app.ui.theme.SplitBillAppTheme

/**
 * Placeholder activity to handle incoming UPI deeplinks.
 * This will be expanded with actual payment handling logic.
 */
class PaymentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SplitBillAppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    PaymentScreen()
                }
            }
        }
    }
}

@Composable
private fun PaymentScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Processing UPI payment...",
        style = MaterialTheme.typography.bodyLarge,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun PaymentScreenPreview() {
    SplitBillAppTheme {
        PaymentScreen()
    }
}

