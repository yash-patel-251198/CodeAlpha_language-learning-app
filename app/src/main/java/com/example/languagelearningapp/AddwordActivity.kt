package com.example.languagelearningapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.languagelearningapp.model.Word
import com.example.languagelearningapp.model.WordDatabase

class AddWordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_word)

        val english =
            findViewById<EditText>(R.id.etEnglish)

        val translation =
            findViewById<EditText>(R.id.etTranslation)

        val pronunciation =
            findViewById<EditText>(R.id.etPronunciation)

        val category =
            findViewById<EditText>(R.id.etCategory)

        findViewById<Button>(R.id.btnSave)
            .setOnClickListener {

                val englishText = english.text.toString().trim()
                val translationText = translation.text.toString().trim()
                val pronunciationText = pronunciation.text.toString().trim()
                val categoryText = category.text.toString().trim()

                if (englishText.isEmpty() ||
                    translationText.isEmpty() ||
                    pronunciationText.isEmpty() ||
                    categoryText.isEmpty()
                ) {

                    Toast.makeText(
                        this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@setOnClickListener
                }

                    val word = Word(
                        english = english.text.toString(),
                        translation = translation.text.toString(),
                        pronunciation = pronunciation.text.toString(),
                        category = category.text.toString()
                    )

                    WordDatabase.Companion
                        .getDatabase(this)
                        .wordDao()
                        .insertWord(word)

                    Toast.makeText(
                        this,
                        "Word Saved",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
            }

    }

    override fun onResume() {
        super.onResume()
    }
}