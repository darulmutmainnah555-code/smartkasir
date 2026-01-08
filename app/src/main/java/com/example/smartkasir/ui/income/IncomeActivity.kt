package com.example.smartkasir.ui.income

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.smartkasir.R
import com.example.smartkasir.data.TransactionStore

class IncomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_income)

        val tvIncome = findViewById<TextView>(R.id.tvIncome)
        tvIncome.text = "Total Pemasukan: Rp ${TransactionStore.totalIncome}"
    }
}
