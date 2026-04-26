package com.pearlink.app.di

import android.content.Context
import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.remote.ConnectionManager
import com.pearlink.app.data.remote.GrpcClient
import com.pearlink.app.data.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {
    @Provides
    @Singleton
    fun provideConnectionRepository(
        connectionManager: ConnectionManager,
        dataStore: PearLinkDataStore
    ): ConnectionRepository {
        return ConnectionRepository(connectionManager, dataStore)
    }

    @Provides
    @Singleton
    fun provideSettingsRepository(dataStore: PearLinkDataStore): SettingsRepository {
        return SettingsRepository(dataStore)
    }

    @Provides
    @Singleton
    fun provideClipboardRepository(
        grpcClient: GrpcClient,
        context: Context
    ): ClipboardRepository {
        return ClipboardRepository(grpcClient, context)
    }

    @Provides
    @Singleton
    fun provideFileRepository(grpcClient: GrpcClient): FileRepository {
        return FileRepository(grpcClient)
    }

    @Provides
    @Singleton
    fun provideNotificationRepository(grpcClient: GrpcClient): NotificationRepository {
        return NotificationRepository(grpcClient)
    }
}
