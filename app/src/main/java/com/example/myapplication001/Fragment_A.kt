package com.example.myapplication001

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment

class Fragment_A : Fragment(R.layout.fragment_a) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val salary = view.findViewById<EditText>(R.id.mc_edit_salary)
        val rent = view.findViewById<EditText>(R.id.mc_edit_rent)
        val food = view.findViewById<EditText>(R.id.mc_edit_food)
        val surname = view.findViewById<EditText>(R.id.mc_edit_surname)

        val birthYear = view.findViewById<Spinner>(R.id.mc_edit_birthyear)
        val birthMonth = view.findViewById<Spinner>(R.id.mc_edit_birthmonth)
        val birthDay = view.findViewById<Spinner>(R.id.mc_edit_birthday)

        val button = view.findViewById<Button>(R.id.mc_btn_calculate)

        // ----------------------------
        // ✅ SPINNER DATA SETUP
        val years = (1900..2026).toList()
        birthYear.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            years

        )
        birthYear.setSelection(years.indexOf(2000))

        val months = (1..12).toList()
        birthMonth.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            months
        )

        val days = (1..31).toList()
        birthDay.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            days
        )

        // ----------------------------
        // BUTTON CLICK
        button.setOnClickListener {

            val salaryText = salary.text.toString().trim()
            val rentText = rent.text.toString().trim()
            val foodText = food.text.toString().trim()
            val surnameText = surname.text.toString().trim()

            // ❌ BLOCK empty fields
            if (
                salaryText.isEmpty() ||
                rentText.isEmpty() ||
                foodText.isEmpty() ||
                surnameText.isEmpty()
            ) {
                Toast.makeText(requireContext(), "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val salaryValue = salaryText.toDoubleOrNull()
            val rentValue = rentText.toDoubleOrNull()
            val foodValue = foodText.toDoubleOrNull()

            if (
                salaryValue == null ||
                rentValue == null ||
                foodValue == null
            ) {
                Toast.makeText(requireContext(), "Invalid numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ✔ Spinner values
            val yearValue = birthYear.selectedItem as Int
            val monthValue = birthMonth.selectedItem as Int
            val dayValue = birthDay.selectedItem as Int

            val model = FinanceModel(
                salaryValue,
                rentValue,
                foodValue
            )

            val result = FinanceManager.calculate(
                model,
                surnameText,
                monthValue
            )

            val bundle = Bundle().apply {
                putDouble("result", result.totalAfterExpenses)
                putInt("percent", result.savingsPercent)
                putInt("year", yearValue)
                putInt("month", monthValue)
                putInt("day", dayValue)
                putString("surname", surnameText)
            }

            parentFragmentManager.setFragmentResult("financeKey", bundle)

            parentFragmentManager.beginTransaction()
                .replace(R.id.mc_fragment_container, Fragment_B())
                .addToBackStack(null)
                .commit()
        }
    }
}