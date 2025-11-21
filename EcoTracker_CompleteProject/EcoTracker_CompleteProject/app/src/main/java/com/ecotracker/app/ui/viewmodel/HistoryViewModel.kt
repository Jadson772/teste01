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

@HiltViewModel class HistoryViewModel @Inject constructor(private val repo: MeasurementRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<List<MeasurementEntity>>(emptyList())
    val uiState: StateFlow<List<MeasurementEntity>> = _uiState.asStateFlow()

    init { fetch() }
    fun fetch() { viewModelScope.launch { repo.refresh(); repo.observeMeasurements().collect { _uiState.value = it } } }
}
