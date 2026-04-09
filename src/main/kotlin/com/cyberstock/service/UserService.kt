package com.cyberstock.service

import com.cyberstock.dto.CreateUserRequest
import com.cyberstock.dto.UpdateNicknameRequest
import com.cyberstock.dto.UserDto
import com.cyberstock.entity.User
import com.cyberstock.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(private val userRepository: UserRepository) {
    
    companion object {
        const val INITIAL_POINTS = 100
    }
    
    fun getUserById(userId: String): UserDto? {
        return userRepository.findById(userId).orElse(null)?.toDto()
    }
    
    fun getUserByDeviceId(deviceId: String): UserDto? {
        return userRepository.findByDeviceId(deviceId).orElse(null)?.toDto()
    }
    
    @Transactional
    fun getOrCreateUser(request: CreateUserRequest): UserDto {
        val existing = userRepository.findByDeviceId(request.deviceId).orElse(null)
        
        return if (existing != null) {
            // 更新最后登录时间
            existing.lastLogin = java.time.LocalDateTime.now()
            userRepository.save(existing).toDto()
        } else {
            // 创建新用户
            val newUser = User(
                deviceId = request.deviceId,
                nickname = request.nickname ?: "用户${request.deviceId.takeLast(6)}",
                points = INITIAL_POINTS
            )
            userRepository.save(newUser).toDto()
        }
    }
    
    @Transactional
    fun updateNickname(deviceId: String, request: UpdateNicknameRequest): UserDto? {
        val user = userRepository.findByDeviceId(deviceId).orElse(null) ?: return null
        user.nickname = request.nickname
        return userRepository.save(user).toDto()
    }
    
    @Transactional
    fun updatePoints(deviceId: String, delta: Int): UserDto? {
        val user = userRepository.findByDeviceId(deviceId).orElse(null) ?: return null
        user.updatePoints(delta)
        return userRepository.save(user).toDto()
    }
    
    @Transactional
    fun deleteUser(userId: String) {
        userRepository.deleteById(userId)
    }
    
    private fun User.toDto(): UserDto = UserDto(
        userId = userId!!,
        nickname = nickname,
        points = points,
        monthlyReturn = monthlyReturn,
        totalPredictions = totalPredictions,
        overallWinRate = overallWinRate,
        lastLogin = lastLogin
    )
}
