package com.cyberstock.repository

import com.cyberstock.entity.PredictionModel
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PredictionModelRepository : JpaRepository<PredictionModel, String> {
    
    fun findByIsActiveTrue(): List<PredictionModel>
    
    fun findByIsHotTrue(): List<PredictionModel>
    
    fun findByNameContainingIgnoreCase(name: String): List<PredictionModel>
}
