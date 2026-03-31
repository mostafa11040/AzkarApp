package com.example.azkar.presintaion

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.RecyclerView
import com.example.azkar.R
import com.example.azkar.mylist
import com.example.azkarapp.domain.model.Azkar

class HomeFragment: Fragment() {

    val viewModel: AzkarViewModel by viewModels()



    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.activity_azkar,container,false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.home_fragment)

/*        recyclerView.adapter = AzkarAdapter(mylist.azkarAlSabah.map {
            Azkar(1,it,"1")
        } )*/
        viewModel.azkar.observe(viewLifecycleOwner) { azkarList ->
            recyclerView.adapter = AzkarAdapter(azkarList?.toMutableList() ?: mutableListOf())
        }
    }
}