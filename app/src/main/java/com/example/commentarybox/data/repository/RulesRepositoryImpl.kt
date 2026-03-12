package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.domain.models.Rule
import com.example.commentarybox.domain.repository.RulesRepository
import javax.inject.Inject

class RulesRepositoryImpl @Inject constructor() : RulesRepository {
    override suspend fun getAllRules(): List<Rule> {
        return SupabaseClient
            .getAllRules()
            .map { it.toDomain() }
    }
}
