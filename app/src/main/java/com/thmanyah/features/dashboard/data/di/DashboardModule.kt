package com.thmanyah.features.dashboard.data.di

import com.thmanyah.features.dashboard.data.DashboardRepositoryImpl
import com.thmanyah.features.dashboard.data.remote.DashboardRemoteSource
import com.thmanyah.features.dashboard.data.remote.DashboardRemoteSourceImpl
import com.thmanyah.features.dashboard.domain.DashboardRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface DashboardModuleBinder {

    @Binds
    fun bindDashboardRemoteSource(impl: DashboardRemoteSourceImpl): DashboardRemoteSource

    @Binds
    fun bindDashboardRepository(impl: DashboardRepositoryImpl): DashboardRepository
}