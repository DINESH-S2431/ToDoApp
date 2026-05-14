package com.example.todoapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.todo.ui.screens.AddEditTaskScreen
import com.example.todoapp.ui.screens.TaskListScreen
import com.example.todoapp.ui.screens.TodoOnlyScreen
import com.example.todoapp.ui.viewmodel.TaskViewModel

sealed class Route(val path: String) {
    data object All : Route("all")
    data object Todo : Route("todo")
    data object Add : Route("add?taskId={taskId}") {
        fun create(taskId: Int? = null) = "add?taskId=${taskId ?: -1}"
    }
}

@Composable
fun AppNavGraph(vm: TaskViewModel) {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Route.All.path) {

        composable(Route.All.path) {
            TaskListScreen(
                vm = vm,
                onAdd = { nav.navigate(Route.Add.create()) },
                onEdit = { id -> nav.navigate(Route.Add.create(id)) },
                onGoTodo = { nav.navigate(Route.Todo.path) }
            )
        }

        composable(Route.Todo.path) {
            TodoOnlyScreen(
                vm = vm,
                onBack = { nav.popBackStack() }
            )
        }

        composable(
            route = Route.Add.path,
            arguments = listOf(navArgument("taskId") {
                type = NavType.IntType
                defaultValue = -1
            })
        ) { backStack ->
            val taskId = backStack.arguments?.getInt("taskId") ?: -1
            AddEditTaskScreen(
                vm = vm,
                taskId = taskId,
                onDone = { nav.popBackStack() }
            )
        }
    }
}