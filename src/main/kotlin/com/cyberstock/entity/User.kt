package com.cyberstock.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "users")
data class User(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id")
    val userId: String? = null,  // 用户ID，自动生成
    
    @Column(name = "device_id", unique = true, length = 100)
    val deviceId: String,  // 设备ID，作为匿名用户的标识
    
    @Column(name = "nickname", length = 50)
    var nickname: String? = null,  // 用户昵称
    
    @Column(name = "points", nullable = false)
    var points: Int = 100,  // 初始积分
    
    @Column(name = "monthly_return")
    var monthlyReturn: Float = 0f,  // 本月收益 %
    
    @Column(name = "total_predictions")
    var totalPredictions: Int = 0,  // 总预测次数
    
    @Column(name = "overall_win_rate")
    var overallWinRate: Float = 0f,  // 总胜率 %
    
    @Column(name = "created_at")
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(name = "last_login")
    var lastLogin: LocalDateTime = LocalDateTime.now()
) {
    @PreUpdate
    fun onUpdate() {
        lastLogin = LocalDateTime.now()
    }
    
    fun updatePoints(delta: Int): Int {
        points = (points + delta).coerceAtLeast(0)
        return points
    }
}
