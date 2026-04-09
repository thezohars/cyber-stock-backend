package com.cyberstock.controller

import com.cyberstock.dto.ApiResponse
import com.cyberstock.dto.CreateStockRequest
import com.cyberstock.dto.StockDto
import com.cyberstock.service.StockService
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/stocks")
class StockController(private val stockService: StockService) {
    
    @GetMapping
    fun getAllStocks(
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): ApiResponse<List<StockDto>> {
        val pageable = PageRequest.of(page - 1, size, Sort.by("stockCode"))
        val stocks = stockService.getAllStocks(pageable)
        return ApiResponse.success(stocks.content, "Stocks retrieved successfully")
    }
    
    @GetMapping("/{stockCode}")
    fun getStockByCode(@PathVariable stockCode: String): ApiResponse<StockDto> {
        val stock = stockService.getStockByCode(stockCode)
        return if (stock != null) {
            ApiResponse.success(stock)
        } else {
            ApiResponse.error("Stock not found")
        }
    }
    
    @GetMapping("/search")
    fun searchStocks(@RequestParam query: String): ApiResponse<List<StockDto>> {
        val stocks = stockService.searchStocks(query)
        return ApiResponse.success(stocks)
    }
    
    @PostMapping
    fun createStock(@RequestBody request: CreateStockRequest): ApiResponse<StockDto> {
        return try {
            val stock = stockService.createStock(request)
            ApiResponse.success(stock, "Stock created successfully")
        } catch (e: IllegalArgumentException) {
            ApiResponse.error(e.message ?: "Failed to create stock")
        }
    }
    
    @PostMapping("/batch")
    fun createStocksBatch(@RequestBody requests: List<CreateStockRequest>): ApiResponse<List<StockDto>> {
        val stocks = stockService.createStocksBatch(requests)
        return ApiResponse.success(stocks, "${stocks.size} stocks created successfully")
    }
    
    @DeleteMapping("/{stockCode}")
    fun deleteStock(@PathVariable stockCode: String): ApiResponse<Unit> {
        stockService.deleteStock(stockCode)
        return ApiResponse.success(Unit, "Stock deleted successfully")
    }
}
