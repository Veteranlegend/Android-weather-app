package weatherapp.domain.repository

import kotlinx.coroutines.flow.Flow
import weatherapp.domain.models.CurrentWeather
import weatherapp.domain.models.FiveDayWeatherForecast
import weatherapp.domain.models.NetworkResult

interface OpenWeatherRepository {

    suspend fun fetchCurrentWeather(city: String): Flow<NetworkResult<CurrentWeather>>

    suspend fun fetchFiveDayWeather(city: String): Flow<NetworkResult<FiveDayWeatherForecast>>
}