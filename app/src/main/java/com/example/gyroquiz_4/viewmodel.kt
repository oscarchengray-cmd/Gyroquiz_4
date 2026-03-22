package com.example.gyroquiz_4

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.geometry.Offset
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.RequestBody.Companion.toRequestBody
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.collections.emptyList

data class quizdata(
    val info: info,
    val score: score,
    val data: List<data>
)

data class info(
    val name: String,
    val info: String,
    val version: String,
    val author: List<String>
)

data class score(
    val easy: Int,
    val medium: Int,
    val hard: Int,
    val penalty: Int
)

data class data(
    val id: Int,
    val content: String,
    val difficulty: String,
    val options: List<options>,
    val correctAnswer: List<Int>
)

data class options(
    val id: Int,
    val title: String
)

data class historydata(
    val id: Int,
    val score: Int,
    val createAt: String
)

class Quizviewmodel(application: Application) : AndroidViewModel(application) {

    var nowpage by mutableStateOf("home")
    var cursor by mutableStateOf(Offset.Zero)
    var totalquiestion by mutableStateOf("")
    var selectdifficult = mutableStateListOf("", "", "")
    var question by mutableStateOf<quizdata?>(null)
    var testquiz: List<data> by mutableStateOf(emptyList())
    var score by mutableStateOf(0)
    var historylist by mutableStateOf<List<historydata>?>(null)
    init {
        viewModelScope.launch(Dispatchers.IO) {
            var request =
                okhttp3.Request.Builder().url("https://gyro-api.skills.eliaschen.dev/api/data")
                    .get().build()
            try {
                OkHttpClient().newCall(request).execute().use { response ->
                    val responsebody = response.body.string()
                    if (response.isSuccessful) {
                        question = Gson().fromJson(responsebody, quizdata::class.java)
                    }
                }
            } catch (e: Exception) {
                println(e)
            }
        }
        downhistory()
    }

    fun preparequiestion() {
        val diffmap = mapOf(
            "簡單" to "easy",
            "普通" to "medium",
            "困難" to "hard"
        )
        val targets = selectdifficult.map { diffmap[it] }
        testquiz = question?.data?.filter { it.difficulty in targets }?.shuffled()
            ?.take(totalquiestion.toInt())!!
        nowpage = "quiz"
    }

    fun upscore(difficulty: String) {
        when (difficulty) {
            "easy" -> score += question?.score?.easy!!
            "medium" -> score += question?.score?.medium!!
            "hard" -> score += question?.score?.hard!!
            "penalty" -> score += question?.score?.penalty!!
        }
    }

    fun gettime(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        return sdf.format(Date())
    }

    fun uphistory() {
        viewModelScope.launch(Dispatchers.IO) {
            val jsonstring = Gson().toJson(historydata(id = 123, score = score, createAt = gettime()))
            var result = okhttp3.Request.Builder()
                .url("https://gyro-api.skills.eliaschen.dev/api/records/post")
                .post(jsonstring.toRequestBody("application/json; charset=utf-8".toMediaType())).build()
            try {
                OkHttpClient().newCall(result).execute().use { response ->
                    print(response.isSuccessful)
                }
            }catch (e: Exception){
                print(e)
            }
        }
    }

    fun downhistory() {
        Log.d("test","is call")
        viewModelScope.launch(Dispatchers.IO){
            var request=okhttp3.Request.Builder().url("https://gyro-api.skills.eliaschen.dev/api/records").get().build()
            try {
                OkHttpClient().newCall(request).execute().use { response ->
                    val responsebody=response.body.string()
                    if (response.isSuccessful){
                        historylist= Gson().fromJson(responsebody, object : TypeToken<List<historydata>>() {}.type)
                        Log.d("test", historylist.toString())
                    }
                    Log.d("test", responsebody)
                }
            }catch (e: Exception){
                print(e)
            }
        }
    }
}