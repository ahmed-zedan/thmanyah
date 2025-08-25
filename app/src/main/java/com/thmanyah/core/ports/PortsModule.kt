package com.thmanyah.core.ports

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PortsModule {

    @Provides
    @Singleton
    fun providePorts(): Ports {
        return CoroutinePorts()
    }
}
