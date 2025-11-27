package com.xcube.construction.xcubeLib.retrofit.interfaces

import com.xcube.construction.xcubeLib.retrofit.dataModel.City
import com.xcube.construction.xcubeLib.retrofit.dataModel.States
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path

interface CountryStateCityApi {

    @GET("countries/IN/states")
    suspend fun getStates(): List<States>

    @GET("countries/IN/states/{stateCode}/cities")
    suspend fun getCities(@Path("stateCode") stateCode: String): List<City>
}