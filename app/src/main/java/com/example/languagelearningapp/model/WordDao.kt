package com.example.languagelearningapp.model

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WordDao {

    @Insert
    fun insertWord(word: Word)

    @Delete
    fun deleteWord(word: Word)

    @Query("SELECT * FROM words")
    fun getAllWords(): List<Word>
}