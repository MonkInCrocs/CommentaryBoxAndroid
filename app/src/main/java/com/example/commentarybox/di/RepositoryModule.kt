package com.example.commentarybox.di

import com.example.commentarybox.data.repository.MatchRepositoryImpl
import com.example.commentarybox.domain.repository.TeamRepository
import com.example.commentarybox.data.repository.TeamRepositoryImpl
import com.example.commentarybox.domain.repository.MatchRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindTeamRepository(
        impl: TeamRepositoryImpl
    ): TeamRepository
    @Binds
    @Singleton
    abstract fun bindMatchRepository(
        impl: MatchRepositoryImpl
    ): MatchRepository
}