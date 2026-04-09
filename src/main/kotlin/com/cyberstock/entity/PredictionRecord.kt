package com.cyberstock.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "prediction_records")
data class PredictionRecord(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "record_id")
    val recordId: String? = null,  // 记录ID
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User,  // 关联用户
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id", nullable = false)
    val model: PredictionModel,  // 使用的模型
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_code", nullable = false)
    val stock: Stock,  // 预测的股票
    
    @Column(name = "predict_time", nullable = false)
    val predictTime: LocalDateTime = LocalDateTime.now(),  // 预测时间
    
    @Column(name = "target_date", length = 20)
    val targetDate: String? = null,  // 预测目标日期
    
    @Enumerated(EnumType.STRING)
    @Column(name = "direction", nullable = false, length = 10)
    val direction: PredictionDirection,  // 预测方向：UP, DOWN
    
    @Column(name = "confidence")
    val confidence: Float? = null,  // 置信度 0-1
    
    @Column(name = "reasoning", length = 1000)
    val reasoning: String? = null,  // 预测理由
    
    @Column(name = "cost", nullable = false)
    val cost: Int,  // 消耗的积分
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    val status: PredictionStatus = PredictionStatus.COMPLETED,  // 状态
    
    @Column(name = "actual_return")
    val actualReturn: Float? = null,  // 实际收益率（后续更新）
    
    @Column(name = "is_accurate")
    val isAccurate: Boolean? = null,  // 是否预测准确
    
    @Column(name = "created_at")
    val createdAt: LocalDateTime = LocalDateTime.now()
)

enum class PredictionDirection {
    UP,   // 上涨
    DOWN  // 下跌
}

enum class PredictionStatus {
    PENDING,    // 等待中
    PROCESSING, // 处理中
    COMPLETED,  // 已完成
    FAILED      // 失败
}
