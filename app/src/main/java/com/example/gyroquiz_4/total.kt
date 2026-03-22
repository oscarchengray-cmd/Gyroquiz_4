package com.example.gyroquiz_4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.LineHeightStyle

@Composable
fun total(viewmodel: Quizviewmodel) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        viewmodel.uphistory()
        Text("遊戲結束")
        Text(viewmodel.score.toString())
        fakebutton(viewmodel, onClick = { viewmodel.nowpage = "home" }) {
            OutlinedButton(onClick = {}) {
                Text("回主畫面")
            }
        }
    }
}