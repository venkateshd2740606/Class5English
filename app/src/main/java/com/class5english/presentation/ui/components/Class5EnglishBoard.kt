package com.class5english.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.class5english.R
import com.class5english.domain.model.Class5EnglishGame
import com.class5english.domain.model.LearningLanguage
import com.class5english.domain.model.EngineMode
import com.class5english.engine.Class5EnglishEngine

@Composable
fun Class5EnglishBoard(
    game: Class5EnglishGame,
    learningLanguage: LearningLanguage,
    reducedMotion: Boolean,
    onAnswerClick: (Int) -> Unit = {},
    onBrowseNext: () -> Unit = {},
    onBrowsePrev: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val boardDescription = stringResource(R.string.color_sort)
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
            .semantics { contentDescription = boardDescription },
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            LessonTypeChip(game.level.lessonType.displayName)
            LessonTypeChip(game.level.mode.displayName)
        }

        val progress = when (game.level.mode) {
            EngineMode.FLASHCARD, EngineMode.READ ->
                (game.flashcardIndex + 1).toFloat() / game.level.items.size
            EngineMode.SPELL, EngineMode.QUIZ ->
                (game.currentItemIndex.toFloat() / game.level.items.size).coerceIn(0f, 1f)
        }
        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ScoreBadge(label = stringResource(R.string.score), value = game.score.toString())
            ScoreBadge(
                label = stringResource(R.string.streak),
                value = game.streak.toString(),
                highlight = game.streak > 0
            )
        }

        when (game.level.mode) {
            EngineMode.FLASHCARD -> FlashcardView(game, learningLanguage, onBrowseNext, onBrowsePrev)
            EngineMode.READ -> ReadView(game, learningLanguage, onBrowseNext, onBrowsePrev)
            EngineMode.SPELL -> SpellView(game, learningLanguage, onAnswerClick)
            EngineMode.QUIZ -> QuizView(game, learningLanguage, onAnswerClick)
        }

        if (game.isCompleted) {
            StarRewardBanner()
        }

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun FlashcardView(
    game: Class5EnglishGame,
    learningLanguage: LearningLanguage,
    onNext: () -> Unit,
    onPrev: () -> Unit
) {
    val item = game.level.items.getOrNull(game.flashcardIndex) ?: return
    val primaryWord = item.labelFor(learningLanguage) ?: item.word ?: item.promptEn.lines().first()
    val title = buildString {
        append(item.emoji)
        append("  ")
        append(primaryWord)
        item.sentence?.let { append("\n$it") }
    }
    val subtitle = if (learningLanguage != LearningLanguage.ENGLISH) {
        item.word ?: item.promptEn.lines().first()
    } else null
    LargeCard(emoji = item.emoji, title = title, subtitle = subtitle)

    BrowseControls(game, onNext, onPrev)
}

@Composable
private fun ReadView(
    game: Class5EnglishGame,
    learningLanguage: LearningLanguage,
    onNext: () -> Unit,
    onPrev: () -> Unit
) {
    val item = game.level.items.getOrNull(game.flashcardIndex) ?: return
    val primary = item.localizedSentence(learningLanguage) ?: item.sentence ?: item.promptEn
    LargeCard(
        emoji = item.emoji,
        title = primary,
        subtitle = if (learningLanguage != LearningLanguage.ENGLISH) item.sentence ?: item.promptEn else null
    )
    BrowseControls(game, onNext, onPrev)
}

@Composable
private fun BrowseControls(
    game: Class5EnglishGame,
    onNext: () -> Unit,
    onPrev: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onPrev,
            enabled = Class5EnglishEngine.canPrevItem(game)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
        }
        Text(
            text = stringResource(
                R.string.question_progress,
                game.flashcardIndex + 1,
                game.level.items.size
            ),
            style = MaterialTheme.typography.labelLarge
        )
        IconButton(
            onClick = onNext,
            enabled = Class5EnglishEngine.canNextItem(game) ||
                game.flashcardIndex == game.level.items.size - 1
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = stringResource(R.string.next_level))
        }
    }

    if (game.flashcardIndex == game.level.items.size - 1 && !game.isCompleted) {
        Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.puzzle_solved))
        }
    }
}

