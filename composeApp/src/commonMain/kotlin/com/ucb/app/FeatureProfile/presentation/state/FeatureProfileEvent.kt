package com.ucb.app.FeatureProfile.presentation.state

sealed interface FeatureProfileEvent {
    data class OnNameChanged(val value: String) : FeatureProfileEvent
    data class OnLastnameChanged(val value: String) : FeatureProfileEvent
    data class OnPictureChanged(val value: String) : FeatureProfileEvent
    data class OnMaritalStatusChanged(val value: String) : FeatureProfileEvent
    object OnSaveClicked : FeatureProfileEvent
    object LoadProfile : FeatureProfileEvent
}
