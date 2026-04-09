package com.cyberstock.dto

import java.time.LocalDateTime

data class UserDto(
    val userId: String,
    val nickname: String?,
    val points: Int,
    val monthlyReturn: Float,
    val totalPredictions: Int,
    val overallWinRate: Float,
    val lastLogin: LocalDateTime
)

data class CreateUserRequest(
    val deviceId: String,
    val nickname: String? = null
)

data class UpdateNicknameRequest(
    val nickname: String
)

data class PointsUpdateRequest(
    val delta: Int
)
