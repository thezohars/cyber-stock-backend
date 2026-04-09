package com.cyberstock.dto

data class StockDto(
    val stockCode: String,
    val stockName: String,
    val market: String,
    val industry: String?
)

data class CreateStockRequest(
    val stockCode: String,
    val stockName: String,
    val market: String,
    val industry: String? = null
)
