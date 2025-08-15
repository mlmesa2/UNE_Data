package com.mlmesa.unedata.di

import com.mlmesa.unedata.BuildConfig
import com.mlmesa.unedata.data.remote.RetrofitUneDataNetwork
import com.mlmesa.unedata.data.remote.UneDataNetworkDataSource
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.Call
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = false
    }

    @Provides
    @Singleton
    fun uneDataCallFactory(): Call.Factory = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(
            HttpLoggingInterceptor().apply {
                if (BuildConfig.DEBUG) {
                    setLevel(HttpLoggingInterceptor.Level.BODY)
                }
            },
        ).build()

}

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkDataSourceModule{

   @Binds
    abstract fun bindNetworkDataSource(retrofitUneDataNetwork: RetrofitUneDataNetwork): UneDataNetworkDataSource

}