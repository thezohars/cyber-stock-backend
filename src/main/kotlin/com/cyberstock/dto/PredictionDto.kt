package com.cyberstock.dto

import com.cyberstock.entity.PredictionDirection
import com.cyberstock.entity.PredictionStatus
import java.time.LocalDateTime

data class PredictionRequest(
    val deviceId: String,
    val modelId: String,
    val stockCode: String
)

data class PredictionResponse(
    val recordId: String,
    val stockCode: String,
    val stockName: String,
    val modelName: String,
    val direction: PredictionDirection,
    val confidence: Float,
    val reasoning: String?,
    val cost: Int,
    val remainingPoints: Int,
    val predictTime: LocalDateTime
)

data class PredictionRecordDto(
    val recordId: String,
    val stockCode: String,
    val stockName: String,
    val modelName: String,
    val direction: PredictionDirection,
    val confidence: Float?,
    val reasoning: String?,
    val cost: Int,
    val status: PredictionStatus,
    val actualReturn: Float?,
    val isAccurate: Boolean?,
    val predictTime: LocalDateTime
)

data class PredictionHistoryResponse(
    val records: List<PredictionRecordDto>,
    val total: Long,
    val page: Int,
    val size: Int
)
