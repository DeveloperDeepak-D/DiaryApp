package com.dpc.diaryapp

data class DiaryEntry(
    val id: Int,
    val title: String,
    val content: String,
    val timestamp: Long
)
