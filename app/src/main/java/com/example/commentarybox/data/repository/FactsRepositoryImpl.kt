package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.domain.models.Fact
import com.example.commentarybox.domain.repository.FactsRepository
import javax.inject.Inject

class FactsRepositoryImpl @Inject constructor() : FactsRepository {
    override suspend fun getAllFacts(): List<Fact> {
        return SupabaseClient
            .getAllFacts()
            .map { it.toDomain() }
    }
}
