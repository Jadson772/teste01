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

@HiltViewModel class DetailViewModel @Inject constructor(private val repo: MeasurementRepository) : ViewModel() {
    private val _item = MutableStateFlow<MeasurementEntity?>(null)
    val item: StateFlow<MeasurementEntity?> = _item.asStateFlow()

    fun loadById(id: String) { viewModelScope.launch { repo.refresh(); repo.observeMeasurements().collect { list -> _item.value = list.find { it.id == id } } } }
}
