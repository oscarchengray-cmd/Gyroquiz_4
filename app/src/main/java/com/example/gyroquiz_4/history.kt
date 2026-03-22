package com.example.gyroquiz_4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun history(viewmodel: Quizviewmodel) {
    var scroll = rememberScrollState()
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("hitory") },
            navigationIcon = {
                IconButton(onClick = {
                    viewmodel.nowpage = "home"
                }) { Icon(Icons.Default.ArrowBack, null) }
            })
    }) { innerpadding ->
        innerpadding
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(innerpadding)
            .verticalScroll(scroll)) {
            viewmodel.historylist?.forEachIndexed { index, string ->
                Card(modifier = Modifier
                    .height(80.dp)
                    .fillMaxWidth()
                    .padding(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(string.score.toString())
                        Text(string.createAt)
                    }
                }
            }
        }

    }
}