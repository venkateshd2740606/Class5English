package com.class5english.domain.repository

import com.class5english.domain.model.Achievement
import com.class5english.domain.model.ChallengeRecord
import com.class5english.domain.model.ChallengeType
import com.class5english.domain.model.Class5EnglishGame
import com.class5english.domain.model.Class5EnglishLevel
import com.class5english.domain.model.Difficulty
import com.class5english.domain.model.EconomyState
import com.class5english.domain.model.PuzzleProfile
import com.class5english.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class5EnglishGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class5EnglishGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class5EnglishGame?
    suspend fun createEndlessGame(wave: Int): Class5EnglishGame
    suspend fun saveGame(game: Class5EnglishGame): Long
    suspend fun getGame(gameId: Long): Class5EnglishGame?
    suspend fun getInProgressGame(): Class5EnglishGame?
    fun observeInProgressGame(): Flow<Class5EnglishGame?>
    suspend fun completeGame(game: Class5EnglishGame): Class5EnglishGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class5EnglishLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class5EnglishGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class5EnglishGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class5EnglishGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class5english.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class5english.domain.model.UserPreferences) -> com.class5english.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
