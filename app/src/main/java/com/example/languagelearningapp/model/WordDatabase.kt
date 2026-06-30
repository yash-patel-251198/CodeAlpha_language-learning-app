package com.example.languagelearningapp.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Word::class],
    version = 1
)
abstract class WordDatabase : RoomDatabase() {

    abstract fun wordDao(): WordDao

    companion object {

        private var INSTANCE: WordDatabase? = null

        fun getDatabase(context: Context): WordDatabase {

            if (INSTANCE == null) {

                INSTANCE = Room.databaseBuilder(
                    context,
                    WordDatabase::class.java,
                    "language_db"
                ).allowMainThreadQueries()
                    .build()
            }

            return INSTANCE!!
        }
    }
}