package com.cyberstock.service

import com.cyberstock.dto.PredictionHistoryResponse
import com.cyberstock.dto.PredictionRecordDto
import com.cyberstock.dto.PredictionRequest
import com.cyberstock.dto.PredictionResponse
import com.cyberstock.entity.*
import com.cyberstock.repository.PredictionModelRepository
import com.cyberstock.repository.PredictionRecordRepository
import com.cyberstock.repository.StockRepository
import com.cyberstock.repository.UserRepository
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import kotlin.random.Random

@Service
class PredictionService(
    private val predictionRecordRepository: PredictionRecordRepository,
    private val userRepository: UserRepository,
    private val modelRepository: PredictionModelRepository,
    private val stockRepository: StockRepository
) {
    
    companion object {
        val STOCK_NAMES = mapOf(
            "600519" to "贵州茅台",
            "000858" to "五粮液",
            "300750" to "宁德时代",
            "601318" to "中国平安",
            "000333" to "美的集团",
            "600036" to "招商银行",
            "000568" to "泸州老窖",
            "002594" to "比亚迪",
            "601012" to "隆基绿能",
            "600276" to "恒瑞医药"
        )
    }
    
    @Transactional
    fun createPrediction(request: PredictionRequest): PredictionResponse {
        // 验证并获取用户
        val user = userRepository.findByDeviceId(request.deviceId)
            .orElseThrow { IllegalArgumentException("User not found") }
        
        // 验证并获取模型
        val model = modelRepository.findById(request.modelId)
            .orElseThrow { IllegalArgumentException("Model not found") }
        
        require(model.isActive) { "Model is not active" }
        require(user.points >= model.cost) { "Insufficient points" }
        
        // 获取或创建股票
        var stock = stockRepository.findById(request.stockCode).orElse(null)
        if (stock == null) {
            stock = Stock(
                stockCode = request.stockCode,
                stockName = STOCK_NAMES[request.stockCode] ?: "未知股票",
                market = if (request.stockCode.startsWith("6")) "SH" else "SZ"
            )
            stockRepository.save(stock)
        }
        
        // 扣除积分
        user.updatePoints(-model.cost)
        user.totalPredictions += 1
        userRepository.save(user)
        
        // 生成预测结果
        val isUp = Random.nextBoolean()
        val confidence = Random.nextFloat() * 0.3f + 0.6f
        
        // 创建预测记录
        val record = PredictionRecord(
            user = user,
            model = model,
            stock = stock,
            direction = if (isUp) PredictionDirection.UP else PredictionDirection.DOWN,
            confidence = confidence,
            reasoning = "基于${model.name}分析，该股票${if (isUp) "具备上涨动能" else "面临回调压力"}，技术指标显示${if (isUp) "多头排列" else "空头信号"。",
            cost = model.cost,
            status = PredictionStatus.COMPLETED
        )
        
        val savedRecord = predictionRecordRepository.save(record)
        
        // 更新用户胜率统计
        updateUserStats(user.userId!!)
        
        return PredictionResponse(
            recordId = savedRecord.recordId!!,
            stockCode = stock.stockCode,
            stockName = stock.stockName,
            modelName = model.name,
            direction = savedRecord.direction,
            confidence = confidence,
            reasoning = savedRecord.reasoning,
            cost = model.cost,
            remainingPoints = user.points,
            predictTime = savedRecord.predictTime
        )
    }
    
    fun getUserPredictions(deviceId: String, page: Int, size: Int): PredictionHistoryResponse {
        val user = userRepository.findByDeviceId(deviceId)
            .orElseThrow { IllegalArgumentException("User not found") }
        
        val pageable = PageRequest.of(
            page - 1, size,
            Sort.by(Sort.Direction.DESC, "predictTime")
        )
        
        val records = predictionRecordRepository.findByUserUserIdOrderByPredictTimeDesc(
            user.userId!!, pageable
        )
        
        return PredictionHistoryResponse(
            records = records.content.map { it.toDto() },
            total = records.totalElements,
            page = page,
            size = size
        )
    }
    
    fun getPredictionById(recordId: String): PredictionRecordDto? {
        return predictionRecordRepository.findById(recordId).orElse(null)?.toDto()
    }
    
    @Transactional
    fun deletePrediction(recordId: String) {
        predictionRecordRepository.deleteById(recordId)
    }
    
    private fun updateUserStats(userId: String) {
        val total = predictionRecordRepository.countByUserId(userId)
        val accurate = predictionRecordRepository.countAccurateByUserId(userId)
        
        val user = userRepository.findById(userId).orElse(null) ?: return
        user.totalPredictions = total.toInt()
        user.overallWinRate = if (total > 0) (accurate.toFloat() / total * 100) else 0f
        userRepository.save(user)
    }
    
    private fun PredictionRecord.toDto(): PredictionRecordDto = PredictionRecordDto(
        recordId = recordId!!,
        stockCode = stock.stockCode,
        stockName = stock.stockName,
        modelName = model.name,
        direction = direction,
        confidence = confidence,
        reasoning = reasoning,
        cost = cost,
        status = status,
        actualReturn = actualReturn,
        isAccurate = isAccurate,
        predictTime = predictTime
    )
}
