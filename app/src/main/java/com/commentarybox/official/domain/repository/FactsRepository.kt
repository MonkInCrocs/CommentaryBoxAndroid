package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.Fact

interface FactsRepository {
    suspend fun getAllFacts(): List<Fact>
}
