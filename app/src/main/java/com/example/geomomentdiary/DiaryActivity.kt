package com.example.geomomentdiary

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DiaryActivity : AppCompatActivity() {

    private lateinit var diaryViewModel: DiaryViewModel
    private var imageBitmap: Bitmap? = null
    private lateinit var ivPreview: ImageView

    private lateinit var cardPreview: androidx.cardview.widget.CardView

    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val bundle = result.data?.extras
            imageBitmap = bundle?.get("data") as Bitmap

            cardPreview.visibility = View.VISIBLE
            ivPreview.setImageBitmap(imageBitmap)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_diary)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val btnCamera = findViewById<Button>(R.id.btnCamera)
        val btnSave = findViewById<Button>(R.id.btnSave)
        ivPreview = findViewById(R.id.ivPreview)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        cardPreview = findViewById(R.id.cardPreview)

        val adapter = DiaryAdapter { diary -> diaryViewModel.delete(diary) }
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        diaryViewModel = ViewModelProvider(this)[DiaryViewModel::class.java]
        diaryViewModel.allDiaries.observe(this) { diaries -> adapter.setData(diaries) }

        btnCamera.setOnClickListener {
            cameraLauncher.launch(Intent(MediaStore.ACTION_IMAGE_CAPTURE))
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            if (title.isNotEmpty() && content.isNotEmpty()) {
                diaryViewModel.insert(DiaryEntity(
                    title = title, content = content, date = "06 Juli 2026",
                    latitude = -6.2000, longitude = 106.8166
                ))
                etTitle.text.clear()
                etContent.text.clear()

                cardPreview.visibility = View.GONE
                imageBitmap = null
                Toast.makeText(this, "Tersimpan di tempat aman!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Jangan dikosongin dong!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}