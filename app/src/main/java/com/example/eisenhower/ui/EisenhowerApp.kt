package com.example.eisenhower.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.eisenhower.data.AppContainer
import com.example.eisenhower.data.Quadrant
import com.example.eisenhower.ui.screens.MainScreen
import com.example.eisenhower.ui.screens.TaskEditorScreen
import com.example.eisenhower.ui.viewmodel.TaskViewModel

object Routes {
    const val HOME = "home"
    const val TASK = "task?taskId={taskId}&quadrant={quadrant}"

    fun task(taskId: Long = -1L, quadrant: Quadrant = Quadrant.DO_FIRST): String =
        "task?taskId=$taskId&quadrant=${quadrant.ordinal}"
}

@Composable
fun EisenhowerApp(container: AppContainer) {
    val viewModel: TaskViewModel = viewModel(factory = TaskViewModel.factory(container))
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            MainScreen(
                viewModel = viewModel,
                onAddTask = { quadrant -> navController.navigate(Routes.task(quadrant = quadrant)) },
                onEditTask = { task ->
                    navController.navigate(Routes.task(taskId = task.id, quadrant = task.quadrant))
                }
            )
        }

        composable(
            route = Routes.TASK,
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.LongType
                    defaultValue = -1L
                },
                navArgument("quadrant") {
                    type = NavType.IntType
                    defaultValue = Quadrant.DO_FIRST.ordinal
                }
            )
        ) { entry ->
            val taskId = entry.arguments?.getLong("taskId") ?: -1L
            val quadrantOrdinal = entry.arguments?.getInt("quadrant") ?: 0
            TaskEditorScreen(
                viewModel = viewModel,
                taskId = taskId,
                initialQuadrant = Quadrant.entries.getOrElse(quadrantOrdinal) { Quadrant.DO_FIRST },
                onDone = { navController.popBackStack() }
            )
        }
    }
}