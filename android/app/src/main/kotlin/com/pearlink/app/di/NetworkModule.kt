package com.pearlink.app.di

import android.content.Context
import com.pearlink.app.data.local.CertificateManager
import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.remote.ConnectionManager
import com.pearlink.app.data.remote.GrpcClient
import com.pearlink.app.data.remote.WebSocketClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideGrpcClient(
        dataStore: PearLinkDataStore,
        certificateManager: CertificateManager
    ): GrpcClient {
        return GrpcClient(dataStore, certificateManager)
    }

    @Provides
    @Singleton
    fun provideWebSocketClient(
        dataStore: PearLinkDataStore,
        certificateManager: CertificateManager
    ): WebSocketClient {
        return WebSocketClient(dataStore, certificateManager)
    }

    @Provides
    @Singleton
    fun provideConnectionManager(
        grpcClient: GrpcClient,
        dataStore: PearLinkDataStore,
        @ApplicationContext context: Context
    ): ConnectionManager {
        return ConnectionManager(grpcClient, dataStore, context)
    }
}
