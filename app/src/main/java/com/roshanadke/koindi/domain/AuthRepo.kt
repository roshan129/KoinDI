package com.roshanadke.koindi.domain

interface AuthRepo {

    suspend fun getUsername(): String

    suspend fun getAddress(): String
}