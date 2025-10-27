package ao.co.isptec.aplm.notesapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReadNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_read_note)

        val position = intent.getIntExtra("position", 0)
        val note = ListNotesActivity.notes[position]

        findViewById<TextView>(R.id.tvTitle).text = note.title
        findViewById<TextView>(R.id.tvContent).text = note.content
    }
}