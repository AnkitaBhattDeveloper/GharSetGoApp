package com.xcube.construction.xcubeLib.retrofit

import com.xcube.construction.xcubeLib.retrofit.interfaces.CountryStateCityApi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URL = "https://api.countrystatecity.in/v1/"
    private const val API_KEY = "bE85ekxJTjVKaXE2UmtUa1RKODVWbzViR0NaUTBBRGtIS2YybmRZQQ=="

    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("X-CSCAPI-KEY", API_KEY)
                .build()
            chain.proceed(request)
        }
        .build()

    val api: CountryStateCityApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CountryStateCityApi::class.java)
    }
}
