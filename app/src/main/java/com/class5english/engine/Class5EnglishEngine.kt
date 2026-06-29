package com.class5english.engine

import com.class5english.domain.model.Class5EnglishGame
import com.class5english.domain.model.Class5EnglishLevel
import com.class5english.domain.model.EngineMode
import com.class5english.domain.model.EnglishLessonItem
import com.class5english.domain.model.GameStatus

object Class5EnglishEngine {

    fun createInitialGame(level: Class5EnglishLevel): Class5EnglishGame {
        val quizSize = if (level.mode.isAnswerMode()) level.items.size else 0
        return Class5EnglishGame(
            level = level,
            quizAnswers = List(quizSize) { null },
            eliminatedOptions = List(quizSize) { emptySet() }
        )
    }

    fun validateLevel(level: Class5EnglishLevel): Boolean {
        if (level.items.isEmpty()) return false
        return when (level.mode) {
            EngineMode.SPELL, EngineMode.QUIZ -> level.items.all { item ->
                item.options.size == Class5EnglishLevel.OPTIONS_PER_QUESTION &&
                    item.correctIndex in 0 until Class5EnglishLevel.OPTIONS_PER_QUESTION
            }
            EngineMode.FLASHCARD, EngineMode.READ -> true
        }
    }

    fun currentItem(game: Class5EnglishGame): EnglishLessonItem? = game.currentItem

    fun canNextItem(game: Class5EnglishGame): Boolean =
        !game.isCompleted && game.level.mode.isBrowseMode() &&
            game.flashcardIndex < game.level.items.size - 1

    fun canPrevItem(game: Class5EnglishGame): Boolean =
        !game.isCompleted && game.level.mode.isBrowseMode() && game.flashcardIndex > 0

    fun nextItem(game: Class5EnglishGame): Class5EnglishGame {
        if (game.isCompleted) return game
        return when (game.level.mode) {
            EngineMode.FLASHCARD, EngineMode.READ -> advanceBrowse(game, forward = true)
            EngineMode.SPELL, EngineMode.QUIZ -> advanceQuiz(game)
        }
    }

    fun prevItem(game: Class5EnglishGame): Class5EnglishGame {
        if (game.isCompleted || !game.level.mode.isBrowseMode()) return game
        return advanceBrowse(game, forward = false)
    }

    private fun advanceBrowse(game: Class5EnglishGame, forward: Boolean): Class5EnglishGame {
        val index = game.flashcardIndex
        val newViewed = game.viewedFlashcards + index
        val newIndex = if (forward) index + 1 else index - 1
        val atEnd = forward && index >= game.level.items.size - 1
        val allViewed = newViewed.size >= game.level.items.size
        val now = System.currentTimeMillis()
        return game.copy(
            flashcardIndex = newIndex.coerceIn(0, game.level.items.size - 1),
            viewedFlashcards = newViewed,
            moves = game.moves + 1,
            status = if (atEnd && allViewed) GameStatus.COMPLETED else game.status,
            completedAt = if (atEnd && allViewed) now else game.completedAt,
            lastPlayedAt = now
        )
    }

    fun canAnswer(game: Class5EnglishGame): Boolean =
        !game.isCompleted && game.level.mode.isAnswerMode() &&
            !game.awaitingAdvance && game.currentItemIndex < game.level.items.size &&
            game.quizAnswers.getOrNull(game.currentItemIndex) == null

    fun advanceQuiz(game: Class5EnglishGame): Class5EnglishGame {
        if (!game.awaitingAdvance || !game.level.mode.isAnswerMode()) return game
        val nextIndex = game.currentItemIndex + 1
        val allAnswered = nextIndex >= game.level.items.size
        val now = System.currentTimeMillis()
        return game.copy(
            currentItemIndex = if (allAnswered) game.currentItemIndex else nextIndex,
            awaitingAdvance = false,
            lastAnswerCorrect = null,
            status = if (allAnswered) GameStatus.COMPLETED else game.status,
            completedAt = if (allAnswered) now else game.completedAt,
            lastPlayedAt = now
        )
    }

    fun isCorrect(game: Class5EnglishGame, itemIndex: Int, optionIndex: Int): Boolean {
        val item = game.level.items.getOrNull(itemIndex) ?: return false
        return optionIndex == item.correctIndex
    }

