package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.SupabaseFact
import com.commentarybox.official.domain.models.Fact

fun SupabaseFact.toDomain(): Fact {
    return Fact(
        id = id,
        fact = fact.orEmpty(),
        type = type.orEmpty()
    )
}
