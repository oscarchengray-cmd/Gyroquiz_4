package com.example.gyroquiz_4

import android.provider.MediaStore
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun home(viewmodel: Quizviewmodel) {
    var context = LocalContext.current
    val label = remember { mutableListOf("簡單", "普通", "困難") }
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Gyro Quiz") },
            actions = {
                IconButton(
                    onClick = {
                        viewmodel.nowpage = "history"
                        viewmodel.downhistory()
                        Log.d("test", viewmodel.historylist.toString())
                    },
                ) {
                    Image(painter = painterResource(R.drawable.outline_history_24), null)
                }
            }
        )
    }
    ) { innerpadding ->
        innerpadding
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = viewmodel.totalquiestion,
                onValueChange = { viewmodel.totalquiestion = it },
                label = { Text("題目數量") },
            )
            Row() {
                label.forEachIndexed { index, string ->
                    fakebutton(onClick = {
                        if (viewmodel.selectdifficult[index] == "") viewmodel.selectdifficult[index] =
                            string else viewmodel.selectdifficult[index] = ""
                    }, viewModel = viewmodel) {
                        OutlinedButton(
                            onClick = {},
                            colors = ButtonDefaults.outlinedButtonColors(if (viewmodel.selectdifficult[index] == "") Color.Transparent else Color.Gray)
                        ) {
                            Text(string)
                        }
                    }

                }
            }
            fakebutton(onClick = {}, viewModel = viewmodel) {
                fakebutton(viewmodel, onClick = {
                    if (viewmodel.totalquiestion == "" || (viewmodel.selectdifficult[0] == "" && viewmodel.selectdifficult[1] == "" && viewmodel.selectdifficult[2] == "")) {
                        Toast.makeText(context, "格式錯誤", Toast.LENGTH_SHORT).show()
                    } else {
                        viewmodel.preparequiestion()
                    }
                }) {
                    OutlinedButton(onClick = {}) {
                            Text("開始遊戲")
                    }
                }

            }

        }
    }
}