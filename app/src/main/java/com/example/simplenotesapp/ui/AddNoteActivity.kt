package com.example.simplenotesapp.ui

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.simplenotesapp.R
import com.example.simplenotesapp.viewmodel.NoteViewModel
import com.google.android.material.button.MaterialButton

class AddNoteActivity : AppCompatActivity() {

    private lateinit var viewModel: NoteViewModel

    override fun onCreate(bundle: Bundle?) {
        super.onCreate(bundle)
        setContentView(R.layout.activity_add_note)

        // Свързваме Котлин кода с елементите от XML дизайна
        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val btnSave = findViewById<MaterialButton>(R.id.btnSave)

        // Инициализираме ViewModel-а по правилен MVVM начин
        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        // Настройваме какво да става при натискане на бутона "Запази"
        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            // Проверка дали потребителят е попълнил и двете полета
            if (title.isNotEmpty() && content.isNotEmpty()) {
                val isSaved = viewModel.addNote(title, content)

                if (isSaved) {
                    Toast.makeText(this, "Бележката е запазена успешно!", Toast.LENGTH_SHORT).show()
                    finish() // Затваря този екран и ни връща обратно на главния
                } else {
                    Toast.makeText(this, "Грешка при запис в базата данни!", Toast.LENGTH_SHORT).show()
                }
            } else {
                // Предупреждение, ако полетата са празни
                Toast.makeText(this, "Моля, попълнете заглавието и съдържанието!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}