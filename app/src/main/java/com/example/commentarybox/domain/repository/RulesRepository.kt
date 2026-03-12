package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Rule

interface RulesRepository {
    suspend fun getAllRules(): List<Rule>
}
