package com.example.islami.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import com.example.islami.R
import com.example.islami.databinding.FragmentQuranBinding
import com.example.islami.home.adapters.ChaptersAdapter
import com.example.islami.home.model.AppConstants

class QuranFragment : Fragment() {
    lateinit var adapter: ChaptersAdapter
    lateinit var binding: FragmentQuranBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentQuranBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        return
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = ChaptersAdapter(AppConstants.getChapters())
        binding.chapterListRecyclerView.adapter = adapter
    }
}