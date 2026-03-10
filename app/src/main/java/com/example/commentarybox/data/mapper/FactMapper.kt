package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseFact
import com.example.commentarybox.domain.models.Fact

fun SupabaseFact.toDomain(): Fact {
    return Fact(
        id = id,
        fact = fact.orEmpty(),
        type = type.orEmpty()
    )
}
