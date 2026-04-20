package me.example.android.weatherapp

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import me.example.android.weatherapp.service.LocationInfo
import weatherapp.domain.models.Current
import weatherapp.domain.models.Daily
import weatherapp.domain.models.FavoriteCity
import weatherapp.domain.models.FeelsLike
import weatherapp.domain.models.Hourly
import weatherapp.domain.models.Minutely
import weatherapp.domain.models.NetworkResult
import weatherapp.domain.models.OneCall
import weatherapp.domain.models.Temp
import weatherapp.domain.models.Weather
import weatherapp.domain.repository.FavoriteRepository
import weatherapp.domain.repository.OpenWeatherRepository
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: OpenWeatherRepository,
    private val favoriteRepository: FavoriteRepository,
) : ViewModel() {

    private val _oneCallWeather = MutableStateFlow<NetworkResult<OneCall>?>(NetworkResult.Empty)
    val oneCallWeather: StateFlow<NetworkResult<OneCall>?> = _oneCallWeather.asStateFlow()

    private val _selectedLocation = MutableStateFlow<LocationInfo?>(null)
    val selectedLocation: StateFlow<LocationInfo?> = _selectedLocation.asStateFlow()

    private val _isInitialLoadComplete = MutableStateFlow(false)
    val isInitialLoadComplete: StateFlow<Boolean> = _isInitialLoadComplete.asStateFlow()

    private val _favoriteCitiesState = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val favoriteCitiesState: StateFlow<Map<String, Boolean>> = _favoriteCitiesState.asStateFlow()

    private val _favoriteCities = MutableStateFlow<List<FavoriteCity>>(emptyList())
    val favoriteCities: StateFlow<List<FavoriteCity>> = _favoriteCities.asStateFlow()

    init {
        loadFavoriteCities()
    }

    fun fetchInitialData(lat: Double, lon: Double) {
        viewModelScope.launch {
            val baseTime = 1713610800L

            val mockWeather = OneCall(
                lat = lat,
                lon = lon,
                timezone = "Europe/Copenhagen",
                timezoneOffset = 0,
                current = Current(
                    dt = baseTime.toInt(),
                    sunrise = 1713585600,
                    sunset = 1713636000,
                    temp = 293.15,
                    feelsLike = 293.15,
                    pressure = 1013,
                    humidity = 60,
                    dewPoint = 283.15,
                    uvi = 1.0,
                    clouds = 20,
                    visibility = 10000,
                    windSpeed = 3.0,
                    windDeg = 180,
                    windGust = 5.0,
                    weather = listOf(
                        Weather(
                            id = 1,
                            main = "Clear",
                            description = "clear sky",
                            icon = "01d"
                        )
                    ),
                    rain = null,
                    snow = null
                ),
                minutely = List(10) { index ->
                    Minutely(
                        dt = (baseTime + index * 60).toInt(),
                        precipitation = 0.0
                    )
                },
                hourly = listOf(
                    Hourly(
                        dt = (baseTime + 0 * 3600).toInt(),
                        temp = 293.15,
                        feelsLike = 293.15,
                        pressure = 1013,
                        humidity = 60,
                        dewPoint = 283.15,
                        uvi = 1.0,
                        clouds = 20,
                        visibility = 10000,
                        windSpeed = 3.0,
                        windDeg = 180,
                        windGust = 5.0,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        pop = 0.0,
                        rain = null
                    ),
                    Hourly(
                        dt = (baseTime + 1 * 3600).toInt(),
                        temp = 294.15,
                        feelsLike = 294.15,
                        pressure = 1012,
                        humidity = 58,
                        dewPoint = 283.35,
                        uvi = 1.2,
                        clouds = 15,
                        visibility = 10000,
                        windSpeed = 3.2,
                        windDeg = 185,
                        windGust = 5.2,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        pop = 0.0,
                        rain = null
                    ),
                    Hourly(
                        dt = (baseTime + 2 * 3600).toInt(),
                        temp = 295.15,
                        feelsLike = 295.15,
                        pressure = 1012,
                        humidity = 57,
                        dewPoint = 283.55,
                        uvi = 1.4,
                        clouds = 14,
                        visibility = 10000,
                        windSpeed = 3.4,
                        windDeg = 190,
                        windGust = 5.4,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        pop = 0.0,
                        rain = null
                    ),
                    Hourly(
                        dt = (baseTime + 3 * 3600).toInt(),
                        temp = 296.15,
                        feelsLike = 296.15,
                        pressure = 1011,
                        humidity = 56,
                        dewPoint = 283.75,
                        uvi = 1.6,
                        clouds = 12,
                        visibility = 10000,
                        windSpeed = 3.6,
                        windDeg = 195,
                        windGust = 5.6,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        pop = 0.0,
                        rain = null
                    ),
                    Hourly(
                        dt = (baseTime + 4 * 3600).toInt(),
                        temp = 297.15,
                        feelsLike = 297.15,
                        pressure = 1011,
                        humidity = 55,
                        dewPoint = 283.95,
                        uvi = 1.8,
                        clouds = 10,
                        visibility = 10000,
                        windSpeed = 3.8,
                        windDeg = 200,
                        windGust = 5.8,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        pop = 0.0,
                        rain = null
                    ),
                    Hourly(
                        dt = (baseTime + 5 * 3600).toInt(),
                        temp = 296.65,
                        feelsLike = 296.65,
                        pressure = 1010,
                        humidity = 54,
                        dewPoint = 284.05,
                        uvi = 1.7,
                        clouds = 11,
                        visibility = 10000,
                        windSpeed = 4.0,
                        windDeg = 205,
                        windGust = 6.0,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        pop = 0.0,
                        rain = null
                    ),
                    Hourly(
                        dt = (baseTime + 6 * 3600).toInt(),
                        temp = 295.85,
                        feelsLike = 295.85,
                        pressure = 1010,
                        humidity = 55,
                        dewPoint = 283.85,
                        uvi = 1.5,
                        clouds = 14,
                        visibility = 10000,
                        windSpeed = 4.1,
                        windDeg = 210,
                        windGust = 6.2,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        pop = 0.0,
                        rain = null
                    ),
                    Hourly(
                        dt = (baseTime + 7 * 3600).toInt(),
                        temp = 294.85,
                        feelsLike = 294.85,
                        pressure = 1009,
                        humidity = 57,
                        dewPoint = 283.45,
                        uvi = 1.2,
                        clouds = 18,
                        visibility = 10000,
                        windSpeed = 4.2,
                        windDeg = 215,
                        windGust = 6.3,
                        weather = listOf(Weather(2, "Clouds", "few clouds", "02d")),
                        pop = 0.0,
                        rain = null
                    )
                ),
                daily = listOf(
                    Daily(
                        dt = (baseTime + 0 * 86400).toInt(),
                        sunrise = 1713585600,
                        sunset = 1713636000,
                        moonrise = 1713590000,
                        moonset = 1713630000,
                        moonPhase = 0.0,
                        temp = Temp(293.15, 289.15, 295.15, 290.15, 292.15, 289.65),
                        feelsLike = FeelsLike(293.15, 290.15, 292.15, 289.65),
                        pressure = 1013,
                        humidity = 60,
                        dewPoint = 283.15,
                        windSpeed = 3.0,
                        windDeg = 180,
                        windGust = 5.0,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        clouds = 20,
                        pop = 0.0,
                        rain = 0.0,
                        uvi = 1.0
                    ),
                    Daily(
                        dt = (baseTime + 1 * 86400).toInt(),
                        sunrise = 1713672000,
                        sunset = 1713722460,
                        moonrise = 1713676400,
                        moonset = 1713716400,
                        moonPhase = 0.1,
                        temp = Temp(294.15, 290.15, 296.15, 291.15, 293.15, 290.65),
                        feelsLike = FeelsLike(294.15, 291.15, 293.15, 290.65),
                        pressure = 1012,
                        humidity = 58,
                        dewPoint = 283.35,
                        windSpeed = 3.2,
                        windDeg = 190,
                        windGust = 5.2,
                        weather = listOf(Weather(2, "Clouds", "few clouds", "02d")),
                        clouds = 25,
                        pop = 0.0,
                        rain = 0.0,
                        uvi = 1.2
                    ),
                    Daily(
                        dt = (baseTime + 2 * 86400).toInt(),
                        sunrise = 1713758400,
                        sunset = 1713808920,
                        moonrise = 1713762800,
                        moonset = 1713802800,
                        moonPhase = 0.2,
                        temp = Temp(295.15, 291.15, 297.15, 292.15, 294.15, 291.65),
                        feelsLike = FeelsLike(295.15, 292.15, 294.15, 291.65),
                        pressure = 1011,
                        humidity = 57,
                        dewPoint = 283.55,
                        windSpeed = 3.4,
                        windDeg = 200,
                        windGust = 5.4,
                        weather = listOf(Weather(3, "Clouds", "scattered clouds", "03d")),
                        clouds = 30,
                        pop = 0.0,
                        rain = 0.0,
                        uvi = 1.4
                    ),
                    Daily(
                        dt = (baseTime + 3 * 86400).toInt(),
                        sunrise = 1713844800,
                        sunset = 1713895380,
                        moonrise = 1713849200,
                        moonset = 1713889200,
                        moonPhase = 0.3,
                        temp = Temp(296.15, 292.15, 298.15, 293.15, 295.15, 292.65),
                        feelsLike = FeelsLike(296.15, 293.15, 295.15, 292.65),
                        pressure = 1010,
                        humidity = 56,
                        dewPoint = 283.75,
                        windSpeed = 3.6,
                        windDeg = 210,
                        windGust = 5.6,
                        weather = listOf(Weather(4, "Clouds", "broken clouds", "04d")),
                        clouds = 40,
                        pop = 0.1,
                        rain = 0.0,
                        uvi = 1.6
                    ),
                    Daily(
                        dt = (baseTime + 4 * 86400).toInt(),
                        sunrise = 1713931200,
                        sunset = 1713981840,
                        moonrise = 1713935600,
                        moonset = 1713975600,
                        moonPhase = 0.4,
                        temp = Temp(294.15, 290.15, 296.15, 291.15, 293.15, 290.65),
                        feelsLike = FeelsLike(294.15, 291.15, 293.15, 290.65),
                        pressure = 1009,
                        humidity = 61,
                        dewPoint = 283.95,
                        windSpeed = 3.8,
                        windDeg = 220,
                        windGust = 5.8,
                        weather = listOf(Weather(10, "Rain", "light rain", "10d")),
                        clouds = 55,
                        pop = 0.3,
                        rain = 0.8,
                        uvi = 1.2
                    ),
                    Daily(
                        dt = (baseTime + 5 * 86400).toInt(),
                        sunrise = 1714017600,
                        sunset = 1714068300,
                        moonrise = 1714022000,
                        moonset = 1714062000,
                        moonPhase = 0.5,
                        temp = Temp(293.15, 289.15, 295.15, 290.15, 292.15, 289.65),
                        feelsLike = FeelsLike(293.15, 290.15, 292.15, 289.65),
                        pressure = 1011,
                        humidity = 63,
                        dewPoint = 283.45,
                        windSpeed = 3.4,
                        windDeg = 200,
                        windGust = 5.3,
                        weather = listOf(Weather(2, "Clouds", "few clouds", "02d")),
                        clouds = 35,
                        pop = 0.1,
                        rain = 0.0,
                        uvi = 1.0
                    ),
                    Daily(
                        dt = (baseTime + 6 * 86400).toInt(),
                        sunrise = 1714104000,
                        sunset = 1714154760,
                        moonrise = 1714108400,
                        moonset = 1714148400,
                        moonPhase = 0.6,
                        temp = Temp(292.15, 288.15, 294.15, 289.15, 291.15, 288.65),
                        feelsLike = FeelsLike(292.15, 289.15, 291.15, 288.65),
                        pressure = 1012,
                        humidity = 65,
                        dewPoint = 283.15,
                        windSpeed = 3.1,
                        windDeg = 190,
                        windGust = 5.0,
                        weather = listOf(Weather(1, "Clear", "clear sky", "01d")),
                        clouds = 20,
                        pop = 0.0,
                        rain = 0.0,
                        uvi = 0.9
                    )
                )
            )

            _oneCallWeather.value = NetworkResult.Success(mockWeather)
            _isInitialLoadComplete.value = true
        }
    }

    fun updateSelectedLocation(locationInfo: LocationInfo) {
        _selectedLocation.value = locationInfo
    }

    fun saveCityFavoriteState(cityName: String, isFavorite: Boolean) {
        viewModelScope.launch {
            favoriteRepository.saveFavoriteState(cityName, isFavorite)

            val updated = _favoriteCitiesState.value.toMutableMap()
            updated[cityName] = isFavorite
            _favoriteCitiesState.value = updated
        }
    }

    private fun loadFavoriteCities() {
        viewModelScope.launch {
            val list = favoriteRepository
                .getFavouriteList()
                .distinctBy { it.cityName }

            _favoriteCities.value = list
            _favoriteCitiesState.value = list.associate { it.cityName to true }
        }
    }

    fun addFavoriteCity(city: FavoriteCity) {
        viewModelScope.launch {
            favoriteRepository.addFavouriteCity(city)
            loadFavoriteCities()
        }
    }

    fun removeFavoriteCity(city: FavoriteCity) {
        viewModelScope.launch {
            favoriteRepository.removeFavouriteCity(city)
            loadFavoriteCities()
        }
    }

    fun saveWeatherData(context: Context, data: OneCall) {
        val sharedPref = context.getSharedPreferences("WeatherApp", Context.MODE_PRIVATE)

        sharedPref.edit()
            .putString("weatherData", Gson().toJson(data))
            .apply()
    }

    fun getSavedWeatherData(context: Context): OneCall? {
        val sharedPref = context.getSharedPreferences("WeatherApp", Context.MODE_PRIVATE)
        val dataString = sharedPref.getString("weatherData", null)

        return dataString?.let {
            Gson().fromJson(it, OneCall::class.java)
        }
    }
}