package com.class5english.multiplayer

import com.class5english.domain.model.Class5EnglishGame
import com.class5english.domain.model.Difficulty
import com.class5english.domain.model.MultiplayerMode
import com.class5english.domain.model.MultiplayerSession
import com.class5english.engine.Class5EnglishEngine
import com.class5english.engine.Class5EnglishGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class5EnglishGame? = null
    private var botGame: Class5EnglishGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class5EnglishGenerator.generateMultiplayer(seed, 1, difficulty)
        val game = Class5EnglishEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class5EnglishGame? = playerGame

    fun applyPlayerAnswer(optionIndex: Int): Class5EnglishGame? {
        val game = playerGame ?: return null
        var updated = Class5EnglishEngine.submitAnswer(game, optionIndex)
        updated = Class5EnglishEngine.advanceQuiz(updated)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class5EnglishGame? {
        val game = botGame ?: return null
        val answer = Class5EnglishEngine.botAnswer(game) ?: return game
        var updated = Class5EnglishEngine.submitAnswer(game, answer)
        updated = Class5EnglishEngine.advanceQuiz(updated)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class5EnglishGenerator.generateMultiplayer(
            newSeed,
            session.localScore + session.remoteScore + 1,
            session.difficulty
        )
        val game = Class5EnglishEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun isBotThinking(): Boolean = false

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
