package com.splitbill.app.ui.screens.groups

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.splitbill.app.ui.components.GlowingActionButton
import com.splitbill.app.ui.components.SecondaryGlassButton
import com.splitbill.app.ui.theme.SoftWhite

@Composable
fun GroupsScreen() {
    val groups = remember {
        listOf(
            GroupUiModel(
                name = "Goa Crew",
                members = listOf("Aditi", "Karan", "Neha", "Zaira"),
                pendingAmount = "₹1,250",
                lastActivity = "Beach shack dinner • 2h ago"
            ),
            GroupUiModel(
                name = "Office Buddies",
                members = listOf("Rahul", "Simran", "Dev", "Isha", "Vikram"),
                pendingAmount = "₹0",
                lastActivity = "Lunch paid in full • 1d ago"
            ),
            GroupUiModel(
                name = "Roommates",
                members = listOf("You", "Aman", "Ritu"),
                pendingAmount = "₹580",
                lastActivity = "Groceries & utilities • 3d ago"
            )
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        contentPadding = PaddingValues(bottom = 120.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Your circles",
                    style = MaterialTheme.typography.displaySmall,
                    color = SoftWhite,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Manage groups, track contributions, and invite friends.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftWhite.copy(alpha = 0.75f)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GlowingActionButton(
                        label = "Create group",
                        icon = Icons.Rounded.Add,
                        modifier = Modifier.weight(1f),
                        onClick = { /* TODO */ }
                    )
                    SecondaryGlassButton(
                        label = "Join via code",
                        icon = Icons.Rounded.Groups,
                        modifier = Modifier.weight(1f),
                        onClick = { /* TODO */ }
                    )
                }
            }
        }

        items(groups) { group ->
            GroupCard(group = group)
        }
    }
}

@Composable
private fun GroupCard(group: GroupUiModel) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
        tonalElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                androidx.compose.material3.Icon(
                    imageVector = Icons.Rounded.Groups,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Column {
                    Text(
                        text = group.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = SoftWhite
                    )
                    Text(
                        text = "${group.members.size} members • ${group.members.joinToString(limit = 3)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftWhite.copy(alpha = 0.65f)
                    )
                }
            }

            Text(
                text = group.lastActivity,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftWhite.copy(alpha = 0.65f)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Pending",
                        style = MaterialTheme.typography.labelLarge,
                        color = SoftWhite.copy(alpha = 0.65f)
                    )
                    Text(
                        text = group.pendingAmount,
                        style = MaterialTheme.typography.titleLarge,
                        color = SoftWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
                SecondaryGlassButton(
                    label = if (group.pendingAmount == "₹0") "All settled" else "View details",
                    icon = if (group.pendingAmount == "₹0") Icons.Rounded.CheckCircle else Icons.Rounded.History,
                    onClick = { /* TODO */ },
                    modifier = Modifier
                )
            }
        }
    }
}

private data class GroupUiModel(
    val name: String,
    val members: List<String>,
    val pendingAmount: String,
    val lastActivity: String
)
