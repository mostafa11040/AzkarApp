package com.example.azkar.presintaion

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.azkar.R
import com.example.azkar.domain.model.moaqet.Timings
import com.google.android.material.card.MaterialCardView
// Added imports for handling date formats to show AM/PM
import java.text.SimpleDateFormat
import java.util.Locale

class Salah_Fragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.activity_salah, container, false)
    }

    // ViewModel instance created manually since there's no dependency injection framework set up
    private val viewModel = SalahViewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Find CardViews and their TextViews
        val fajrCard = view.findViewById<MaterialCardView>(R.id.fajrCard)
        fajrCard.findViewById<TextView>(R.id.prayerName).text = getString(R.string.fajr)
        
        val zuhrCard = view.findViewById<MaterialCardView>(R.id.zuhrCard)
        zuhrCard.findViewById<TextView>(R.id.prayerName).text = getString(R.string.dhuhr)
        
        val asrCard = view.findViewById<MaterialCardView>(R.id.asrCard)
        asrCard.findViewById<TextView>(R.id.prayerName).text = getString(R.string.asr)
        
        val maghribCard = view.findViewById<MaterialCardView>(R.id.maghribCard)
        maghribCard.findViewById<TextView>(R.id.prayerName).text = getString(R.string.maghrib)
        
        val ishaCard = view.findViewById<MaterialCardView>(R.id.ishaCard)
        ishaCard.findViewById<TextView>(R.id.prayerName).text = getString(R.string.isha)

        // Observe the salah timmings data from the ViewModel
        viewModel.salahTimings.observe(viewLifecycleOwner) { moaqetData ->
            moaqetData?.let {
                val timings = it.data.timings // Extract the Timings object
                
                // Update the prayer times on the UI from the fetched timings, converting them to 12-hour format (AM/PM) First
                fajrCard.findViewById<TextView>(R.id.prayerTime).text = formatTime(timings.Fajr)
                zuhrCard.findViewById<TextView>(R.id.prayerTime).text = formatTime(timings.Dhuhr)
                asrCard.findViewById<TextView>(R.id.prayerTime).text = formatTime(timings.Asr)
                maghribCard.findViewById<TextView>(R.id.prayerTime).text = formatTime(timings.Maghrib)
                ishaCard.findViewById<TextView>(R.id.prayerTime).text = formatTime(timings.Isha)
            }
        }
    }

    // Extracted logic to convert 24-hour time to 12-hour AM/PM format
    private fun formatTime(time: String): String {
        return try {
            // Drop any timezone suffix just in case the API provides it (like "15:27 (EET)")
            val cleanTime = time.substringBefore(" ")
            val inFormat = SimpleDateFormat("HH:mm", Locale.ENGLISH)
            val outFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
            val date = inFormat.parse(cleanTime)
            date?.let { outFormat.format(it) } ?: time
        } catch (e: Exception) {
            time // Return original if parsing fails
        }
    }
}