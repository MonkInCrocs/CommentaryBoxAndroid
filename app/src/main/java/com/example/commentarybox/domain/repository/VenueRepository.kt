package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Venue

interface VenueRepository {
    suspend fun getVenueById(id: Int): Venue?
    suspend fun getVenuesByIds(ids: List<Int>): List<Venue>
    suspend fun getAllVenues(): List<Venue>
}
