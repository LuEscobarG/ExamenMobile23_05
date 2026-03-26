package com.ucb.app.FeatureProfile.domain.usecase

import com.ucb.app.FeatureProfile.domain.model.FeatureProfileModel
import com.ucb.app.FeatureProfile.domain.repository.FeatureProfileRepository

class GetFeatureProfileUseCase(private val repository: FeatureProfileRepository) {
    suspend operator fun invoke(id: String): FeatureProfileModel? {
        return repository.findById(id)
    }
}
