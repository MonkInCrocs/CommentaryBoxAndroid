package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseVenue
import com.example.commentarybox.domain.models.Venue

fun SupabaseVenue.toDomain(): Venue {
    return Venue(
        id = id,
        name = name.orEmpty(),
        city = city.orEmpty(),
        capacity = capacity,
        famousMatches = famous_matches,
        country = country,
        description = description,
        imageUrl = image
    )
}
