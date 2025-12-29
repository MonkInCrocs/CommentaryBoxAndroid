package com.example.commentarybox.data.remote

import com.example.commentarybox.domain.models.Match
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MatchApi {
    @GET("matches/live")
    suspend fun getLiveMatches(@Query("limit") limit: Int): List<Match>
    @GET("matches/upcoming")
    suspend fun getUpcomingMatches(@Query("limit") limit: Int): List<Match>
    @GET("matches/completed")
    suspend fun getPreviousMatches(@Query("limit") limit: Int): List<Match>
    @GET("matches/{matchId}")
    suspend fun getMatchDetails(@Path("matchId") matchId: Int): Match
}
