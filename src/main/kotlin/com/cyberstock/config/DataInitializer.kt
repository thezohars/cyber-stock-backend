package com.cyberstock.config

import com.cyberstock.dto.CreateModelRequest
import com.cyberstock.dto.CreateStockRequest
import com.cyberstock.service.ModelService
import com.cyberstock.service.StockService
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile

@Configuration
@Profile("!test")
class DataInitializer {
    
    @Bean
    fun initData(
        stockService: StockService,
        modelService: ModelService
    ): CommandLineRunner {
        return CommandLineRunner {
            initStocks(stockService)
            initModels(modelService)
        }
    }
    
    private fun initStocks(stockService: StockService) {
        val stocks = listOf(
            CreateStockRequest("600519", "贵州茅台", "SH", "食品饮料"),
            CreateStockRequest("000858", "五粮液", "SZ", "食品饮料"),
            CreateStockRequest("300750", "宁德时代", "SZ", "电力设备"),
            CreateStockRequest("601318", "中国平安", "SH", "非银金融"),
            CreateStockRequest("000333", "美的集团", "SZ", "家用电器"),
            CreateStockRequest("600036", "招商银行", "SH", "银行"),
            CreateStockRequest("000568", "泸州老窖", "SZ", "食品饮料"),
            CreateStockRequest("002594", "比亚迪", "SZ", "汽车"),
            CreateStockRequest("601012", "隆基绿能", "SH", "电力设备"),
            CreateStockRequest("600276", "恒瑞医药", "SH", "医药生物")
        )
        
        try {
            stockService.createStocksBatch(stocks)
            println("✅ Initialized ${stocks.size} stocks")
        } catch (e: Exception) {
            println("⚠️ Stocks may already exist: ${e.message}")
        }
    }
    
    private fun initModels(modelService: ModelService) {
        val models = listOf(
            CreateModelRequest(
                modelId = "lstm-v3",
                name = "LSTM趋势预测模型 V3",
                version = "3.2.1",
                description = "基于LSTM深度学习网络，捕捉股价长期趋势特征，适合中长期持有策略",
                features = listOf("收盘价", "成交量", "MA5", "MA20", "MACD"),
                backtestReturn = 28.5f,
                winRate = 68.2f,
                maxDrawdown = 12.3f,
                cost = 10,
                isHot = true
            ),
            CreateModelRequest(
                modelId = "transformer-mf",
                name = "Transformer多因子模型",
                version = "2.1.0",
                description = "采用Transformer架构，综合多因子选股，适合短线交易",
                features = listOf("PE", "PB", "ROE", "动量", "波动率"),
                backtestReturn = 32.1f,
                winRate = 61.5f,
                maxDrawdown = 15.8f,
                cost = 15,
                isHot = true
            ),
            CreateModelRequest(
                modelId = "xgboost-ensemble",
                name = "XGBoost集成学习模型",
                version = "1.5.2",
                description = "基于XGBoost的集成学习模型，稳定性高，适合保守型投资者",
                features = listOf("技术指标", "财务指标", "市场情绪"),
                backtestReturn = 22.3f,
                winRate = 65.8f,
                maxDrawdown = 8.5f,
                cost = 8,
                isHot = false
            ),
            CreateModelRequest(
                modelId = "cnn-pattern",
                name = "CNN形态识别模型",
                version = "1.0.0",
                description = "利用CNN识别K线形态，捕捉突破信号",
                features = listOf("K线形态", "成交量分布", "支撑位/阻力位"),
                backtestReturn = 35.6f,
                winRate = 58.9f,
                maxDrawdown = 18.2f,
                cost = 20,
                isHot = false
            )
        )
        
        try {
            modelService.createModelsBatch(models)
            println("✅ Initialized ${models.size} prediction models")
        } catch (e: Exception) {
            println("⚠️ Models may already exist: ${e.message}")
        }
    }
}
