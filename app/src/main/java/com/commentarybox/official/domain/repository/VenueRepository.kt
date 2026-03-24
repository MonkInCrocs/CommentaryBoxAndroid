package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.Venue

interface VenueRepository {
    suspend fun getVenueById(id: Int): Venue?
    suspend fun getVenuesByIds(ids: List<Int>): List<Venue>
    suspend fun getAllVenues(): List<Venue>
}
