package com.example.geomomentdiary

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DiaryAdapter(private val onDeleteClick: (DiaryEntity) -> Unit) :
    RecyclerView.Adapter<DiaryAdapter.DiaryViewHolder>() {

    private var diaryList = emptyList<DiaryEntity>()

    class DiaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(android.R.id.text1)
        val tvContent: TextView = itemView.findViewById(android.R.id.text2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DiaryViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return DiaryViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: DiaryViewHolder, position: Int) {
        val currentItem = diaryList[position]
        holder.tvTitle.text = currentItem.title
        holder.tvContent.text = "${currentItem.content}\nKoordinat: ${currentItem.latitude}, ${currentItem.longitude}"

        holder.itemView.setOnLongClickListener {
            onDeleteClick(currentItem)
            true
        }
    }

    override fun getItemCount(): Int {
        return diaryList.size
    }

    fun setData(diaries: List<DiaryEntity>) {
        this.diaryList = diaries
        notifyDataSetChanged()
    }
}