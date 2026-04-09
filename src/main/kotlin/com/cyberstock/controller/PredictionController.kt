package com.cyberstock.controller

import com.cyberstock.dto.*
import com.cyberstock.service.PredictionService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/predictions")
class PredictionController(private val predictionService: PredictionService) {
    
    @PostMapping
    fun createPrediction(@RequestBody request: PredictionRequest): ApiResponse<PredictionResponse> {
        return try {
            val response = predictionService.createPrediction(request)
            ApiResponse.success(response, "Prediction completed successfully")
        } catch (e: IllegalArgumentException) {
            ApiResponse.error(e.message ?: "Failed to create prediction")
        } catch (e: IllegalStateException) {
            ApiResponse.error(e.message ?: "Prediction failed")
        }
    }
    
    @GetMapping
    fun getUserPredictions(
        @RequestParam deviceId: String,
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): ApiResponse<PredictionHistoryResponse> {
        return try {
            val response = predictionService.getUserPredictions(deviceId, page, size)
            ApiResponse.success(response)
        } catch (e: IllegalArgumentException) {
            ApiResponse.error(e.message ?: "Failed to get predictions")
        }
    }
    
    @GetMapping("/{recordId}")
    fun getPredictionById(@PathVariable recordId: String): ApiResponse<PredictionRecordDto> {
        val prediction = predictionService.getPredictionById(recordId)
        return if (prediction != null) {
            ApiResponse.success(prediction)
        } else {
            ApiResponse.error("Prediction not found")
        }
    }
    
    @DeleteMapping("/{recordId}")
    fun deletePrediction(@PathVariable recordId: String): ApiResponse<Unit> {
        predictionService.deletePrediction(recordId)
        return ApiResponse.success(Unit, "Prediction deleted successfully")
    }
}
