package com.example.todo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.todoapp.R
import com.example.todoapp.ui.components.DueDatePickerDialog
import com.example.todoapp.ui.components.DueTimePickerDialog
import com.example.todoapp.ui.util.formatDue
import com.example.todoapp.ui.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskScreen(
    vm: TaskViewModel,
    taskId: Int,
    onDone: () -> Unit
) {
    val state by vm.uiState.collectAsState()
    val existing = state.allTasks.find { it.id == taskId }

    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var dueMillis by remember { mutableStateOf(System.currentTimeMillis()) }
    var error by remember { mutableStateOf<String?>(null) }

    // ensure edit values load properly
    LaunchedEffect(existing?.id) {
        title = existing?.title ?: ""
        desc = existing?.description ?: ""
        dueMillis = existing?.dueDateTime ?: System.currentTimeMillis()
    }

    var showDateDialog by remember { mutableStateOf(false) }
    var showTimeDialog by remember { mutableStateOf(false) }

    if (showDateDialog) {
        DueDatePickerDialog(
            initialMillis = dueMillis,
            onDismiss = { showDateDialog = false },
            onConfirm = { pickedDate ->
                dueMillis = pickedDate
                showDateDialog = false
                showTimeDialog = true
            }
        )
    }


    if (showTimeDialog) {
        DueTimePickerDialog(
            initialMillis = dueMillis,
            onDismiss = { showTimeDialog = false },
            onConfirm = { newMillis ->
                dueMillis = newMillis
                showTimeDialog = false
            }
        )
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (existing == null) stringResource(R.string.add_task) else stringResource(
                    R.string.edit_task
                )) }
            )
        }
    ) { pad ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text(stringResource(R.string.title)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = desc,
                onValueChange = { desc = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = formatDue(dueMillis),
                onValueChange = {},
                readOnly = true,
                label = { Text("Due Date & Time") },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    IconButton(onClick = { showDateDialog = true }) {
                        Icon(Icons.Outlined.DateRange, contentDescription = "Pick date")
                    }
                }
            )


            if (error != null) {
                Text(
                    text = error!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }


            Spacer(Modifier.height(16.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        if (title.isBlank()) return@Button


                        val currentTime = System.currentTimeMillis()

                        if (dueMillis <= currentTime) {
                            error = "Please select a future date & time"
                            return@Button
                        }
                        error = null

                        if (existing != null) {
                            vm.updateTask(existing.copy(title = title, description = desc, dueDateTime = dueMillis))
                        } else {
                            vm.addTask(title, desc, dueMillis)
                        }
                        onDone()
                    },
                    modifier = Modifier.weight(1f)
                ) { Text("Save") }

                OutlinedButton(
                    onClick = onDone,
                    modifier = Modifier.weight(1f)
                ) { Text("Cancel") }
            }
        }
    }
}