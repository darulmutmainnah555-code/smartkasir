package com.example.smartkasir.ui.history

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.smartkasir.R
import com.example.smartkasir.data.TransactionStore

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val listView = findViewById<ListView>(R.id.listHistory)

        val data = TransactionStore.transactions.map {
            "${it.product} x${it.qty} = Rp ${it.total}"
        }

        listView.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            data
        )
    }
}
