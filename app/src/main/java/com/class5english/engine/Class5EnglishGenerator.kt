package com.class5english.engine

import com.class5english.domain.model.Class5EnglishLevel
import com.class5english.domain.model.Difficulty
import com.class5english.domain.model.EngineMode
import com.class5english.domain.model.EnglishLessonItem
import com.class5english.domain.model.EnglishLessonType
import com.class5english.domain.model.GenerationProfile
import kotlin.random.Random

object Class5EnglishGenerator {

    private data class LevelSpec(
        val lessonType: EnglishLessonType,
        val mode: EngineMode
    )

    private val campaignSchedule: List<LevelSpec> = listOf(
        LevelSpec(EnglishLessonType.ESSAYS, EngineMode.READ),
        LevelSpec(EnglishLessonType.ADVANCED_TENSES, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.HOMOPHONES, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.IDIOMS, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.READING, EngineMode.READ),
        LevelSpec(EnglishLessonType.LETTER_WRITING, EngineMode.READ),
        LevelSpec(EnglishLessonType.DIRECT_INDIRECT, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.ESSAYS, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.ADVANCED_TENSES, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.HOMOPHONES, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.IDIOMS, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.READING, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.LETTER_WRITING, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.DIRECT_INDIRECT, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.ESSAYS, EngineMode.READ),
        LevelSpec(EnglishLessonType.ADVANCED_TENSES, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.HOMOPHONES, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.IDIOMS, EngineMode.FLASHCARD),
        LevelSpec(EnglishLessonType.READING, EngineMode.READ),
        LevelSpec(EnglishLessonType.LETTER_WRITING, EngineMode.READ),
        LevelSpec(EnglishLessonType.DIRECT_INDIRECT, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.ADVANCED_TENSES, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.READING, EngineMode.QUIZ),
        LevelSpec(EnglishLessonType.ESSAYS, EngineMode.QUIZ)
    )

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): Class5EnglishLevel {
        val random = Random(seed)
        val specIndex = (levelNumber - 1 + generationProfile.lessonSpreadModifier)
            .mod(campaignSchedule.size)
            .let { if (it < 0) it + campaignSchedule.size else it }
        val spec = campaignSchedule[specIndex]
        val itemCount = itemCountFor(difficulty, spec.mode)
        val items = selectItems(seed, spec.lessonType, spec.mode, itemCount, random)
        return Class5EnglishLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            lessonType = spec.lessonType,
            mode = spec.mode,
            items = items,
            isEndless = difficulty == Difficulty.ENDLESS
        )
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): Class5EnglishLevel = generate(seed, levelNumber, difficulty)

    fun generateMultiplayer(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): Class5EnglishLevel {
        val quizSpecs = campaignSchedule.filter { it.mode == EngineMode.QUIZ }
        val random = Random(seed)
        val spec = quizSpecs[random.nextInt(quizSpecs.size)]
        val items = selectItems(seed, spec.lessonType, spec.mode, Class5EnglishLevel.CAMPAIGN_ITEMS, random)
        return Class5EnglishLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            lessonType = spec.lessonType,
            mode = spec.mode,
            items = items
        )
    }

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Class 5 English\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun selectItems(
        seed: Long,
        lessonType: EnglishLessonType,
        mode: EngineMode,
        count: Int,
        random: Random = Random(seed)
    ): List<EnglishLessonItem> {
        val pool = EnglishLessonBank.itemsFor(lessonType, mode)
        if (pool.isEmpty()) return emptyList()
        val shuffled = pool.shuffled(random)
        val selected = shuffled.take(count.coerceAtMost(shuffled.size))
        return selected.map { shuffleOptions(it, random.nextLong()) }
    }

    fun shuffleOptions(item: EnglishLessonItem, shuffleSeed: Long): EnglishLessonItem {
        if (item.options.size != Class5EnglishLevel.OPTIONS_PER_QUESTION) return item
        val random = Random(shuffleSeed)
        val indices = item.options.indices.shuffled(random)
        val shuffledOptions = indices.map { item.options[it] }
        val newCorrectIndex = indices.indexOf(item.correctIndex)
        return item.copy(options = shuffledOptions, correctIndex = newCorrectIndex)
    }

    private fun itemCountFor(difficulty: Difficulty, mode: EngineMode): Int = when (mode) {
        EngineMode.FLASHCARD, EngineMode.READ -> when (difficulty) {
            Difficulty.BEGINNER -> 4
            Difficulty.EASY -> 5
            Difficulty.MEDIUM, Difficulty.HARD -> 6
            else -> 5
        }
        EngineMode.SPELL, EngineMode.QUIZ -> Class5EnglishLevel.CAMPAIGN_ITEMS
    }
}
