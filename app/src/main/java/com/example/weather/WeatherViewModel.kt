package com.example.weather

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather.api.Constants
import com.example.weather.api.NetworkResponse
import com.example.weather.api.RetrofitInstance
import com.example.weather.api.WeatherModel
import kotlinx.coroutines.launch

class WeatherViewModel: ViewModel() {

    private val weatherApi = RetrofitInstance.weatherApi
    private val _weatherData = MutableLiveData<NetworkResponse<WeatherModel>>()
    val weatherData: MutableLiveData<NetworkResponse<WeatherModel>> = _weatherData

    fun getData(city: String) {
        _weatherData.value = NetworkResponse.Loading
        Log.i("City name is", city)
        viewModelScope.launch {
            try {
                val response = weatherApi.getCurrentWeather(apiKey = Constants.apiKey, cityName = city)
                if(response.isSuccessful) {
                    response.body()?.let {
                        Log.i("Response is", it.toString())
                        _weatherData.value = NetworkResponse.Success(it)
                    }
                } else {
                    _weatherData.value = NetworkResponse.Error("Failed to load data")
                }
            }
            catch (e: Exception) {
                _weatherData.value = NetworkResponse.Error("Failed to load data")
            }
        }
    }
}