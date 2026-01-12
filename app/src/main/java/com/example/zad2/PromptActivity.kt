package com.example.zad2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.zad2.KEY_EXTRA_ANSWER
import com.example.zad2.KEY_EXTRA_ANSWER_SHOWN

import com.example.zad2.ui.theme.Zad2Theme

class PromptActivity : ComponentActivity() {

    private var answerShown: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // jeśli ktoś wróci bez pokazania odpowiedzi -> RESULT_CANCELED
        setResult(Activity.RESULT_CANCELED)

        val correctAnswer: Boolean = intent.getBooleanExtra(KEY_EXTRA_ANSWER, false)

        setContent {
            Zad2Theme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    PromptScreen(
                        correctAnswer = correctAnswer,
                        onShowAnswer = {
                            answerShown = true

                            // ✅ ustawiamy wynik powrotu dopiero gdy pokazano odpowiedź
                            val resultIntent = Intent().apply {
                                putExtra(KEY_EXTRA_ANSWER_SHOWN, true)
                            }
                            setResult(Activity.RESULT_OK, resultIntent)
                        },
                        onBackToQuiz = { finish() }
                    )
                }
            }
        }
    }
}

@Composable
private fun PromptScreen(
    correctAnswer: Boolean,
    onShowAnswer: () -> Unit,
    onBackToQuiz: () -> Unit
) {
    var showAnswer by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Czy na pewno chcesz zobaczyć odpowiedź?")
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                showAnswer = true
                onShowAnswer()
            },
            modifier = Modifier.width(200.dp)
        ) {
            Text("Pokaż odpowiedź")
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (showAnswer) {
            Text(text = if (correctAnswer) "PRAWDA" else "FAŁSZ")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onBackToQuiz,
            modifier = Modifier.width(200.dp)
        ) {
            Text("Wróć do quizu")
        }
    }
}
