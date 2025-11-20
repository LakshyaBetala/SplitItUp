package com.splitbill.app.ui.screens.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.splitbill.app.ui.theme.AquaBlue
import com.splitbill.app.ui.theme.NeonPurple
import com.splitbill.app.ui.theme.SoftWhite

@Composable
fun HistoryScreen() {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Pending", "Settled", "You paid", "You owe")
    val history = remember {
        listOf(
            HistoryItemUi(
                title = "Dinner at Bombay Canteen",
                group = "Goa Crew",
                amount = "₹4,250",
                yourShare = "₹850",
                status = "Pending",
                timestamp = "Today • 8:45 PM"
            ),
            HistoryItemUi(
                title = "Zomato order",
                group = "Roommates",
                amount = "₹920",
                yourShare = "₹460 paid",
                status = "Settled",
                timestamp = "Yesterday • 9:15 PM"
            ),
            HistoryItemUi(
                title = "Fuel & tolls",
                group = "Weekend Getaway",
                amount = "₹2,560",
                yourShare = "₹640 owed",
                status = "Pending",
                timestamp = "Oct 20 • 6:05 PM"
            ),
            HistoryItemUi(
                title = "Office lunch",
                group = "Office Buddies",
                amount = "₹1,280",
                yourShare = "₹0 (company paid)",
                status = "Settled",
                timestamp = "Oct 18 • 1:10 PM"
            )
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 120.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "History",
                    style = MaterialTheme.typography.displaySmall,
                    color = SoftWhite,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Track every split, receipt, and settlement.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftWhite.copy(alpha = 0.75f)
                )
                FilterRow(
                    filters = filters,
                    selectedFilter = selectedFilter,
                    onFilterSelected = { selectedFilter = it }
                )
            }
        }

        items(history) { item ->
            HistoryCard(item)
        }
    }
}

@Composable
private fun FilterRow(
    filters: List<String>,
    selectedFilter: String,
    onFilterSelected: (String) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        filters.forEach { filter ->
            AssistChip(
                onClick = { onFilterSelected(filter) },
                label = {
                    Text(
                        text = filter,
                        style = MaterialTheme.typography.bodySmall
                    )
                },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = if (filter == selectedFilter)
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                    else
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.4f),
                    labelColor = SoftWhite
                )
            )
        }
    }
}

@Composable
private fun HistoryCard(item: HistoryItemUi) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.75f),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleLarge,
                color = SoftWhite
            )
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Group,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Column {
                        Text(
                            text = item.group,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftWhite.copy(alpha = 0.8f)
                        )
                        Text(
                            text = item.timestamp,
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftWhite.copy(alpha = 0.6f)
                        )
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = item.status,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (item.status == "Pending") AquaBlue else SoftWhite.copy(alpha = 0.7f)
                    )
                    Text(
                        text = item.amount,
                        style = MaterialTheme.typography.titleLarge,
                        color = SoftWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            DividerGlow()
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.ReceiptLong,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "Your share: ${item.yourShare}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = SoftWhite
                )
            }
        }
    }
}

@Composable
private fun DividerGlow() {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.6.dp)
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(NeonPurple.copy(alpha = 0f), NeonPurple, AquaBlue.copy(alpha = 0f))
                )
            )
    )
}

private data class HistoryItemUi(
    val title: String,
    val group: String,
    val amount: String,
    val yourShare: String,
    val status: String,
    val timestamp: String
)
