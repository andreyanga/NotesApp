package ao.co.isptec.aplm.notesapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class CreateNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_note)

        val edtTitle = findViewById<EditText>(R.id.edtTitle)
        val edtContent = findViewById<EditText>(R.id.edtContent)
        val btnOk = findViewById<Button>(R.id.btnOk)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        btnCancel.setOnClickListener {
            finish()
        }

        btnOk.setOnClickListener {
            val title = edtTitle.text.toString().trim()
            val content = edtContent.text.toString()
            if (title.isNotEmpty()) {
                ListNotesActivity.notes.add(Note(title, content))
            }
            finish()
        }
    }
}