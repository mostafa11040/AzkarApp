package com.example.azkar.presintaion


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.azkar.R
import com.example.azkarapp.domain.model.Azkar


class AzkarAdapter(private val list: List<Azkar>) : RecyclerView.Adapter<AzkarAdapter.AzkarViewHolder>() {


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
        val item = list[position]
        holder.txtZekr.text = item.zekr
        holder.txtFadl.text = item.bless
        holder.txtRepeat.text = item.repeat.toString()
    }

    override fun getItemCount()=list.size


    class AzkarViewHolder(view: View): RecyclerView.ViewHolder(view){
        val txtZekr: TextView = view.findViewById(R.id.txtZekr)
        val txtFadl: TextView = view.findViewById(R.id.txtFadl)
        val txtRepeat: TextView = view.findViewById(R.id.txtRepeat)
    }

}