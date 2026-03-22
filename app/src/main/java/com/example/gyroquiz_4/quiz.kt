package com.example.gyroquiz_4

import android.R.attr.id
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.nio.file.WatchEvent

@Composable
fun quiz(viewmodel: Quizviewmodel) {
    var correctstate by remember { mutableStateOf(0) }
    var time by remember { mutableStateOf(0.0f) }
    var nowtestquestion by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (nowtestquestion+1>viewmodel.testquiz.size){
            viewmodel.nowpage="total"
        }else{
            if (correctstate==0){
                Text(viewmodel.testquiz[nowtestquestion].content)
                Text(viewmodel.score.toString())
                viewmodel.testquiz[nowtestquestion].options.forEachIndexed { index, options ->
                    fakebutton(cornerRadiusDp = 12, viewModel = viewmodel, onClick = {
                        if (viewmodel.testquiz[nowtestquestion].correctAnswer.any{it==index}){
                            viewmodel.upscore(viewmodel.testquiz[nowtestquestion].difficulty)
                            correctstate=1
                        }else{
                            viewmodel.upscore("penalty")
                            correctstate=2
                        }
                    }) {
                        Card(
                            modifier = Modifier
                                .height(80.dp)
                                .width(350.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text(options.title)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.padding(5.dp))
                }
            }else if(correctstate==1){
                Text("正確")
                LinearProgressIndicator(
                    progress = time,
                    modifier = Modifier.fillMaxWidth().padding(10.dp)
                )
                LaunchedEffect(Unit) {
                    for(i in 0..100){
                        delay(10)
                        time+=0.01f
                    }
                    time=0.0f
                    correctstate=0
                    nowtestquestion+=1
                }
            }else{
                Text("錯誤")
                LinearProgressIndicator(
                    progress = time,
                    modifier = Modifier.fillMaxWidth().padding(10.dp)
                )
                LaunchedEffect(Unit) {
                    for(i in 0..100){
                        delay(10)
                        time+=0.01f
                    }
                    time=0.0f
                    correctstate=0
                    nowtestquestion+=1
                }
            }
        }

    }
}