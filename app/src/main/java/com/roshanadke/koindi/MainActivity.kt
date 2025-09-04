package com.roshanadke.koindi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.roshanadke.koindi.ui.AuthViewModel
import com.roshanadke.koindi.ui.theme.KoinDITheme
import org.koin.androidx.viewmodel.ext.android.getViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KoinDITheme {

                val viewModel = getViewModel<AuthViewModel>()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                ) { innerPadding ->

                    if (uiState.isLoading) {
                        Text(text = "Loading...", modifier = Modifier.padding(innerPadding))
                    } else if (uiState.error.isNotEmpty()) {
                        Text(
                            text = "Error: ${uiState.error}",
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        Column(modifier = Modifier.padding(innerPadding)) {
                            Text(
                                text = "Name: ${uiState.name}\n",
                            )

                            Text(
                                text = "Address: ${uiState.address}\n",
                            )
                        }
                    }

                }
            }
        }
    }
}
