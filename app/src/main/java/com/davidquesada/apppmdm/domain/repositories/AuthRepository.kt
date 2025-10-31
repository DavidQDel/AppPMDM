package com.davidquesada.apppmdm.domain.repositories
import com.davidquesada.apppmdm.domain.models.User

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(email: String, password: String, displayName: String): Result<User>
    suspend fun resetPassword(email: String): Result<Unit>
    fun getCurrentUser(): User?
    fun logout()
}