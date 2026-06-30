package com.example.languagelearningapp.model

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.languagelearningapp.R

class WordAdapter(
    private val list: List<Word>,
    private val onDeleteClick: (Word) -> Unit
) : RecyclerView.Adapter<WordAdapter.WordViewHolder>() {

    class WordViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val english: TextView =
            itemView.findViewById(R.id.txtEnglish)

        val translation: TextView =
            itemView.findViewById(R.id.txtTranslation)

        val pronunciation: TextView =
            itemView.findViewById(R.id.txtPronunciation)

        val btnDelete: Button =
            itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WordViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_word,
                parent,
                false
            )

        return WordViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: WordViewHolder,
        position: Int
    ) {

        val word = list[position]

        holder.english.text = word.english
        holder.translation.text = word.translation
        holder.pronunciation.text = word.pronunciation
        holder.btnDelete.setOnClickListener {
            onDeleteClick(word)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}