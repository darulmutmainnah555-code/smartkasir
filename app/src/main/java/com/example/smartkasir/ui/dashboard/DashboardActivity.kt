package com.example.smartkasir.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.smartkasir.R
import com.example.smartkasir.ui.cashier.CashierActivity
import com.example.smartkasir.ui.product.ProductActivity
import com.example.smartkasir.ui.history.HistoryActivity
import com.example.smartkasir.ui.income.IncomeActivity
import com.example.smartkasir.ui.login.LoginActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val btnKasir = findViewById<Button>(R.id.btnKasir)
        val btnProduk = findViewById<Button>(R.id.btnProduk)
        val btnRiwayat = findViewById<Button>(R.id.btnRiwayat)
        val btnPemasukan = findViewById<Button>(R.id.btnPemasukan)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnKasir.setOnClickListener {
            startActivity(Intent(this, CashierActivity::class.java))
        }

        btnProduk.setOnClickListener {
            startActivity(Intent(this, ProductActivity::class.java))
        }

        btnRiwayat.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        btnPemasukan.setOnClickListener {
            startActivity(Intent(this, IncomeActivity::class.java))
        }

        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
