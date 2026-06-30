package com.example.languagelearningapp


import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.languagelearningapp.model.WordDatabase

class QuizActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_quiz)

        val question =
            findViewById<TextView>(R.id.txtQuestion)

        val answer =
            findViewById<EditText>(R.id.etAnswer)

        val button =
            findViewById<Button>(R.id.btnCheck)

        val words =
            WordDatabase.getDatabase(this)
                .wordDao()
                .getAllWords()

        if (words.isEmpty()) {

            question.text = "No Words Found"
            return
        }

        val word = words[0]

        question.text = word.english

        button.setOnClickListener {

            if (
                answer.text.toString()
                    .equals(
                        word.translation,
                        true
                    )
            ) {

                Toast.makeText(
                    this,
                    "Correct",
                    Toast.LENGTH_SHORT
                ).show()
            } else {

                Toast.makeText(
                    this,
                    "Wrong Answer",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}