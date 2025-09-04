package com.roshanadke.koindi.domain.use_cases

import com.roshanadke.koindi.domain.AuthRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class GetAddressUseCase(
    private val authRepo: AuthRepo
) {

    operator fun invoke() = flow<String> {
        emit(authRepo.getAddress())

    }.catch {t ->
        emit("Error fetching address")
    }.flowOn(Dispatchers.IO)
}