@Composable
private fun SpellView(game: Class5EnglishGame, learningLanguage: LearningLanguage, onAnswerClick: (Int) -> Unit) {
    val item = game.currentItem ?: return
    AnswerQuestionLayout(game, item, learningLanguage) {
        Text(
            text = item.spellWord?.uppercase() ?: item.word?.uppercase().orEmpty(),
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            letterSpacing = 8.sp,
            modifier = Modifier.fillMaxWidth()
        )
        item.options.forEachIndexed { index, option ->
            LetterOption(
                letter = option.uppercase(),
                enabled = index !in game.eliminatedOptions[game.currentItemIndex] &&
                    game.quizAnswers[game.currentItemIndex] == null && !game.awaitingAdvance,
                eliminated = index in game.eliminatedOptions[game.currentItemIndex],
                showCorrect = game.awaitingAdvance && index == item.correctIndex,
                showWrong = game.awaitingAdvance &&
                    game.quizAnswers[game.currentItemIndex] == index &&
                    index != item.correctIndex,
                onClick = { onAnswerClick(index) }
            )
        }
    }
}

@Composable
private fun QuizView(game: Class5EnglishGame, learningLanguage: LearningLanguage, onAnswerClick: (Int) -> Unit) {
    val item = game.currentItem ?: return
    val itemIndex = game.currentItemIndex
    val eliminated = game.eliminatedOptions.getOrElse(itemIndex) { emptySet() }
    val wasAnswered = game.quizAnswers.getOrNull(itemIndex) != null || game.awaitingAdvance
    val selectedAnswer = game.quizAnswers.getOrNull(itemIndex)

    AnswerQuestionLayout(game, item, learningLanguage) {
        item.options.forEachIndexed { index, option ->
            AnswerOption(
                label = option,
                enabled = index !in eliminated && !wasAnswered,
                eliminated = index in eliminated,
                showCorrect = wasAnswered && index == item.correctIndex,
                showWrong = wasAnswered && selectedAnswer == index && index != item.correctIndex,
                onClick = { onAnswerClick(index) }
            )
        }
    }
}

@Composable
private fun AnswerQuestionLayout(
    game: Class5EnglishGame,
    item: com.class5english.domain.model.EnglishLessonItem,
    learningLanguage: LearningLanguage,
    optionsContent: @Composable () -> Unit
) {
    Text(
        text = stringResource(R.string.question_progress, game.currentItemIndex + 1, game.level.items.size),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
    LargeCard(
        emoji = item.emoji,
        title = if (learningLanguage == LearningLanguage.ENGLISH) {
            item.promptEn
        } else {
            item.promptFor(learningLanguage, bilingual = false)
        },
        subtitle = if (learningLanguage != LearningLanguage.ENGLISH) item.promptEn else null
    )
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        optionsContent()
    }
}

@Composable
private fun LargeCard(emoji: String, title: String, subtitle: String?) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 4.dp,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = emoji, fontSize = 72.sp)
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                lineHeight = 36.sp
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun StarRewardBanner() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(3) {
                Icon(
                    Icons.Default.Star,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(36.dp).padding(horizontal = 4.dp)
                )
            }
            Text(
                text = stringResource(R.string.lesson_complete),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
private fun LessonTypeChip(label: String) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@Composable
private fun ScoreBadge(label: String, value: String, highlight: Boolean = false) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (highlight) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        }
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall)
            Text(
                value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = if (highlight) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun AnswerOption(
    label: String,
    enabled: Boolean,
    eliminated: Boolean,
    showCorrect: Boolean,
    showWrong: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        showCorrect -> MaterialTheme.colorScheme.primaryContainer
        showWrong -> MaterialTheme.colorScheme.errorContainer
        eliminated -> MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val borderColor = when {
        showCorrect -> MaterialTheme.colorScheme.primary
        showWrong -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(1.5.dp, borderColor, RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable(enabled = enabled) { onClick() }
            .padding(18.dp)
    ) {
        Text(
            text = if (eliminated) "— $label" else label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium,
            color = if (eliminated) {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            } else {
                MaterialTheme.colorScheme.onSurface
            }
        )
    }
}

@Composable
private fun LetterOption(
    letter: String,
    enabled: Boolean,
    eliminated: Boolean,
    showCorrect: Boolean,
    showWrong: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        showCorrect -> MaterialTheme.colorScheme.primaryContainer
        showWrong -> MaterialTheme.colorScheme.errorContainer
        eliminated -> MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val borderColor = when {
        showCorrect -> MaterialTheme.colorScheme.primary
        showWrong -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(2.dp, borderColor, RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable(enabled = enabled) { onClick() }
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (eliminated) "—" else letter,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun GameStatChip(label: String, value: String, modifier: Modifier = Modifier) {
    Text(
        text = "$label: $value",
        style = MaterialTheme.typography.labelLarge,
        modifier = modifier
    )
}
