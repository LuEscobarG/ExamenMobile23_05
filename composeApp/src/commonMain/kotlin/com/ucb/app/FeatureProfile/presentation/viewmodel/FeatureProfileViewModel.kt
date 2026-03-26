package com.ucb.app.FeatureProfile.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.app.FeatureProfile.domain.model.FeatureProfileModel
import com.ucb.app.FeatureProfile.domain.usecase.GetFeatureProfileUseCase
import com.ucb.app.FeatureProfile.domain.usecase.UpdateFeatureProfileUseCase
import com.ucb.app.FeatureProfile.presentation.state.FeatureProfileEffect
import com.ucb.app.FeatureProfile.presentation.state.FeatureProfileEvent
import com.ucb.app.FeatureProfile.presentation.state.FeatureProfileUiState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FeatureProfileViewModel(
    private val getFeatureProfileUseCase: GetFeatureProfileUseCase,
    private val updateFeatureProfileUseCase: UpdateFeatureProfileUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(FeatureProfileUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<FeatureProfileEffect>()
    val effect = _effect.asSharedFlow()

    init {
        // onEvent(FeatureProfileEvent.LoadProfile) // Comentado para que los campos aparezcan vacíos al inicio
    }

    fun onEvent(event: FeatureProfileEvent) {
        when (event) {
            is FeatureProfileEvent.LoadProfile -> loadProfile()
            is FeatureProfileEvent.OnNameChanged -> _uiState.value = _uiState.value.copy(name = event.value)
            is FeatureProfileEvent.OnLastnameChanged -> _uiState.value = _uiState.value.copy(lastname = event.value)
            is FeatureProfileEvent.OnPictureChanged -> _uiState.value = _uiState.value.copy(picture = event.value)
            is FeatureProfileEvent.OnMaritalStatusChanged -> _uiState.value = _uiState.value.copy(maritalStatus = event.value)
            is FeatureProfileEvent.OnSaveClicked -> saveProfile()
        }
    }

    private fun loadProfile() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val profile = getFeatureProfileUseCase(_uiState.value.id)
            if (profile != null) {
                _uiState.value = _uiState.value.copy(
                    name = profile.name,
                    lastname = profile.lastname,
                    picture = profile.picture,
                    maritalStatus = profile.maritalstatus,
                    isLoading = false
                )
            } else {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    private fun saveProfile() {
        val state = _uiState.value
        if (state.name.isBlank() || state.lastname.isBlank() || state.picture.isBlank() || state.maritalStatus.isBlank()) {
            viewModelScope.launch {
                _effect.emit(FeatureProfileEffect.ShowError("Todos los campos son obligatorios"))
            }
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val profile = FeatureProfileModel(
                id = state.id,
                name = state.name,
                lastname = state.lastname,
                picture = state.picture,
                maritalstatus = state.maritalStatus
            )
            updateFeatureProfileUseCase(profile)
            _uiState.value = _uiState.value.copy(isLoading = false, isSuccess = true)
            _effect.emit(FeatureProfileEffect.Success)
        }
    }
}
