package com.example.commentarybox.data.remote

import com.example.commentarybox.data.remote.dto.SportsMonksSingleResponse
import com.example.commentarybox.data.remote.dto.TeamDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TeamApi {
    @GET("teams/{id}")
    suspend fun getTeam(
        @Path("id") teamId: Int,
        @Query("api_token") apiToken: String
    ): SportsMonksSingleResponse<TeamDto>
}