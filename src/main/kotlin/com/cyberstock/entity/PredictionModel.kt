package com.cyberstock.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "prediction_models")
data class PredictionModel(
    @Id
    @Column(name = "model_id", length = 50)
    val modelId: String,  // 模型ID，如 lstm-v3
    
    @Column(name = "name", nullable = false, length = 100)
    val name: String,  // 模型名称
    
    @Column(name = "version", nullable = false, length = 20)
    val version: String,  // 版本号
    
    @Column(name = "description", length = 500)
    val description: String? = null,  // 模型描述
    
    @ElementCollection
    @CollectionTable(
        name = "model_features",
        joinColumns = [JoinColumn(name = "model_id")]
    )
    @Column(name = "feature")
    val features: List<String> = emptyList(),  // 使用的特征列表
    
    @Column(name = "backtest_return")
    val backtestReturn: Float? = null,  // 回测收益率 %
    
    @Column(name = "win_rate")
    val winRate: Float? = null,  // 胜率 %
    
    @Column(name = "max_drawdown")
    val maxDrawdown: Float? = null,  // 最大回撤 %
    
    @Column(name = "cost", nullable = false)
    val cost: Int = 10,  // 使用成本（积分）
    
    @Column(name = "is_hot")
    val isHot: Boolean = false,  // 是否热门模型
    
    @Column(name = "is_active")
    val isActive: Boolean = true,  // 是否可用
    
    @Column(name = "update_time")
    val updateTime: LocalDateTime = LocalDateTime.now(),
    
    @Column(name = "created_at")
    val createdAt: LocalDateTime = LocalDateTime.now()
)
