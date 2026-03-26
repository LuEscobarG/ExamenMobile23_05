package com.ucb.app.FeatureProfile.data.repository

import com.ucb.app.FeatureProfile.domain.model.FeatureProfileModel
import com.ucb.app.FeatureProfile.domain.repository.FeatureProfileRepository

class FeatureProfileRepositoryImpl : FeatureProfileRepository {
    private var mockProfile = FeatureProfileModel(
        id = "1",
        name = "John",
        lastname = "Doe",
        picture = "https://example.com/photo.jpg",
        maritalstatus = "Soltero/a"
    )

    override suspend fun findById(id: String): FeatureProfileModel? {
        return if (id == mockProfile.id) mockProfile else null
    }

    override suspend fun update(profile: FeatureProfileModel) {
        mockProfile = profile
    }
}
