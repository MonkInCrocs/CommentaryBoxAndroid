package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Fact

interface FactsRepository {
    suspend fun getAllFacts(): List<Fact>
}
