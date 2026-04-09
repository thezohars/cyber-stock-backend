package com.cyberstock.repository

import com.cyberstock.entity.PredictionRecord
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface PredictionRecordRepository : JpaRepository<PredictionRecord, String> {
    
    fun findByUserUserIdOrderByPredictTimeDesc(userId: String, pageable: Pageable): Page<PredictionRecord>
    
    @Query("SELECT pr FROM PredictionRecord pr WHERE pr.user.userId = :userId ORDER BY pr.predictTime DESC")
    fun findByUserId(@Param("userId") userId: String): List<PredictionRecord>
    
    @Query("SELECT COUNT(pr) FROM PredictionRecord pr WHERE pr.user.userId = :userId")
    fun countByUserId(@Param("userId") userId: String): Long
    
    @Query("SELECT COUNT(pr) FROM PredictionRecord pr WHERE pr.user.userId = :userId AND pr.isAccurate = true")
    fun countAccurateByUserId(@Param("userId") userId: String): Long
    
    @Query("SELECT pr FROM PredictionRecord pr WHERE pr.user.userId = :userId AND pr.predictTime BETWEEN :start AND :end")
    fun findByUserIdAndDateRange(
        @Param("userId") userId: String,
        @Param("start") start: LocalDateTime,
        @Param("end") end: LocalDateTime
    ): List<PredictionRecord>
    
    fun findByModelModelId(modelId: String): List<PredictionRecord>
    
    fun findByStockStockCode(stockCode: String): List<PredictionRecord>
}
