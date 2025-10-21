package com.filippo.koinplayground.di

import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Module
import org.koin.core.annotation.Named

@Module
@Configuration
actual class PlatformModule {

    @Factory
    @Named("PlatformString")
    fun providePlatformString() = "Android String"
}