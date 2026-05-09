package com.example.examenlaptops

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.example.examenlaptops.ui.theme.ExamenlaptopsTheme
import com.example.examenlaptops.ui.theme.PantallaLaptops

class MainActivity : ComponentActivity() {

    private val laptopViewModel: ViewModelLaptop by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            ExamenlaptopsTheme {

                Scaffold(

                    modifier = Modifier.fillMaxSize(),

                    topBar = {

                        @OptIn(ExperimentalMaterial3Api::class)

                        CenterAlignedTopAppBar(

                            title = {
                                Text("Control de Laptops")
                            }
                        )
                    }

                ) { paddingInterno ->

                    PantallaLaptops(

                        viewModel = laptopViewModel,

                        modifier = Modifier.padding(paddingInterno)
                    )
                }
            }
        }
    }
}
