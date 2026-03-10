package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseRule
import com.example.commentarybox.domain.models.Rule

fun SupabaseRule.toDomain(): Rule {
    return Rule(
        id = id,
        title = title.orEmpty(),
        description = description.orEmpty()
    )
}
