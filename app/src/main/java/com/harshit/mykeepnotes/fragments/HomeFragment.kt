package com.harshit.mykeepnotes.fragments

import android.os.Bundle
import android.view.*
import androidx.appcompat.widget.SearchView
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.navigation.findNavController
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.harshit.mykeepnotes.R
import com.harshit.mykeepnotes.databinding.FragmentHomeBinding
import com.harshit.mykeepnotes.model.Note
import com.harshit.mykeepnotes.view.NoteAdapter
import com.harshit.mykeepnotes.viewmodel.NoteViewModel

class HomeFragment : Fragment(R.layout.fragment_home){

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var notesViewModel: NoteViewModel
    private lateinit var notesAdapter: NoteAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        notesViewModel = (activity as MainActivity).noteViewModel

        setupRecyclerView()
        //setupMenu()

        binding.fabAddNote.setOnClickListener {
            it.findNavController().navigate(R.id.action_homeFragment_to_newNoteFragment)
        }
    }

    private fun setupRecyclerView() {
        notesAdapter = NoteAdapter()
        binding.recyclerView.apply {
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
            setHasFixedSize(true)
            adapter = notesAdapter
        }

        notesViewModel.getAllNotes().observe(viewLifecycleOwner) { notes ->
            notesAdapter.differ.submitList(notes)
            updateUI(notes)
        }
    }

    private fun updateUI(notes: List<Note>?) {
        if (notes.isNullOrEmpty()) {
            binding.cardView.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.cardView.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }
    }

//    private fun searchNote(query: String?) {
//        val searchQuery = "%$query%"
//        notesViewModel.searchNote(searchQuery).observe(viewLifecycleOwner) { list ->
//            notesAdapter.differ.submitList(list)
//        }
//    }


//    private fun setupMenu() {
//        requireActivity().addMenuProvider(object : MenuProvider {
//            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
//                menuInflater.inflate(R.menu.home_menu, menu)
//                val searchItem = menu.findItem(R.id.menu_search)
//                val searchView = searchItem.actionView as SearchView
//                searchView.isSubmitButtonEnabled = false
//                searchView.setOnQueryTextListener(this@HomeFragment)
//            }
//
//            override fun onMenuItemSelected(menuItem: MenuItem): Boolean = false
//        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
//    }

//    override fun onQueryTextSubmit(query: String?): Boolean {
//        searchNote(query)
//        return true
//    }
//
//    override fun onQueryTextChange(newText: String?): Boolean {
//        searchNote(newText)
//        return true
//    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


