package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.domain.models.Venue
import com.example.commentarybox.domain.repository.VenueRepository
import javax.inject.Inject

class VenueRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient
) : VenueRepository {

    override suspend fun getVenueById(id: Int): Venue? {
        return supabaseClient
            .getVenueById(id)
            ?.toDomain()
    }

    override suspend fun getVenuesByIds(ids: List<Int>): List<Venue> {
        if (ids.isEmpty()) return emptyList()

        val venues = supabaseClient.getVenuesByIds(ids)
        return venues.map { it.toDomain() }
    }

    override suspend fun getAllVenues(): List<Venue> {
        return supabaseClient
            .getAllVenues()
            .map { it.toDomain() }
    }
}
