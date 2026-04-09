package com.cyberstock.service

import com.cyberstock.dto.CreateModelRequest
import com.cyberstock.dto.PredictionModelDto
import com.cyberstock.entity.PredictionModel
import com.cyberstock.repository.PredictionModelRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ModelService(private val modelRepository: PredictionModelRepository) {
    
    fun getAllModels(): List<PredictionModelDto> {
        return modelRepository.findAll().map { it.toDto() }
    }
    
    fun getActiveModels(): List<PredictionModelDto> {
        return modelRepository.findByIsActiveTrue().map { it.toDto() }
    }
    
    fun getHotModels(): List<PredictionModelDto> {
        return modelRepository.findByIsHotTrue().map { it.toDto() }
    }
    
    fun getModelById(modelId: String): PredictionModelDto? {
        return modelRepository.findById(modelId).orElse(null)?.toDto()
    }
    
    @Transactional
    fun createModel(request: CreateModelRequest): PredictionModelDto {
        require(!modelRepository.existsById(request.modelId)) {
            "Model ID ${request.modelId} already exists"
        }
        
        val model = PredictionModel(
            modelId = request.modelId,
            name = request.name,
            version = request.version,
            description = request.description,
            features = request.features,
            backtestReturn = request.backtestReturn,
            winRate = request.winRate,
            maxDrawdown = request.maxDrawdown,
            cost = request.cost,
            isHot = request.isHot
        )
        
        return modelRepository.save(model).toDto()
    }
    
    @Transactional
    fun createModelsBatch(requests: List<CreateModelRequest>): List<PredictionModelDto> {
        val models = requests
            .filter { !modelRepository.existsById(it.modelId) }
            .map { req ->
                PredictionModel(
                    modelId = req.modelId,
                    name = req.name,
                    version = req.version,
                    description = req.description,
                    features = req.features,
                    backtestReturn = req.backtestReturn,
                    winRate = req.winRate,
                    maxDrawdown = req.maxDrawdown,
                    cost = req.cost,
                    isHot = req.isHot
                )
            }
        
        return modelRepository.saveAll(models).map { it.toDto() }
    }
    
    @Transactional
    fun updateModelActive(modelId: String, active: Boolean): PredictionModelDto? {
        val model = modelRepository.findById(modelId).orElse(null) ?: return null
        val updated = model.copy(isActive = active)
        return modelRepository.save(updated).toDto()
    }
    
    @Transactional
    fun deleteModel(modelId: String) {
        modelRepository.deleteById(modelId)
    }
    
    private fun PredictionModel.toDto(): PredictionModelDto = PredictionModelDto(
        modelId = modelId,
        name = name,
        version = version,
        description = description,
        features = features,
        backtestReturn = backtestReturn,
        winRate = winRate,
        maxDrawdown = maxDrawdown,
        cost = cost,
        isHot = isHot,
        isActive = isActive
    )
}
