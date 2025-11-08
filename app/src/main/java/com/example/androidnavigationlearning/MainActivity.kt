package com.example.androidnavigationlearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.androidnavigationlearning.Nav.Destination
import com.example.androidnavigationlearning.Screens.ScreenA
import com.example.androidnavigationlearning.Screens.ScreenB
import com.example.androidnavigationlearning.Screens.ScreenC
import com.example.androidnavigationlearning.ui.theme.AndroidNavigationLearningTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidNavigationLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                     val navController = rememberNavController()

                    NavHost(
                        modifier = Modifier.padding(innerPadding),
                        navController = navController, startDestination = Destination.ScreenA)
                    {
                        composable<Destination.ScreenA> {
                            ScreenA(
                                onClick = { navController.navigate(Destination.ScreenB) },
                                onOpenC = { id -> navController.navigate(Destination.ScreenC(id)) }
                            )
                        }

                        composable <Destination.ScreenB>{
                            ScreenB  {  navController.popBackStack() }
                        }

                        composable<Destination.ScreenC> { backStackEntry ->
                            val args = backStackEntry.toRoute<Destination.ScreenC>()
                            ScreenC(id = args.id) { navController.navigateUp() }
                        }
                    }

                }
            }
        }
    }
}







@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column {
        Text(
            text = "Hello $name!",
            style = MaterialTheme.typography.headlineMedium,
            modifier = modifier.padding(16.dp)
        )

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AndroidNavigationLearningTheme {
        Greeting("Android")
    }
}