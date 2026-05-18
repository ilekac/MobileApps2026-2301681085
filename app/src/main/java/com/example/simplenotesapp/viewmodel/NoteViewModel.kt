package com.example.simplenotesapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.simplenotesapp.data.Note
import com.example.simplenotesapp.data.NoteRepository

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = NoteRepository(application)

    // Списъкът от бележки, който екранът ще "слуша" за промени
    private val _allNotes = MutableLiveData<List<Note>>()
    val allNotes: LiveData<List<Note>> = _allNotes

    // Метод за обновяване (зареждане) на бележките от базата данни
    fun refreshNotes() {
        _allNotes.value = repository.getAllNotes()
    }

    // Метод за добавяне на нова бележка
    fun addNote(title: String, content: String): Boolean {
        val success = repository.insertNote(title, content)
        if (success) {
            refreshNotes() // Презареждаме списъка, за да се появи новата бележка веднага
        }
        return success
    }
}