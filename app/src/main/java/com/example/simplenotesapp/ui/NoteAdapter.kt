package com.example.simplenotesapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.simplenotesapp.R
import com.example.simplenotesapp.data.Note

class NoteAdapter : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    private var notesList = emptyList<Note>()

    class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvNoteTitle)
        val tvContent: TextView = itemView.findViewById(R.id.tvNoteContent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val currentNote = notesList[position]
        holder.tvTitle.text = currentNote.title
        holder.tvContent.text = currentNote.content
    }

    override fun getItemCount(): Int {
        return notesList.size
    }

    // Метод за обновяване на данните в списъка
    fun setNotes(notes: List<Note>) {
        this.notesList = notes
        notifyDataSetChanged() // Казва на екрана да се преначертае с новите бележки
    }
}