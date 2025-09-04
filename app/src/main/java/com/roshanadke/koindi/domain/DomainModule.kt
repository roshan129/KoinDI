package com.roshanadke.koindi.domain

import com.roshanadke.koindi.domain.use_cases.GetAddressUseCase
import com.roshanadke.koindi.domain.use_cases.GetUserNameUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetUserNameUseCase(get()) }
    factory { GetAddressUseCase(get()) }
}