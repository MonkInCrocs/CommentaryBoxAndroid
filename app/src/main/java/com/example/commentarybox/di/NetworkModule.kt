package com.example.commentarybox.di

import com.example.commentarybox.data.remote.MatchApi
import com.example.commentarybox.data.remote.RankingsApi
import com.example.commentarybox.data.remote.TeamApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://cricket.sportmonks.com/api/v2.0/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    @Provides
    @Singleton
    fun provideTeamApi(retrofit: Retrofit): TeamApi =
        retrofit.create(TeamApi::class.java)
    @Provides
    @Singleton
    fun provideMatchApi(retrofit: Retrofit): MatchApi =
        retrofit.create(MatchApi::class.java)
    @Provides
    @Singleton
    fun provideRankingsApi(retrofit: Retrofit): RankingsApi
    { return retrofit.create(RankingsApi::class.java) }
}