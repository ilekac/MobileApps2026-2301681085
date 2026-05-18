package com.example.simplenotesapp.data

import android.content.Context

class NoteRepository(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    // Метод за добавяне на бележка чрез репозиториума
    fun insertNote(title: String, content: String): Boolean {
        val result = dbHelper.addNote(title, content)
        return result != -1L // Връща true, ако записът е успешен
    }

    // Метод за извличане на всички бележки
    fun getAllNotes(): List<Note> {
        return dbHelper.getAllNotes()
    }
}