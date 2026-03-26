package com.ucb.app.FeatureProfile.presentation.state

data class FeatureProfileUiState(
    val id: String = "1",
    val name: String = "",
    val lastname: String = "",
    val picture: String = "",
    val maritalStatus: String = "",
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)
