package com.cyberstock.controller

import com.cyberstock.dto.*
import com.cyberstock.service.UserService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(private val userService: UserService) {
    
    @GetMapping("/{userId}")
    fun getUserById(@PathVariable userId: String): ApiResponse<UserDto> {
        val user = userService.getUserById(userId)
        return if (user != null) {
            ApiResponse.success(user)
        } else {
            ApiResponse.error("User not found")
        }
    }
    
    @GetMapping("/device/{deviceId}")
    fun getUserByDeviceId(@PathVariable deviceId: String): ApiResponse<UserDto> {
        val user = userService.getUserByDeviceId(deviceId)
        return if (user != null) {
            ApiResponse.success(user)
        } else {
            ApiResponse.error("User not found")
        }
    }
    
    @PostMapping("/register")
    fun registerOrLogin(@RequestBody request: CreateUserRequest): ApiResponse<UserDto> {
        val user = userService.getOrCreateUser(request)
        val message = if (user.points == 100) "New user created" else "User logged in"
        return ApiResponse.success(user, message)
    }
    
    @PatchMapping("/device/{deviceId}/nickname")
    fun updateNickname(
        @PathVariable deviceId: String,
        @RequestBody request: UpdateNicknameRequest
    ): ApiResponse<UserDto> {
        val user = userService.updateNickname(deviceId, request)
        return if (user != null) {
            ApiResponse.success(user, "Nickname updated successfully")
        } else {
            ApiResponse.error("User not found")
        }
    }
    
    @PatchMapping("/device/{deviceId}/points")
    fun updatePoints(
        @PathVariable deviceId: String,
        @RequestBody request: PointsUpdateRequest
    ): ApiResponse<UserDto> {
        val user = userService.updatePoints(deviceId, request.delta)
        return if (user != null) {
            val message = if (request.delta > 0) "Points added" else "Points deducted"
            ApiResponse.success(user, message)
        } else {
            ApiResponse.error("User not found")
        }
    }
    
    @DeleteMapping("/{userId}")
    fun deleteUser(@PathVariable userId: String): ApiResponse<Unit> {
        userService.deleteUser(userId)
        return ApiResponse.success(Unit, "User deleted successfully")
    }
}
