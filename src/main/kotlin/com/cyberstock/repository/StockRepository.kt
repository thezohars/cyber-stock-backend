package com.cyberstock.repository

import com.cyberstock.entity.Stock
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface StockRepository : JpaRepository<Stock, String> {
    
    fun findByStockNameContaining(name: String): List<Stock>
    
    @Query("SELECT s FROM Stock s WHERE s.stockCode LIKE %:query% OR s.stockName LIKE %:query%")
    fun searchStocks(@Param("query") query: String): List<Stock>
    
    fun findByMarket(market: String, pageable: Pageable): Page<Stock>
    
    @Query("SELECT s FROM Stock s WHERE s.industry = :industry")
    fun findByIndustry(@Param("industry") industry: String): List<Stock>
}
