package com.example.simplenotesapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.simplenotesapp.ui.AddNoteActivity
import com.example.simplenotesapp.ui.NoteAdapter
import com.example.simplenotesapp.viewmodel.NoteViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: NoteViewModel
    private lateinit var adapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Свързваме компонентите от XML дизайна с Котлин кода
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewNotes)
        val fab = findViewById<FloatingActionButton>(R.id.fabAddNote)

        // 2. Настройваме RecyclerView списъка
        adapter = NoteAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 3. Свързваме с ViewModel по правилен MVVM начин
        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        // 4. Наблюдаваме (Observe) LiveData списъка
        viewModel.allNotes.observe(this) { notes ->
            adapter.setNotes(notes)
        }

        // 5. НАВИГАЦИЯ: Отваряме екрана за писане чрез Intent
        fab.setOnClickListener {
            val intent = Intent(this, AddNoteActivity::class.java)
            startActivity(intent)
        }
    }

    // ЖИЗНЕН ЦИКЪЛ (Lifecycle): Презареждаме бележките при връщане на този екран
    override fun onResume() {
        super.onResume()
        viewModel.refreshNotes()
    }
}