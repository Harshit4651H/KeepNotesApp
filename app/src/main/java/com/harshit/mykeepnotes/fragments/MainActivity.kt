package com.harshit.mykeepnotes.fragments

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.harshit.mykeepnotes.R
import com.harshit.mykeepnotes.database.NoteDatabase
import com.harshit.mykeepnotes.databinding.ActivityMainBinding
import com.harshit.mykeepnotes.model.Note
import com.harshit.mykeepnotes.repository.NoteRepository
import com.harshit.mykeepnotes.viewmodel.NoteViewModel
import com.harshit.mykeepnotes.viewmodel.NoteViewModelFactory

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var noteViewModel : NoteViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        setUpViewModel()

    }

    private fun setUpViewModel() {
        val noteRepository = NoteRepository(NoteDatabase(this))

        val viewModelProviderFactory = NoteViewModelFactory(application, noteRepository)

        noteViewModel = ViewModelProvider(this, viewModelProviderFactory)
            .get(NoteViewModel::class.java)

    }
}
