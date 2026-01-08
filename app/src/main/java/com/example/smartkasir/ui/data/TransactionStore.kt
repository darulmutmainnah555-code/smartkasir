package com.example.smartkasir.data

data class Transaction(
    val product: String,
    val qty: Int,
    val total: Int
)

object TransactionStore {
    val transactions = mutableListOf<Transaction>()
    var totalIncome: Int = 0
}
