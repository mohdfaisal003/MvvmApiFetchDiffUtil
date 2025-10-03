package com.mohd.dev.network

import com.mohd.dev.BuildConfig
import okhttp3.CertificatePinner
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object NetworkModule {
    private val headerInterceptor = Interceptor { chain ->
        val request = chain.request().newBuilder()
            .addHeader("Accept", "application/json")
            .build()
        chain.proceed(request)
    }

    // Optional: certificate pinning. To use, replace example host and pins with real values.
    private val certificatePinner = CertificatePinner.Builder()
        // Example: Certificate pin for fakestoreapi.com (placeholder). Replace with real pins if pinning.
        //.add("fakestoreapi.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
        .build()

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder().addInterceptor(headerInterceptor)
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .certificatePinner(certificatePinner)
            .retryOnConnectionFailure(true)
            .build()
    }

    val api: ApiServices by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiServices::class.java)
    }
}