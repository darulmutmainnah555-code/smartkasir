package com.example.smartkasir.ui.cashier

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.smartkasir.R
import com.example.smartkasir.data.Transaction
import com.example.smartkasir.data.TransactionStore

class CashierActivity : AppCompatActivity() {

    // Contoh data produk (sementara, tanpa DB)
    private val products = listOf(
        Pair("Indomie", 3000),
        Pair("Aqua", 4000),
        Pair("Teh Botol", 5000)
    )

    private var selectedPrice = 0
    private var totalBelanja = 0
    private var selectedProductName = ""
    private var jumlah = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cashier)

        val spinnerProduk = findViewById<Spinner>(R.id.spinnerProduk)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)
        val etJumlah = findViewById<EditText>(R.id.etJumlah)
        val btnTambah = findViewById<Button>(R.id.btnTambah)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val etBayar = findViewById<EditText>(R.id.etBayar)
        val btnBayar = findViewById<Button>(R.id.btnBayar)
        val tvKembalian = findViewById<TextView>(R.id.tvKembalian)

        // Isi spinner produk
        val adapterSpinner = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            products.map { it.first }
        )
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProduk.adapter = adapterSpinner

        // Saat produk dipilih
        spinnerProduk.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: android.view.View?,
                position: Int,
                id: Long
            ) {
                selectedProductName = products[position].first
                selectedPrice = products[position].second
                tvHarga.text = "Harga: Rp $selectedPrice"
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        // Tambah ke total
        btnTambah.setOnClickListener {
            jumlah = etJumlah.text.toString().toIntOrNull() ?: 0

            if (jumlah <= 0) {
                Toast.makeText(this, "Jumlah tidak valid", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            totalBelanja += selectedPrice * jumlah
            tvTotal.text = "Total: Rp $totalBelanja"
            etJumlah.text.clear()
        }

        // Bayar
        btnBayar.setOnClickListener {
            val bayar = etBayar.text.toString().toIntOrNull() ?: 0

            if (bayar < totalBelanja) {
                Toast.makeText(this, "Uang kurang", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val kembalian = bayar - totalBelanja
            tvKembalian.text = "Kembalian: Rp $kembalian"

            // SIMPAN KE RIWAYAT
            TransactionStore.transactions.add(
                Transaction(
                    product = selectedProductName,
                    qty = jumlah,
                    total = totalBelanja
                )
            )

            // TAMBAH PEMASUKAN
            TransactionStore.totalIncome += totalBelanja

            Toast.makeText(this, "Transaksi berhasil", Toast.LENGTH_SHORT).show()

            // Reset
            totalBelanja = 0
            tvTotal.text = "Total: Rp 0"
            etBayar.text.clear()
        }
    }
}
