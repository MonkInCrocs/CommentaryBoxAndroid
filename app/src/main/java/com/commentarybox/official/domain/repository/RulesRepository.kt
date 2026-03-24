package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.Rule

interface RulesRepository {
    suspend fun getAllRules(): List<Rule>
}
