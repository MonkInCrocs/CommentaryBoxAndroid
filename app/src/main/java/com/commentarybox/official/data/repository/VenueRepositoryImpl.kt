package com.commentarybox.official.data.repository

import com.commentarybox.official.data.mapper.toDomain
import com.commentarybox.official.data.supabase.SupabaseClient
import com.commentarybox.official.domain.models.Venue
import com.commentarybox.official.domain.repository.VenueRepository
import javax.inject.Inject

class VenueRepositoryImpl @Inject constructor() : VenueRepository {

    override suspend fun getVenueById(id: Int): Venue? {
        return SupabaseClient
            .getVenueById(id)
            ?.toDomain()
    }

    override suspend fun getVenuesByIds(ids: List<Int>): List<Venue> {
        if (ids.isEmpty()) return emptyList()

        val venues = SupabaseClient.getVenuesByIds(ids)
        return venues.map { it.toDomain() }
    }

    override suspend fun getAllVenues(): List<Venue> {
        return SupabaseClient
            .getAllVenues()
            .map { it.toDomain() }
    }
}
