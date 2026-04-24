package com.example.myapplication001

object FinanceManager {

    fun calculate(
        model: FinanceModel,
        surname: String,
        birthMonth: Int
    ): FinanceResult {

        val expenses = model.rent + model.food
        val remaining = model.salary - expenses

        val surnameLetters = surname.length
        val savingsPercent = surnameLetters + birthMonth

        return FinanceResult(
            totalAfterExpenses = remaining,
            savingsPercent = savingsPercent
        )
    }
}