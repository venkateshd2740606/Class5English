package com.class5english.di

import com.class5english.data.repository.ChallengeRepositoryImpl
import com.class5english.data.repository.GameRepositoryImpl
import com.class5english.data.repository.PreferencesRepositoryImpl
import com.class5english.data.repository.ProgressionRepositoryImpl
import com.class5english.domain.repository.ChallengeRepository
import com.class5english.domain.repository.GameRepository
import com.class5english.domain.repository.PreferencesRepository
import com.class5english.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
