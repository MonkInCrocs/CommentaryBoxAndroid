package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.SupabaseRule
import com.commentarybox.official.domain.models.Rule

fun SupabaseRule.toDomain(): Rule {
    return Rule(
        id = id,
        title = title.orEmpty(),
        description = description.orEmpty()
    )
}
