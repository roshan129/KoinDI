package com.roshanadke.koindi.data

import com.roshanadke.koindi.domain.AuthRepo
import org.koin.dsl.module


val dataModule = module {
    factory<AuthRepo> {
        AuthRepoImpl()
    }
}