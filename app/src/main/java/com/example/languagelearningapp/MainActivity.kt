package com.example.languagelearningapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.languagelearningapp.model.Word
//import com.example.languagelearningapp.WordAdapter
import com.example.languagelearningapp.model.WordAdapter
import com.example.languagelearningapp.model.WordDatabase
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    private lateinit var db: WordDatabase
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        recyclerView =
            findViewById(R.id.recyclerView)

        db = WordDatabase.getDatabase(this)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        loadWords()

        val dao = db.wordDao()

        if (dao.getAllWords().isEmpty()) {

            dao.insertWord(
                Word(
                    english = "Hello",
                    translation = "Hola",
                    pronunciation = "OH-la",
                    category = "Vocabulary"
                )
            )

            dao.insertWord(
                Word(
                    english = "Thank You",
                    translation = "Gracias",
                    pronunciation = "GRA-see-as",
                    category = "Vocabulary"
                )
            )

            dao.insertWord(
                Word(
                    english = "How are you?",
                    translation = "¿Cómo estás?",
                    pronunciation = "KO-mo es-TAS",
                    category = "Conversation"
                )
            )

            dao.insertWord(
                Word(
                    english = "Good Morning",
                    translation = "Buenos días",
                    pronunciation = "BWE-nos DEE-as",
                    category = "Conversation"
                )
            )
        }

        val words =
            db.wordDao().getAllWords()

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter = WordAdapter(words) { word ->

            db.wordDao().deleteWord(word)

            Toast.makeText(
                this,
                "Word Deleted",
                Toast.LENGTH_SHORT
            ).show()

            recreate()
        }

        findViewById<android.widget.Button>(R.id.btnAdd)
            .setOnClickListener {

                startActivity(
                    Intent(
                        this,
                        AddWordActivity::class.java
                    )
                )
            }

        findViewById<android.widget.Button>(R.id.btnQuiz)
            .setOnClickListener {

                startActivity(
                    Intent(
                        this,
                        QuizActivity::class.java
                    )
                )
            }

    }

    private fun loadWords() {
        val words = db.wordDao().getAllWords()

        recyclerView.adapter = WordAdapter(words) { word ->

            db.wordDao().deleteWord(word)

            Toast.makeText(
                this,
                "Word Deleted",
                Toast.LENGTH_SHORT
            ).show()

            loadWords()
        }
    }

}
