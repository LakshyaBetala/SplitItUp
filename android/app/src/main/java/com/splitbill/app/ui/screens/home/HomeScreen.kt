package com.splitbill.app.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.splitbill.app.ui.components.GlowingActionButton
import com.splitbill.app.ui.components.NeonGlowCard
import com.splitbill.app.ui.components.SecondaryGlassButton
import com.splitbill.app.ui.theme.MintGreen
import com.splitbill.app.ui.theme.NeonPurple
import com.splitbill.app.ui.theme.SoftWhite

@Composable
fun HomeScreen(
    onCaptureReceipt: () -> Unit,
    onCreateGroup: () -> Unit,
    onSeeHistory: () -> Unit
) {
    val upcomingSplits = remember {
        listOf(
            UpcomingSplit(
                title = "Friday Dinner",
                group = "Goa Crew",
                amountPerPerson = "₹850",
                total = "₹4,250",
                due = "Today, 9:00 PM"
            ),
            UpcomingSplit(
                title = "Cab Ride",
                group = "Office Buddies",
                amountPerPerson = "₹210",
                total = "₹840",
                due = "Tomorrow, 11:30 AM"
            ),
            UpcomingSplit(
                title = "Weekend Getaway",
                group = "OG Squad",
                amountPerPerson = "₹1,520",
                total = "₹9,120",
                due = "In 3 days"
            )
        )
    }

    val quickActions = remember {
        listOf(
            QuickAction(
                label = "Scan receipt",
                icon = Icons.Rounded.QrCodeScanner,
                onClick = onCaptureReceipt
            ),
            QuickAction(
                label = "Create split",
                icon = Icons.Rounded.Add,
                onClick = onCaptureReceipt
            ),
            QuickAction(
                label = "New group",
                icon = Icons.Rounded.Group,
                onClick = onCreateGroup
            )
        )
    }

    Surface(
        modifier = Modifier.padding(horizontal = 20.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.35f)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(bottom = 120.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "Good evening,",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SoftWhite.copy(alpha = 0.75f)
                    )
                    Text(
                        text = "Settle everything in a snap ✨",
                        style = MaterialTheme.typography.displaySmall,
                        color = SoftWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item {
                NeonGlowCard(
                    title = "You’re owed",
                    subtitle = "Pending across all groups",
                    accentColor = NeonPurple
                ) {
                    Text(
                        text = "₹2,450.00",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = SoftWhite
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        SecondaryGlassButton(
                            label = "View details",
                            icon = Icons.Rounded.History,
                            onClick = onSeeHistory
                        )
                    }
                }
            }

            item {
                Column {
                    Text(
                        text = "Quick actions",
                        style = MaterialTheme.typography.titleLarge,
                        color = SoftWhite
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        quickActions.forEach { action ->
                            GlowingActionButton(
                                label = action.label,
                                icon = action.icon,
                                modifier = Modifier.weight(1f),
                                onClick = action.onClick
                            )
                        }
                    }
                }
            }

            item {
                Column {
                    Text(
                        text = "Upcoming splits",
                        style = MaterialTheme.typography.titleLarge,
                        color = SoftWhite
                    )
                    Text(
                        text = "Stay ahead with what’s due next",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftWhite.copy(alpha = 0.7f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            items(upcomingSplits) { split ->
                UpcomingSplitCard(split = split, onSettleClick = onSeeHistory)
            }

            item {
                NeonGlowCard(
                    title = "Share & get paid faster",
                    subtitle = "Send stylish UPI reminders with all the details auto-filled.",
                    accentColor = MintGreen
                ) {
                    GlowingActionButton(
                        label = "Share a reminder",
                        icon = Icons.Rounded.Send,
                        onClick = onSeeHistory
                    )
                }
            }
        }
    }
}

@Composable
private fun UpcomingSplitCard(
    split: UpcomingSplit,
    onSettleClick: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
        tonalElevation = 12.dp,
        modifier = Modifier.fillMaxWidth(),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = split.title,
                style = MaterialTheme.typography.titleMedium,
                color = SoftWhite
            )
            Text(
                text = split.group,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftWhite.copy(alpha = 0.75f)
            )
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = "Per person",
                        style = MaterialTheme.typography.labelLarge,
                        color = SoftWhite.copy(alpha = 0.6f)
                    )
                    Text(
                        text = split.amountPerPerson,
                        style = MaterialTheme.typography.titleLarge,
                        color = SoftWhite
                    )
                }
                Column(horizontalAlignment = androidx.compose.ui.Alignment.End) {
                    Text(
                        text = "Total",
                        style = MaterialTheme.typography.labelLarge,
                        color = SoftWhite.copy(alpha = 0.6f)
                    )
                    Text(
                        text = split.total,
                        style = MaterialTheme.typography.titleLarge,
                        color = SoftWhite
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = split.due,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftWhite.copy(alpha = 0.7f)
                )
                SecondaryGlassButton(
                    label = "Settle",
                    icon = Icons.Rounded.Send,
                    onClick = onSettleClick
                )
            }
        }
    }
}

private data class UpcomingSplit(
    val title: String,
    val group: String,
    val amountPerPerson: String,
    val total: String,
    val due: String
)

private data class QuickAction(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val onClick: () -> Unit
)
