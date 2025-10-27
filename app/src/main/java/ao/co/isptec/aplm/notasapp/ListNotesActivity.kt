package ao.co.isptec.aplm.notesapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ListNotesActivity : AppCompatActivity() {

    companion object {
        val notes = mutableListOf<Note>()
    }

    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_notes)

        val listView = findViewById<ListView>(R.id.listNotes)
        val btnNewNote = findViewById<Button>(R.id.btnNewNote)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf())
        listView.adapter = adapter

        btnNewNote.setOnClickListener {
            startActivity(Intent(this, CreateNoteActivity::class.java))
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, ReadNoteActivity::class.java)
            intent.putExtra("position", position)
            startActivity(intent)
        }

        updateList()
    }

    override fun onResume() {
        super.onResume()
        updateList()
    }

    private fun updateList() {
        val titles = notes.map { it.title }
        adapter.clear()
        adapter.addAll(titles)
        adapter.notifyDataSetChanged()
    }
}