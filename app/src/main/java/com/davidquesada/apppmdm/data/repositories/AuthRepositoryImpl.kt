package com.davidquesada.apppmdm.data.repositories

import com.davidquesada.apppmdm.data.datasources.FirebaseAuthDataSource
import com.davidquesada.apppmdm.domain.models.User
import com.davidquesada.apppmdm.domain.repositories.AuthRepository

class AuthRepositoryImpl(
    private val authDataSource: FirebaseAuthDataSource
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<User> =
        authDataSource.login(email, password)

    override suspend fun register(email: String, password: String, displayName: String): Result<User> =
        authDataSource.register(email, password)

    override suspend fun resetPassword(email: String): Result<Unit> =
        authDataSource.resetPassword(email)

    override fun getCurrentUser(): User? = authDataSource.getCurrentUser()

    override fun logout() = authDataSource.logout()
}