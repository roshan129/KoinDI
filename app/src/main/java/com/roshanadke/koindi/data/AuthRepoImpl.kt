package com.roshanadke.koindi.data

import com.roshanadke.koindi.domain.AuthRepo
import kotlinx.coroutines.delay


class AuthRepoImpl : AuthRepo {
    override suspend fun getUsername(): String {
        delay(1000)
        return "Roshan"
    }

    override suspend fun getAddress(): String {
        delay(2000)
        return "Hyderabad"
    }

}