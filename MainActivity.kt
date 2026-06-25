package com.example.filemanager

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.ProgressBar
import java.io.File
import android.os.Environment
import java.util.Locale

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main)

        val pbInternal = findViewById(R.id.pbInternalStorage) as ProgressBar
        val tvMetrics = findViewById(R.id.tvInternalMetrics) as TextView

        val path = Environment.getExternalStorageDirectory()
        val total = path.totalSpace
        val free = path.freeSpace
        val used = total - free

        val progress = if (total > 0) ((used.toDouble() / total) * 100).toInt() else 0
        pbInternal.progress = progress

        tvMetrics.text = String.format(Locale.US, "%.2f GB used of %.2f GB", 
            used.toDouble() / (1024 * 1024 * 1024), 
            total.toDouble() / (1024 * 1024 * 1024))
    }
}
