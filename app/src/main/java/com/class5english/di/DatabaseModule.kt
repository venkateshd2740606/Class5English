package com.class5english.di

import android.content.Context
import androidx.room.Room
import com.class5english.data.local.database.Class5EnglishDatabase
import com.class5english.data.local.database.dao.AchievementDao
import com.class5english.data.local.database.dao.ChallengeDao
import com.class5english.data.local.database.dao.EconomyDao
import com.class5english.data.local.database.dao.GameDao
import com.class5english.data.local.database.dao.ProfileDao
import com.class5english.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class5EnglishDatabase =
        Room.databaseBuilder(context, Class5EnglishDatabase::class.java, "class5english.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class5EnglishDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class5EnglishDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class5EnglishDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class5EnglishDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class5EnglishDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class5EnglishDatabase): ProfileDao = db.profileDao()
}
