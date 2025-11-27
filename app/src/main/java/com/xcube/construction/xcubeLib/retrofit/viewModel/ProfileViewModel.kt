package com.xcube.construction.xcubeLib.retrofit.viewModel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xcube.construction.xcubeLib.retrofit.ApiClient
import com.xcube.construction.xcubeLib.retrofit.ApiClient.api
import com.xcube.construction.xcubeLib.retrofit.dataModel.City
import com.xcube.construction.xcubeLib.retrofit.dataModel.States
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {
    private val _states = mutableStateOf<List<States>>(emptyList())
    val states: State<List<States>> get() = _states

    private val _cities = mutableStateOf<List<City>>(emptyList())
    val cities: State<List<City>> get() = _cities

    init {
        fetchStates()
    }


    fun fetchStates() {
        viewModelScope.launch {
            try {
                val response = ApiClient.api.getStates()
                _states.value = response
                val maharashtra = response.find { it.iso2 == "UT" }
                Log.e("TAG", "fetchStates: ut ---- UT $maharashtra")
                if (maharashtra != null) {
                    val cityResponse = ApiClient.api.getCities(maharashtra.iso2)
                    _cities.value = cityResponse
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
