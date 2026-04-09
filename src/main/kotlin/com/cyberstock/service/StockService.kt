package com.cyberstock.service

import com.cyberstock.dto.CreateStockRequest
import com.cyberstock.dto.StockDto
import com.cyberstock.entity.Stock
import com.cyberstock.repository.StockRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class StockService(private val stockRepository: StockRepository) {
    
    fun getAllStocks(pageable: Pageable): Page<StockDto> {
        return stockRepository.findAll(pageable).map { it.toDto() }
    }
    
    fun getStockByCode(stockCode: String): StockDto? {
        return stockRepository.findById(stockCode).orElse(null)?.toDto()
    }
    
    fun searchStocks(query: String): List<StockDto> {
        return stockRepository.searchStocks(query).map { it.toDto() }
    }
    
    @Transactional
    fun createStock(request: CreateStockRequest): StockDto {
        require(!stockRepository.existsById(request.stockCode)) {
            "Stock code ${request.stockCode} already exists"
        }
        
        val stock = Stock(
            stockCode = request.stockCode,
            stockName = request.stockName,
            market = request.market,
            industry = request.industry
        )
        
        return stockRepository.save(stock).toDto()
    }
    
    @Transactional
    fun createStocksBatch(requests: List<CreateStockRequest>): List<StockDto> {
        val stocks = requests
            .filter { !stockRepository.existsById(it.stockCode) }
            .map { req ->
                Stock(
                    stockCode = req.stockCode,
                    stockName = req.stockName,
                    market = req.market,
                    industry = req.industry
                )
            }
        
        return stockRepository.saveAll(stocks).map { it.toDto() }
    }
    
    @Transactional
    fun deleteStock(stockCode: String) {
        stockRepository.deleteById(stockCode)
    }
    
    private fun Stock.toDto(): StockDto = StockDto(
        stockCode = stockCode,
        stockName = stockName,
        market = market,
        industry = industry
    )
}
