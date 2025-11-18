package com.dpc.diaryapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DiaryDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "diary.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE diary(id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, content TEXT, timestamp LONG)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS diary")
        onCreate(db)
    }

    fun insertEntry(entry: DiaryEntry) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("title", entry.title)
            put("content", entry.content)
            put("timestamp", entry.timestamp)
        }
        db.insert("diary", null, values)
        db.close()
    }

    fun deleteEntry(id: Int) {
        val db = writableDatabase
        db.delete("diary", "id=?", arrayOf(id.toString()))
        db.close()
    }

    fun updateEntry(entry: DiaryEntry) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("title", entry.title)
            put("content", entry.content)
            put("timestamp", entry.timestamp)
        }
        db.update("diary", values, "id=?", arrayOf(entry.id.toString()))
        db.close()
    }
    fun getAllEntries(): MutableList<DiaryEntry> {
        val list = mutableListOf<DiaryEntry>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM diary ORDER BY timestamp DESC", null)
        if (cursor.moveToFirst()) {
            do {
                val entry = DiaryEntry(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getLong(3)
                )
                list.add(entry)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }
}
