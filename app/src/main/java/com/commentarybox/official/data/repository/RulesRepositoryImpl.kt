package com.commentarybox.official.data.repository

import com.commentarybox.official.data.mapper.toDomain
import com.commentarybox.official.data.supabase.SupabaseClient
import com.commentarybox.official.domain.models.Rule
import com.commentarybox.official.domain.repository.RulesRepository
import javax.inject.Inject

class RulesRepositoryImpl @Inject constructor() : RulesRepository {
    override suspend fun getAllRules(): List<Rule> {
        return SupabaseClient
            .getAllRules()
            .map { it.toDomain() }
    }
}
