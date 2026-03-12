package com.example.commentarybox.di

import com.example.commentarybox.data.repository.FixturesRepositoryImpl
import com.example.commentarybox.data.repository.MatchRepositoryImpl
import com.example.commentarybox.data.repository.PlayerRepositoryImpl
import com.example.commentarybox.data.repository.MatchDetailsRepositoryImpl
import com.example.commentarybox.data.repository.RankingsRepositoryImpl
import com.example.commentarybox.domain.repository.TeamRepository
import com.example.commentarybox.data.repository.TeamRepositoryImpl
import com.example.commentarybox.data.repository.VenueRepositoryImpl
import com.example.commentarybox.domain.repository.FixturesRepository
import com.example.commentarybox.domain.repository.MatchDetailsRepository
import com.example.commentarybox.domain.repository.MatchRepository
import com.example.commentarybox.domain.repository.PlayerRepository
import com.example.commentarybox.domain.repository.RankingsRepository
import com.example.commentarybox.domain.repository.VenueRepository
import com.example.commentarybox.data.repository.RulesRepositoryImpl
import com.example.commentarybox.domain.repository.RulesRepository
import com.example.commentarybox.domain.repository.FactsRepository
import com.example.commentarybox.data.repository.ChallengesRepositoryImpl
import com.example.commentarybox.data.repository.FactsRepositoryImpl
import com.example.commentarybox.domain.repository.ChallengesRepository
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

    @Binds
    @Singleton
    abstract fun bindRankingsRepository(
        impl: RankingsRepositoryImpl
    ): RankingsRepository

    @Binds
    @Singleton
    abstract fun bindFixturesRepository(
        impl: FixturesRepositoryImpl
    ): FixturesRepository

    @Binds
    @Singleton
    abstract fun bindPlayersRepository(
        impl: PlayerRepositoryImpl
    ): PlayerRepository

    @Binds
    @Singleton
    abstract fun bindVenueRepository(
        impl: VenueRepositoryImpl
    ): VenueRepository

    @Binds
    @Singleton
    abstract fun bindMatchDetailsRepository(
        impl: MatchDetailsRepositoryImpl
    ): MatchDetailsRepository

    @Binds
    @Singleton
    abstract fun bindRulesRepository(
        impl: RulesRepositoryImpl
    ): RulesRepository

    @Binds
    @Singleton
    abstract fun bindFactsRepository(
        impl: FactsRepositoryImpl
    ): FactsRepository

    @Binds
    @Singleton
    abstract fun bindChallengesRepository(
        impl: ChallengesRepositoryImpl
    ): ChallengesRepository
}
