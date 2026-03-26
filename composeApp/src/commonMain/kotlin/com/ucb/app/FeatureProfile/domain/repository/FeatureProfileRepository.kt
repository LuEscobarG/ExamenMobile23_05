package com.ucb.app.FeatureProfile.domain.repository

import com.ucb.app.FeatureProfile.domain.model.FeatureProfileModel

interface FeatureProfileRepository {
    suspend fun findById(id: String): FeatureProfileModel?
    suspend fun update(profile: FeatureProfileModel)
}
