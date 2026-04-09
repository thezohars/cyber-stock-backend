package com.cyberstock.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "stocks")
data class Stock(
    @Id
    @Column(name = "stock_code", length = 20)
    val stockCode: String,  // 股票代码，如 600519
    
    @Column(name = "stock_name", nullable = false, length = 100)
    val stockName: String,  // 股票名称，如 贵州茅台
    
    @Column(name = "market", nullable = false, length = 20)
    val market: String,  // 市场：SH(上证), SZ(深证), BJ(北证)
    
    @Column(name = "industry", length = 100)
    val industry: String? = null,  // 所属行业
    
    @Column(name = "listing_date")
    val listingDate: LocalDateTime? = null,  // 上市日期
    
    @Column(name = "created_at")
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(name = "updated_at")
    var updatedAt: LocalDateTime = LocalDateTime.now()
) {
    @PreUpdate
    fun onUpdate() {
        updatedAt = LocalDateTime.now()
    }
}
