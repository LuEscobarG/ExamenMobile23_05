package com.ucb.app.FeatureProfile.presentation.state

sealed interface FeatureProfileEffect {
    data class ShowError(val message: String) : FeatureProfileEffect
    object Success : FeatureProfileEffect
}
