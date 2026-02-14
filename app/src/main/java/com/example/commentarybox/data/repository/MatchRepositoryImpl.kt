package com.example.commentarybox.data.repository

import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.data.supabase.SupabaseMatch
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject
import android.util.Log
import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.domain.repository.VenueRepository

class MatchRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient,
    private val venueRepository: VenueRepository
) : MatchRepository {

    override suspend fun getLiveMatches(): List<Match> {
        val matches: List<SupabaseMatch> = supabaseClient.getMatches() // Add filters if needed
        Log.d("DB_REPO", "Live matches fetched: ${matches.size}")
        val venueIds = matches.mapNotNull { it.venue }.distinct()
        val venues = venueRepository.getVenuesByIds(venueIds)
        val venueMap = venues.associateBy { it.id }
        return matches.map { it.toDomain(venue = venueMap[it.venue], isLive = true) }
    }

    override suspend fun getUpcomingMatches(): List<Match> {
        val matches: List<SupabaseMatch> = supabaseClient.getMatches() // Filter by future startTime if needed

        val venueIds = matches.mapNotNull { it.venue }.distinct()
        val venues = venueRepository.getVenuesByIds(venueIds)
        val venueMap = venues.associateBy { it.id }

        return matches.map { it.toDomain(venue = venueMap[it.venue], isUpcoming = true) }
    }

    override suspend fun getPreviousMatches(): List<Match> {
        val matches: List<SupabaseMatch> = supabaseClient.getMatches() // Filter by past startTime if needed

        val venueIds = matches.mapNotNull { it.venue }.distinct()
        val venues = venueRepository.getVenuesByIds(venueIds)
        val venueMap = venues.associateBy { it.id }

        return matches.map { it.toDomain(venue = venueMap[it.venue]) }
    }

    override suspend fun getMatchDetails(matchId: Int): Match? {
        val match: SupabaseMatch? = supabaseClient.getMatchById(matchId)
        val venue = match?.venue?.let { venueRepository.getVenueById(it) }
        return match?.toDomain(venue = venue)
    }
}