package com.harshit.mykeepnotes.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.harshit.mykeepnotes.repository.NoteRepository

// This view model factory Handle the interaction
// between view and the repository.
// Because We are not going to directly
// create an instance of Note Viewmodel
// So we need to interact With this ViewModel factory.
class NoteViewModelFactory(
    val app: Application,
    private val noteRepository: NoteRepository
) : ViewModelProvider.Factory

{

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return NoteViewModel(app, noteRepository) as T
    }

}