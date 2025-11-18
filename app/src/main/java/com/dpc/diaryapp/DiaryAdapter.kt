package com.dpc.diaryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import java.text.DateFormat
import java.util.Date

class DiaryAdapter(private val context: Context, private val entries: List<DiaryEntry>) : BaseAdapter() {
    override fun getCount() = entries.size
    override fun getItem(position: Int) = entries[position]
    override fun getItemId(position: Int) = entries[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = LayoutInflater.from(context).inflate(R.layout.item_diary_entry, parent, false)
        val entry = entries[position]
        view.findViewById<TextView>(R.id.tvTitle).text = entry.title
        view.findViewById<TextView>(R.id.tvContent).text = entry.content
        view.findViewById<TextView>(R.id.tvTime).text =
            DateFormat.getDateTimeInstance().format(Date(entry.timestamp))
        return view
    }
}
