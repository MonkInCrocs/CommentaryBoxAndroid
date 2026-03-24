package com.commentarybox.official.data.repository

import com.commentarybox.official.data.mapper.toDomain
import com.commentarybox.official.data.supabase.SupabaseClient
import com.commentarybox.official.domain.models.Fact
import com.commentarybox.official.domain.repository.FactsRepository
import javax.inject.Inject

class FactsRepositoryImpl @Inject constructor() : FactsRepository {
    override suspend fun getAllFacts(): List<Fact> {
        return SupabaseClient
            .getAllFacts()
            .map { it.toDomain() }
    }
}
