package com.cyberstock.dto

data class PredictionModelDto(
    val modelId: String,
    val name: String,
    val version: String,
    val description: String?,
    val features: List<String>,
    val backtestReturn: Float?,
    val winRate: Float?,
    val maxDrawdown: Float?,
    val cost: Int,
    val isHot: Boolean,
    val isActive: Boolean
)

data class CreateModelRequest(
    val modelId: String,
    val name: String,
    val version: String,
    val description: String? = null,
    val features: List<String> = emptyList(),
    val backtestReturn: Float? = null,
    val winRate: Float? = null,
    val maxDrawdown: Float? = null,
    val cost: Int = 10,
    val isHot: Boolean = false
)
