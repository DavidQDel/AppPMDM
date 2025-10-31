package com.davidquesada.apppmdm.domain.usecases
import com.davidquesada.apppmdm.domain.repositories.AuthRepository


class LoginUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String) =
        authRepository.login(email, password)
}