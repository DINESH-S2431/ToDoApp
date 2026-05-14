package com.example.todoapp.ui.cardDesign

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todoapp.data.local.entity.TaskEntity
import com.example.todoapp.ui.util.formatDue

@Composable
fun SimpleTaskCard(task: TaskEntity) {

    Card(
        modifier = Modifier.Companion.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.Companion.padding(16.dp)) {

            // Title
            Row {
                Icon(
                    Icons.Outlined.TaskAlt,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.Companion.width(8.dp))
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            //Description
            if (task.description.isNotBlank()) {
                Spacer(Modifier.Companion.height(6.dp))
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Due date
            Spacer(Modifier.Companion.height(8.dp))
            Row {
                Icon(
                    Icons.Outlined.CalendarMonth,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
                Spacer(Modifier.Companion.width(6.dp))
                Text(
                    text = "Due: ${formatDue(task.dueDateTime)}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}