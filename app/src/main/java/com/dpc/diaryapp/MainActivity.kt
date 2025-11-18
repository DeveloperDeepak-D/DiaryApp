package com.dpc.diaryapp

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    private lateinit var dbHelper: DiaryDatabaseHelper
    private lateinit var diaryList: MutableList<DiaryEntry>
    private lateinit var adapter: DiaryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DiaryDatabaseHelper(this)
        diaryList = dbHelper.getAllEntries()
        adapter = DiaryAdapter(this, diaryList)

        val listView: ListView = findViewById(R.id.diaryListView)
        listView.adapter = adapter

        listView.setOnItemLongClickListener { _, _, position, _ ->
            val selectedEntry = diaryList[position]

            val options = arrayOf("Edit", "Delete")
            AlertDialog.Builder(this)
                .setTitle("Choose an action")
                .setItems(options) { dialog, which ->
                    when (which) {
                        0 -> showEditDialog(selectedEntry)
                        1 -> {
                            dbHelper.deleteEntry(selectedEntry.id)
                            refreshList()
                        }
                    }
                }
                .show()
            true
        }


        val btnAdd: Button = findViewById(R.id.btnAdd)
        btnAdd.setOnClickListener {
            val etTitle = findViewById<EditText>(R.id.etTitle)
            val etContent = findViewById<EditText>(R.id.etContent)
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            if (title.isEmpty() || content.isEmpty()) {
                // Validation failed
                AlertDialog.Builder(this)
                    .setTitle("Sorry ")
                    .setMessage("Please enter both title and content.")
                    .setPositiveButton("OK", null)
                    .show()
                return@setOnClickListener
            }

            val entry = DiaryEntry(0, title, content, System.currentTimeMillis())
            dbHelper.insertEntry(entry)

            diaryList.clear()
            diaryList.addAll(dbHelper.getAllEntries())
            adapter.notifyDataSetChanged()

            // Clear EditTexts after successful add
            etTitle.text.clear()
            etContent.text.clear()
        }

    }
    @SuppressLint("MissingInflatedId")
    private fun showEditDialog(entry: DiaryEntry) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.activity_main, null)
        val etTitle = dialogView.findViewById<EditText>(R.id.etTitle)
        val etContent = dialogView.findViewById<EditText>(R.id.etContent)

        etTitle.setText(entry.title)
        etContent.setText(entry.content)

        AlertDialog.Builder(this)
            .setTitle("Edit Entry")
            .setView(dialogView)
            .setPositiveButton("Update") { _, _ ->
                val updatedEntry = entry.copy(
                    title = etTitle.text.toString(),
                    content = etContent.text.toString(),
                    timestamp = System.currentTimeMillis()
                )
                dbHelper.updateEntry(updatedEntry)
                refreshList()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun refreshList() {
        diaryList.clear()
        diaryList.addAll(dbHelper.getAllEntries())
        adapter.notifyDataSetChanged()
    }

}
