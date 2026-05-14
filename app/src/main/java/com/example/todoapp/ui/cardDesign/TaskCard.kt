package com.example.todoapp.ui.cardDesign

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.todoapp.data.local.entity.TaskEntity
import com.example.todoapp.ui.util.formatDue

@Composable
fun TaskCard(
    task: TaskEntity,
    onToggle: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val overdue = !task.isCompleted && task.dueDateTime < System.currentTimeMillis()


    val currentTime = System.currentTimeMillis()

    val isOverdue = task.dueDateTime < currentTime


    val containerColor = when {
        task.isCompleted -> MaterialTheme.colorScheme.surfaceVariant
        isOverdue -> MaterialTheme.colorScheme.errorContainer
        else -> MaterialTheme.colorScheme.surface
    }

    Card(
        modifier = Modifier.Companion.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = MaterialTheme.shapes.large
    ) {
        Row(
            modifier = Modifier.Companion.padding(14.dp),
            verticalAlignment = Alignment.Companion.Top
        ) {
            // checkbox in FRONT
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onToggle() },
                modifier = Modifier.Companion.padding(top = 2.dp)
            )

            Spacer(Modifier.Companion.width(10.dp))

            Column(Modifier.Companion.weight(1f)) {

                // Title
                Row(verticalAlignment = Alignment.Companion.CenterVertically) {
                    Icon(
                        Icons.Outlined.TaskAlt, contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.Companion.width(8.dp))
                    Text(
                        task.title,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Companion.Ellipsis
                    )
                }

                // Description
                if (task.description.isNotBlank()) {
                    Spacer(Modifier.Companion.height(6.dp))
                    Text(
                        task.description,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Companion.Ellipsis
                    )
                }

                Spacer(Modifier.Companion.height(8.dp))

                // Due Date
                Row(verticalAlignment = Alignment.Companion.CenterVertically) {
                    Icon(
                        Icons.Outlined.CalendarMonth, contentDescription = null,
                        tint = if (overdue) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary
                    )
                    Spacer(Modifier.Companion.width(8.dp))
                    Text(
                        "Due: ${formatDue(task.dueDateTime)}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(Modifier.Companion.height(10.dp))

                // Icons
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FilledTonalButton(onClick = onEdit) {
                        Icon(Icons.Outlined.Edit, contentDescription = null)
                        Spacer(Modifier.Companion.width(6.dp))
                        Text("Edit")
                    }
                    OutlinedButton(onClick = onDelete) {
                        Icon(Icons.Outlined.Delete, contentDescription = null)
                        Spacer(Modifier.Companion.width(6.dp))
                        Text("Delete")
                    }
                }
            }
        }
    }
}