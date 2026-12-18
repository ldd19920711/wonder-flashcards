package com.animalcards.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animalcards.app.audio.AnimalSoundPlayer
import com.animalcards.app.audio.AnimalSpeaker
import com.animalcards.app.audio.SpeechTag
import com.animalcards.app.data.AnimalRepository
import com.animalcards.app.model.Animal
import com.animalcards.app.model.AnimalCategory
import com.animalcards.app.model.DisplayMode
import kotlinx.coroutines.delay

private val PRAISE_PHRASES = listOf(
    "太棒啦！",
    "答对啦，真聪明！",
    "好厉害呀！",
    "找得真准！"
)

private data class QuizQuestion(
    val target: Animal,
    val options: List<Animal>
)

private fun buildQuizQuestion(pool: List<Animal>, previousTargetId: String?): QuizQuestion {
    val candidates = pool.filter { it.id != previousTargetId }.ifEmpty { pool }
    val target = candidates.random()
    val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
    val options = (listOf(target) + distractors).shuffled()
    return QuizQuestion(target = target, options = options)
}

@Composable
fun QuizGameScreen(
    selectedCategory: AnimalCategory,
    displayMode: DisplayMode,
    speaker: AnimalSpeaker,
    soundPlayer: AnimalSoundPlayer,
    onBack: () -> Unit
) {
    BackHandler {
        soundPlayer.stop()
        speaker.stop()
        onBack()
    }

    val pool = remember(selectedCategory) {
        val catList = AnimalRepository.animalsFor(selectedCategory)
        if (catList.size >= 4) catList else AnimalRepository.animals
    }

    var score by remember { mutableIntStateOf(0) }
    var round by remember { mutableIntStateOf(1) }
    var question by remember(pool) { mutableStateOf(buildQuizQuestion(pool, null)) }
    var solved by remember { mutableStateOf(false) }
    var wrongIds by remember { mutableStateOf(emptySet<String>()) }
    var feedbackText by remember { mutableStateOf("") }

    // Speak prompt whenever a new round starts
    LaunchedEffect(round, question.target.id) {
        solved = false
        wrongIds = emptySet()
        feedbackText = ""
        soundPlayer.stop()
        delay(280)
        speaker.speakChinese("请找出，${question.target.nameZh}", SpeechTag.NAME_ZH)
    }

    // Auto-advance to next question after celebrating a correct answer
    LaunchedEffect(solved) {
        if (solved) {
            delay(1450)
            question = buildQuizQuestion(pool, question.target.id)
            round++
        }
    }

    val targetAccent = Color(question.target.accentColorHex)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBF4))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                FilledIconButton(
                    onClick = {
                        soundPlayer.stop()
                        speaker.stop()
                        onBack()
                    },
                    shape = CircleShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = Color.White,
                        contentColor = Color(0xFF2B241E)
                    ),
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "返回",
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "找一找",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF2B241E)
                    )
                    Text(
                        text = "${selectedCategory.label} · 第 $round 题",
                        fontSize = 12.sp,
                        color = Color(0xFF8C8177)
                    )
                }
            }

            // Star score pill
            Surface(
                shape = RoundedCornerShape(50),
                color = Color(0xFFFFF4D6),
                shadowElevation = 2.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = "星星得分",
                        tint = Color(0xFFFFA000),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "$score",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFE65100)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Question Prompt Card
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = Color.White,
            shadowElevation = 4.dp,
            border = BorderStroke(1.5.dp, targetAccent.copy(alpha = 0.25f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (feedbackText.isNotEmpty()) feedbackText else "听一听，哪一张是：",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (solved) Color(0xFF2E7D32) else Color(0xFF8C8177)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = question.target.pinyin,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = targetAccent,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = question.target.nameZh,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF2B241E),
                        letterSpacing = 2.sp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    FilledIconButton(
                        onClick = {
                            soundPlayer.stop()
                            speaker.speakChinese("请找出，${question.target.nameZh}", SpeechTag.NAME_ZH)
                        },
                        shape = CircleShape,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = targetAccent.copy(alpha = 0.14f),
                            contentColor = targetAccent
                        ),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "重播题目",
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    question.target.soundAssetPath?.let { soundPath ->
                        Spacer(modifier = Modifier.width(6.dp))
                        FilledIconButton(
                            onClick = {
                                speaker.stop()
                                soundPlayer.togglePlay(soundPath)
                            },
                            shape = CircleShape,
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = Color(0xFFFFF1E6),
                                contentColor = Color(0xFFFF8A4C)
                            ),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MusicNote,
                                contentDescription = "听叫声提示",
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // 2x2 Option Grid
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically)
        ) {
            val rows = question.options.chunked(2)
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    rowItems.forEach { option ->
                        val isCorrectTarget = option.id == question.target.id
                        val isWrongPicked = option.id in wrongIds
                        val isSolvedWinner = solved && isCorrectTarget

                        QuizOptionCard(
                            item = option,
                            displayMode = displayMode,
                            isCorrectHighlighted = isSolvedWinner,
                            isWrongDimmed = isWrongPicked,
                            onClick = {
                                if (solved || isWrongPicked) return@QuizOptionCard
                                if (isCorrectTarget) {
                                    solved = true
                                    score++
                                    val praise = PRAISE_PHRASES.random()
                                    feedbackText = "🎉 $praise 这就是${option.nameZh}！"
                                    soundPlayer.stop()
                                    speaker.speakChinese(praise, SpeechTag.NAME_ZH)
                                } else {
                                    wrongIds = wrongIds + option.id
                                    feedbackText = "再试一次哦，这是${option.nameZh}～"
                                    soundPlayer.stop()
                                    speaker.speakChinese("再试一次哦", SpeechTag.NAME_ZH)
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(0.95f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun QuizOptionCard(
    item: Animal,
    displayMode: DisplayMode,
    isCorrectHighlighted: Boolean,
    isWrongDimmed: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = when {
            isCorrectHighlighted -> 1.04f
            isWrongDimmed -> 0.94f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "quizCardScale"
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            isCorrectHighlighted -> Color(0xFF43A047)
            isWrongDimmed -> Color(0xFFE0D8CE)
            else -> Color.White
        },
        animationSpec = tween(220),
        label = "quizCardBorder"
    )
    val imageBitmap = rememberAssetImage(item.assetPathFor(displayMode))
    val bgColor = Color(item.cartoonBgHex)

    Card(
        modifier = modifier
            .scale(scale)
            .alpha(if (isWrongDimmed) 0.45f else 1f)
            .clip(RoundedCornerShape(24.dp))
            .clickable(enabled = !isWrongDimmed) { onClick() },
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(if (isCorrectHighlighted) 3.5.dp else 1.dp, borderColor),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isCorrectHighlighted) 8.dp else 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
                .clip(RoundedCornerShape(18.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (displayMode == DisplayMode.CARTOON) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(listOf(Color.White, bgColor))
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (imageBitmap != null) {
                        Image(
                            bitmap = imageBitmap,
                            contentDescription = item.nameZh,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp)
                        )
                    } else {
                        CircularProgressIndicator(modifier = Modifier.size(28.dp))
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(bgColor),
                    contentAlignment = Alignment.Center
                ) {
                    if (imageBitmap != null) {
                        Image(
                            bitmap = imageBitmap,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .blur(20.dp)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.14f))
                        )
                        Image(
                            bitmap = imageBitmap,
                            contentDescription = item.nameZh,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(4.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                    } else {
                        CircularProgressIndicator(modifier = Modifier.size(28.dp))
                    }
                }
            }

            if (isCorrectHighlighted) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFF43A047),
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "答对了",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            if (isWrongDimmed || isCorrectHighlighted) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.92f),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 8.dp)
                ) {
                    Text(
                        text = item.nameZh,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isCorrectHighlighted) Color(0xFF2E7D32) else Color(0xFF6E6258),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }
            }
        }
    }
}
