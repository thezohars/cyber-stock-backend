package com.cyberstock.controller

import com.cyberstock.dto.ApiResponse
import com.cyberstock.dto.CreateModelRequest
import com.cyberstock.dto.PredictionModelDto
import com.cyberstock.service.ModelService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/models")
class ModelController(private val modelService: ModelService) {
    
    @GetMapping
    fun getAllModels(): ApiResponse<List<PredictionModelDto>> {
        val models = modelService.getAllModels()
        return ApiResponse.success(models)
    }
    
    @GetMapping("/active")
    fun getActiveModels(): ApiResponse<List<PredictionModelDto>> {
        val models = modelService.getActiveModels()
        return ApiResponse.success(models)
    }
    
    @GetMapping("/hot")
    fun getHotModels(): ApiResponse<List<PredictionModelDto>> {
        val models = modelService.getHotModels()
        return ApiResponse.success(models)
    }
    
    @GetMapping("/{modelId}")
    fun getModelById(@PathVariable modelId: String): ApiResponse<PredictionModelDto> {
        val model = modelService.getModelById(modelId)
        return if (model != null) {
            ApiResponse.success(model)
        } else {
            ApiResponse.error("Model not found")
        }
    }
    
    @PostMapping
    fun createModel(@RequestBody request: CreateModelRequest): ApiResponse<PredictionModelDto> {
        return try {
            val model = modelService.createModel(request)
            ApiResponse.success(model, "Model created successfully")
        } catch (e: IllegalArgumentException) {
            ApiResponse.error(e.message ?: "Failed to create model")
        }
    }
    
    @PostMapping("/batch")
    fun createModelsBatch(@RequestBody requests: List<CreateModelRequest>): ApiResponse<List<PredictionModelDto>> {
        val models = modelService.createModelsBatch(requests)
        return ApiResponse.success(models, "${models.size} models created successfully")
    }
    
    @PatchMapping("/{modelId}/active")
    fun updateModelActive(
        @PathVariable modelId: String,
        @RequestParam active: Boolean
    ): ApiResponse<PredictionModelDto> {
        val model = modelService.updateModelActive(modelId, active)
        return if (model != null) {
            ApiResponse.success(model, "Model updated successfully")
        } else {
            ApiResponse.error("Model not found")
        }
    }
    
    @DeleteMapping("/{modelId}")
    fun deleteModel(@PathVariable modelId: String): ApiResponse<Unit> {
        modelService.deleteModel(modelId)
        return ApiResponse.success(Unit, "Model deleted successfully")
    }
}
