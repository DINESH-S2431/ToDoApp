package com.example.todoapp

import com.example.todoapp.di.AppContainer
import com.example.todoapp.navigation.AppNavGraph
import com.example.todoapp.ui.theme.ToDoAppTheme
import com.example.todoapp.ui.viewmodel.TaskViewModel
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    private lateinit var container: AppContainer
    private var isLoading = true

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        container = AppContainer(applicationContext)


        // Keep splash visible while loading
        splashScreen.setKeepOnScreenCondition {
            isLoading
        }

        // Simulate delay (like loading data)
        CoroutineScope(Dispatchers.Main).launch{
            delay(1000)   // 2 seconds delay
            isLoading = false
        }


        setContent {
            ToDoAppTheme {
                // simple ViewModel factory inline
                val vm: TaskViewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return TaskViewModel(container.repository) as T
                    }
                })
                AppNavGraph(vm)
            }
        }
        Log.d("LIFECYCLE", "onCreate called")
    }



    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "onDestroy called")
    }

}

