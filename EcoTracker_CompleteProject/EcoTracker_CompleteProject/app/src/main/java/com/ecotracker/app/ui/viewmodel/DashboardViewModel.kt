package com.ecotracker.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.ecotracker.app.data.local.MeasurementEntity
import com.ecotracker.app.data.repository.MeasurementRepository

sealed class UiState<out T> { object Loading : UiState<Nothing>() ; data class Success<T>(val data: T) : UiState<T>() ; data class Error(val message: String) : UiState<Nothing>() }

@HiltViewModel
class DashboardViewModel @Inject constructor(private val repo: MeasurementRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<List<MeasurementEntity>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<MeasurementEntity>>> = _uiState.asStateFlow()

    init { load() }

    fun load(city: String? = null) { viewModelScope.launch { try { repo.refresh(city); repo.observeMeasurements().collect { _uiState.value = UiState.Success(it) } } catch (e: Exception) { _uiState.value = UiState.Error(e.localizedMessage ?: "Erro") } } }
}
