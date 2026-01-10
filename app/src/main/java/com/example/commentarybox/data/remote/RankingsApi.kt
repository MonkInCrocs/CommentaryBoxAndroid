package com.example.commentarybox.data.remote

import com.example.commentarybox.data.remote.dto.RankingResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RankingsApi {
    @GET("team-rankings")
    suspend fun getTeamRankings(
        @Query("api_token") apiToken: String
    ): RankingResponse
}