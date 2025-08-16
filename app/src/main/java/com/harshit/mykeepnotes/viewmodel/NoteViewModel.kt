package com.harshit.mykeepnotes.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harshit.mykeepnotes.model.Note
import com.harshit.mykeepnotes.repository.NoteRepository
import kotlinx.coroutines.launch

// Since we have created a custom Android view model
// Or we can say we have parameters in the view model.
// That accepts a repository and application.
// And in all cases, we need to create a view model factory.
class NoteViewModel(
    app: Application,
    private val noteRepository: NoteRepository) :
    AndroidViewModel(app)
{

    fun addNote(note: Note) =
        viewModelScope.launch {
            noteRepository.insertNote(note)
        }

    fun deleteNote(note: Note) =
        viewModelScope.launch {
            noteRepository.deleteNote(note)
        }

    fun updateNote(note: Note) =
        viewModelScope.launch {
            noteRepository.updateNote(note)
        }

    fun getAllNotes() = noteRepository.getAllNotes()
    fun searchNote(query: String?) = noteRepository.searchNote(query)
}