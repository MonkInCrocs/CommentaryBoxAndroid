package com.example.commentarybox.data.remote

import com.example.commentarybox.data.remote.dto.MatchDetailsResponse
import com.example.commentarybox.data.remote.dto.MatchDto
import com.example.commentarybox.data.remote.dto.SportsMonksResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MatchApi {
    @GET("livescores")
    suspend fun getLiveMatches(
        @Query("api_token") apiToken: String,
//        @Query("filter[status]") status: String = "LIVE",
        @Query("include") include: String = "localteam,visitorteam,runs,venue",
        @Query("per_page") limit: Int = 10
    ): SportsMonksResponse<MatchDto>

    @GET("fixtures")
    suspend fun getUpcomingMatches(
        @Query("api_token") apiToken: String,
        @Query("filter[status]") status: String = "NS",
        @Query("include") include: String = "localteam,visitorteam,venue",
        @Query("per_page") limit: Int = 10
    ): SportsMonksResponse<MatchDto>

    @GET("fixtures")
    suspend fun getPreviousMatches(
        @Query("api_token") apiToken: String,
        @Query("filter[status]") status: String = "Finished",
        @Query("include") include: String = "localteam,visitorteam,runs,venue",
        @Query("per_page") limit: Int = 10
    ): SportsMonksResponse<MatchDto>

    @GET("fixtures/{id}")
    suspend fun getMatchDetails(
        @Path("id") matchId: Int,
        @Query("api_token") apiToken: String,
        @Query("include") include: String = "localteam,visitorteam,venue,bowling,batting,runs,lineup,balls"
    ): MatchDetailsResponse<MatchDto>
}
