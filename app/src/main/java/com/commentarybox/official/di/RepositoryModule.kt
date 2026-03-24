package com.commentarybox.official.di

import com.commentarybox.official.data.repository.FixturesRepositoryImpl
import com.commentarybox.official.data.repository.MatchRepositoryImpl
import com.commentarybox.official.data.repository.PlayerRepositoryImpl
import com.commentarybox.official.data.repository.MatchDetailsRepositoryImpl
import com.commentarybox.official.data.repository.RankingsRepositoryImpl
import com.commentarybox.official.domain.repository.TeamRepository
import com.commentarybox.official.data.repository.TeamRepositoryImpl
import com.commentarybox.official.data.repository.VenueRepositoryImpl
import com.commentarybox.official.domain.repository.FixturesRepository
import com.commentarybox.official.domain.repository.MatchDetailsRepository
import com.commentarybox.official.domain.repository.MatchRepository
import com.commentarybox.official.domain.repository.PlayerRepository
import com.commentarybox.official.domain.repository.RankingsRepository
import com.commentarybox.official.domain.repository.VenueRepository
import com.commentarybox.official.data.repository.RulesRepositoryImpl
import com.commentarybox.official.domain.repository.RulesRepository
import com.commentarybox.official.domain.repository.FactsRepository
import com.commentarybox.official.data.repository.ChallengesRepositoryImpl
import com.commentarybox.official.data.repository.FactsRepositoryImpl
import com.commentarybox.official.domain.repository.ChallengesRepository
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
