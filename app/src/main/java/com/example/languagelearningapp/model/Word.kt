package com.example.languagelearningapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class Word(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val english: String,

    val translation: String,

    val pronunciation: String,

    val category: String
)