    fun submitAnswer(game: Class5EnglishGame, optionIndex: Int): Class5EnglishGame {
        if (!canAnswer(game)) return game
        val itemIndex = game.currentItemIndex
        if (optionIndex !in 0 until Class5EnglishLevel.OPTIONS_PER_QUESTION) return game
        if (optionIndex in game.eliminatedOptions[itemIndex]) return game

        val correct = isCorrect(game, itemIndex, optionIndex)
        val newScore = game.score + if (correct) 1 else 0
        val newStreak = if (correct) game.streak + 1 else 0
        val newBestStreak = maxOf(game.bestStreak, newStreak)

        val newAnswers = game.quizAnswers.toMutableList()
        newAnswers[itemIndex] = optionIndex
        val now = System.currentTimeMillis()

        return game.copy(
            quizAnswers = newAnswers,
            score = newScore,
            streak = newStreak,
            bestStreak = newBestStreak,
            moves = game.moves + 1,
            awaitingAdvance = true,
            lastAnswerCorrect = correct,
            lastPlayedAt = now
        )
    }

    fun isWon(game: Class5EnglishGame): Boolean = game.isCompleted

    fun isQuizFinished(game: Class5EnglishGame): Boolean =
        game.isCompleted ||
            (game.awaitingAdvance && game.currentItemIndex >= game.level.items.size - 1)

    fun canApplyHint(game: Class5EnglishGame): Boolean {
        if (!game.level.mode.isAnswerMode()) return false
        if (!canAnswer(game)) return false
        val item = currentItem(game) ?: return false
        val eliminated = game.eliminatedOptions[game.currentItemIndex]
        val wrongOptions = (0 until Class5EnglishLevel.OPTIONS_PER_QUESTION)
            .filter { it != item.correctIndex && it !in eliminated }
        return wrongOptions.isNotEmpty()
    }

    fun applyHint(game: Class5EnglishGame): Class5EnglishGame {
        if (!canApplyHint(game)) return game
        val item = currentItem(game) ?: return game
        val itemIndex = game.currentItemIndex
        val eliminated = game.eliminatedOptions[itemIndex]
        val wrongToEliminate = (0 until Class5EnglishLevel.OPTIONS_PER_QUESTION)
            .first { it != item.correctIndex && it !in eliminated }

        val newEliminated = game.eliminatedOptions.toMutableList()
        newEliminated[itemIndex] = eliminated + wrongToEliminate

        return game.copy(
            eliminatedOptions = newEliminated,
            hintsUsed = game.hintsUsed + 1,
            lastPlayedAt = System.currentTimeMillis()
        )
    }

    fun optimalScore(game: Class5EnglishGame): Int = when (game.level.mode) {
        EngineMode.SPELL, EngineMode.QUIZ -> game.level.items.size
        EngineMode.FLASHCARD, EngineMode.READ -> game.level.items.size
    }

    fun formatP2PMove(itemIndex: Int, optionIndex: Int): String =
        "answer:$itemIndex:$optionIndex"

    fun parseP2PMove(payload: String): Pair<Int, Int>? {
        if (!payload.startsWith("answer:")) return null
        val parts = payload.removePrefix("answer:").split(":")
        if (parts.size != 2) return null
        val itemIndex = parts[0].toIntOrNull() ?: return null
        val optionIndex = parts[1].toIntOrNull() ?: return null
        return itemIndex to optionIndex
    }

    fun applyRemoteAnswer(game: Class5EnglishGame, itemIndex: Int, optionIndex: Int): Class5EnglishGame {
        if (itemIndex != game.currentItemIndex) return game
        return submitAnswer(game, optionIndex)
    }

    fun botAnswer(game: Class5EnglishGame, accuracy: Float = 0.75f): Int? {
        val item = currentItem(game) ?: return null
        if (!game.level.mode.isAnswerMode()) return null
        val eliminated = game.eliminatedOptions[game.currentItemIndex]
        val available = (0 until Class5EnglishLevel.OPTIONS_PER_QUESTION).filter { it !in eliminated }
        if (available.isEmpty()) return null
        return if (kotlin.random.Random.nextFloat() < accuracy) {
            item.correctIndex
        } else {
            available.filter { it != item.correctIndex }.randomOrNull() ?: item.correctIndex
        }
    }

    private fun EngineMode.isAnswerMode(): Boolean = this == EngineMode.SPELL || this == EngineMode.QUIZ

    private fun EngineMode.isBrowseMode(): Boolean = this == EngineMode.FLASHCARD || this == EngineMode.READ
}
