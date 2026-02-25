package com.example.islami.home.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.islami.databinding.ItemChapterBinding
import com.example.islami.home.model.Chapter

class ChaptersAdapter(val chapters: List<Chapter>) : RecyclerView.Adapter<ChaptersAdapter.ChapterViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChapterViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemChapterBinding.inflate(inflater,parent,false)
        return ChapterViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ChapterViewHolder,
        position: Int
    ) {
        val item = chapters[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int {
        return chapters.size
    }

    class ChapterViewHolder(val binding: ItemChapterBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(chapter: Chapter){
            binding.chapterOrderTv.text = "${chapter.order}"
            binding.chapterTitleEnTv.text = "${chapter.titleEn}"
            binding.chapterTitleArTv.text = "${chapter.titleAr}"
            binding.chapterVersesLengthTv.text = "${chapter.versesLength} Verses"
        }
    }
}