package com.example.myapplication001

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class Fragment_B : Fragment(R.layout.fragment_b) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val resultText = view.findViewById<TextView>(R.id.mc_txt_result)
        val identityText = view.findViewById<TextView>(R.id.mc_txt_identity)
        val backButton = view.findViewById<Button>(R.id.mc_btn_back)

        parentFragmentManager.setFragmentResultListener("financeKey", this) { _, bundle ->

            val result = bundle.getDouble("result")
            val percent = bundle.getInt("percent")

            val surname = bundle.getString("surname") ?: "Unknown"
            val year = bundle.getInt("year")
            val month = bundle.getInt("month")
            val day = bundle.getInt("day")

            resultText.text = "Remaining: $result | Savings: $percent%"

            resultText.setTextColor(
                if (result >= 0) Color.GREEN else Color.RED
            )

            identityText.text = "$surname $year/$month/$day"
        }

        backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}