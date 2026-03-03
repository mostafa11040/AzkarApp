package com.example.azkar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.card.MaterialCardView

class Salah_Fragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // استخدم ملف الـ Fragment الكامل اللي فيه كل الكاردات
        return inflater.inflate(R.layout.activity_salah, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // الآن IDs موجودة
        val fajrCard = view.findViewById<MaterialCardView>(R.id.fajrCard)
        fajrCard.findViewById<TextView>(R.id.prayerName).text = "Fajr"
        fajrCard.findViewById<TextView>(R.id.prayerTime).text = "05:30 AM"

        val zuhrCard = view.findViewById<MaterialCardView>(R.id.zuhrCard)
        zuhrCard.findViewById<TextView>(R.id.prayerName).text = "Dhuhr"
        zuhrCard.findViewById<TextView>(R.id.prayerTime).text = "12:00 PM"

        val asrCard = view.findViewById<MaterialCardView>(R.id.asrCard)
        asrCard.findViewById<TextView>(R.id.prayerName).text = "Asr"
        asrCard.findViewById<TextView>(R.id.prayerTime).text = "03:15 PM"

        val maghribCard = view.findViewById<MaterialCardView>(R.id.maghribCard)
        maghribCard.findViewById<TextView>(R.id.prayerName).text = "Maghrib"
        maghribCard.findViewById<TextView>(R.id.prayerTime).text = "06:10 PM"

        val ishaCard = view.findViewById<MaterialCardView>(R.id.ishaCard)
        ishaCard.findViewById<TextView>(R.id.prayerName).text = "Isha"
        ishaCard.findViewById<TextView>(R.id.prayerTime).text = "07:30 PM"
    }
}