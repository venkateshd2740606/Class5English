package com.class5english.engine

import com.class5english.domain.model.Class5EnglishLevel
import com.class5english.domain.model.Difficulty
import com.class5english.domain.model.EngineMode
import com.class5english.domain.model.EnglishLessonType

object TutorialLevels {

    val all: List<Class5EnglishLevel> = listOf(
        level1Essays(),
        level2Homophones(),
        level3Idioms(),
        level4AdvancedTenses(),
        level5ReadingQuiz()
    )

    fun getTutorialLevel(index: Int): Class5EnglishLevel? = all.getOrNull(index)

    private fun level1Essays(): Class5EnglishLevel = Class5EnglishLevel(
        seed = 1,
        levelNumber = 1,
        difficulty = Difficulty.BEGINNER,
        lessonType = EnglishLessonType.ESSAYS,
        mode = EngineMode.READ,
        isTutorial = true,
        items = EnglishLessonBank.essayReads.take(4)
    )

    private fun level2Homophones(): Class5EnglishLevel = Class5EnglishLevel(
        seed = 2,
        levelNumber = 2,
        difficulty = Difficulty.BEGINNER,
        lessonType = EnglishLessonType.HOMOPHONES,
        mode = EngineMode.FLASHCARD,
        isTutorial = true,
        items = EnglishLessonBank.homophoneFlashcards.take(4)
    )

    private fun level3Idioms(): Class5EnglishLevel = Class5EnglishLevel(
        seed = 3,
        levelNumber = 3,
        difficulty = Difficulty.EASY,
        lessonType = EnglishLessonType.IDIOMS,
        mode = EngineMode.FLASHCARD,
        isTutorial = true,
        items = EnglishLessonBank.idiomFlashcards.take(4)
    )

    private fun level4AdvancedTenses(): Class5EnglishLevel = Class5EnglishLevel(
        seed = 4,
        levelNumber = 4,
        difficulty = Difficulty.EASY,
        lessonType = EnglishLessonType.ADVANCED_TENSES,
        mode = EngineMode.QUIZ,
        isTutorial = true,
        items = EnglishLessonBank.advancedTenseQuiz.take(4)
    )

    private fun level5ReadingQuiz(): Class5EnglishLevel = Class5EnglishLevel(
        seed = 5,
        levelNumber = 5,
        difficulty = Difficulty.MEDIUM,
        lessonType = EnglishLessonType.READING,
        mode = EngineMode.QUIZ,
        isTutorial = true,
        items = EnglishLessonBank.readingQuiz.take(5)
    )
}
