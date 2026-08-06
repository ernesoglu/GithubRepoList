package com.ergul.practice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ergul.practice.feature.repolist.RepoListViewModel
import com.ergul.practice.feature.repolist.RepoListScreen
import com.ergul.practice.ui.theme.PracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTheme {
                Surface(modifier = Modifier.fillMaxSize()) { 
                    RepoListScreen(viewModel = viewModel(factory = RepoListViewModel.Factory))
                }
            }
        }
    }
}