package com.example.laboratorna9

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.laboratorna9.data.AppDatabase
import com.example.laboratorna9.data.LocationEntity
import com.example.laboratorna9.data.LocationRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Date

class LocationViewModel(application: Application) : AndroidViewModel(application) {

    // Ініціалізуємо базу та репозиторій вручну (оскільки без Hilt)
    private val database = AppDatabase.getInstance(application)
    private val repo = LocationRepository(application, database.locationDao())

    // Список локацій з БД, який автоматично оновлює UI
    val locations: StateFlow<List<LocationEntity>> = repo.observeCachedLocations()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    // Статус для показу повідомлень користувачу
    private val _status = MutableStateFlow("Готово")
    val status: StateFlow<String> = _status

    fun fetchAndSaveCurrentLocation() {
        viewModelScope.launch {
            _status.value = "Пошук супутників..."
            val location = repo.requestCurrentLocation()
            if (location != null) {
                repo.saveLocationToDb(location)
                _status.value = "Збережено: ${Date(location.time)}"
            } else {
                _status.value = "Помилка: локація недоступна"
            }
        }
    }

    fun clearCache() {
        viewModelScope.launch {
            repo.clearCache()
            _status.value = "Кеш очищено"
        }
    }
}