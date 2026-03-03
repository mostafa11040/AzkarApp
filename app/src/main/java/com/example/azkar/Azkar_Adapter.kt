package com.example.azkar


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Azkar_Adapter(val list :List<String>) : RecyclerView.Adapter<Azkar_Adapter.AzkarViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AzkarViewHolder {
        return AzkarViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.activity_item,parent,false))

    }

    override fun onBindViewHolder(
        holder: AzkarViewHolder,
        position: Int
    ) {
        holder.textView.text = list[position]
    }

    override fun getItemCount()=list.size

    class AzkarViewHolder(view: View): RecyclerView.ViewHolder(view){
        val textView: TextView = view.findViewById(android.R.id.text1)
    }

}