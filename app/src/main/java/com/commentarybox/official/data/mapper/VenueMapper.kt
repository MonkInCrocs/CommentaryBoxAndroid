package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.SupabaseVenue
import com.commentarybox.official.domain.models.Venue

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
