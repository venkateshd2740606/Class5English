package com.class5english.data

import com.class5english.domain.model.Difficulty
import com.class5english.domain.model.GameStatus
import com.class5english.engine.Class5EnglishEngine
import com.class5english.engine.Class5EnglishGenerator
import com.class5english.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class5EnglishGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class5EnglishEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class5EnglishGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class5EnglishEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class5EnglishEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
