package com.cyberstock.repository

import com.cyberstock.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface UserRepository : JpaRepository<User, String> {
    
    fun findByDeviceId(deviceId: String): Optional<User>
    
    fun existsByDeviceId(deviceId: String): Boolean
}
