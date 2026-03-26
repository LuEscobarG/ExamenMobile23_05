package com.ucb.app.FeatureProfile.domain.usecase

import com.ucb.app.FeatureProfile.domain.model.FeatureProfileModel
import com.ucb.app.FeatureProfile.domain.repository.FeatureProfileRepository

class UpdateFeatureProfileUseCase(private val repository: FeatureProfileRepository) {
    suspend operator fun invoke(profile: FeatureProfileModel) {
        repository.update(profile)
    }
}
