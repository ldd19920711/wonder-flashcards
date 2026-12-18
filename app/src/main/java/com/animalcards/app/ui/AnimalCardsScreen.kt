package com.animalcards.app.ui

import android.app.Activity
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.systemGestureExclusion
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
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
import com.animalcards.app.model.RestReminderOption
import com.animalcards.app.model.SpeechSpeed
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue
import kotlin.math.roundToInt
import kotlin.random.Random

private const val PREFS_NAME = "animal_cards_prefs"
private const val KEY_SELECTED_CATEGORY = "selected_category"
private const val KEY_BILINGUAL_ENABLED = "bilingual_enabled"
private const val KEY_DISPLAY_MODE = "display_mode"
private const val KEY_SPEECH_SPEED = "speech_speed"
private const val KEY_REST_REMINDER = "rest_reminder"
private const val KEY_SHUFFLE_ENABLED = "shuffle_enabled"

private enum class AppPage {
    HOME,
    SETTINGS,
    CATEGORIES,
    QUIZ
}

@Composable
fun AnimalCardsScreen() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE) }

    var selectedCategory by rememberSaveable {
        val saved = prefs.getString(KEY_SELECTED_CATEGORY, AnimalCategory.ALL.name)
        val initial = runCatching { AnimalCategory.valueOf(saved ?: "") }
            .getOrDefault(AnimalCategory.ALL)
        mutableStateOf(initial)
    }
    var bilingualEnabled by rememberSaveable {
        mutableStateOf(prefs.getBoolean(KEY_BILINGUAL_ENABLED, true))
    }
    var displayMode by rememberSaveable {
        val saved = prefs.getString(KEY_DISPLAY_MODE, DisplayMode.CARTOON.name)
        val initial = runCatching { DisplayMode.valueOf(saved ?: "") }
            .getOrDefault(DisplayMode.CARTOON)
        mutableStateOf(initial)
    }
    var speechSpeed by rememberSaveable {
        val saved = prefs.getString(KEY_SPEECH_SPEED, SpeechSpeed.NORMAL.name)
        val initial = runCatching { SpeechSpeed.valueOf(saved ?: "") }
            .getOrDefault(SpeechSpeed.NORMAL)
        mutableStateOf(initial)
    }
    var restReminder by rememberSaveable {
        val saved = prefs.getString(KEY_REST_REMINDER, RestReminderOption.OFF.name)
        val initial = runCatching { RestReminderOption.valueOf(saved ?: "") }
            .getOrDefault(RestReminderOption.OFF)
        mutableStateOf(initial)
    }

    var isShuffled by rememberSaveable {
        mutableStateOf(prefs.getBoolean(KEY_SHUFFLE_ENABLED, false))
    }
    var shuffleSeed by rememberSaveable { mutableIntStateOf(1) }
    var isAutoPlaying by rememberSaveable { mutableStateOf(false) }
    var currentPage by rememberSaveable { mutableStateOf(AppPage.HOME) }
    var categoryFromHome by rememberSaveable { mutableStateOf(false) }
    var showRestDialog by remember { mutableStateOf(false) }
    var restTimerEpoch by remember { mutableIntStateOf(0) }

    val speaker = remember { AnimalSpeaker(context) }
    val soundPlayer = remember { AnimalSoundPlayer(context) }

    LaunchedEffect(speechSpeed) {
        speaker.baseSpeechRate = speechSpeed.rate
    }

    // Rest reminder countdown timer
    LaunchedEffect(restReminder, restTimerEpoch) {
        if (restReminder.minutes > 0) {
            delay(restReminder.minutes * 60_000L)
            isAutoPlaying = false
            soundPlayer.stop()
            speaker.stop()
            showRestDialog = true
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            soundPlayer.stop()
            speaker.shutdown()
        }
    }

    if (currentPage == AppPage.SETTINGS) {
        LaunchedEffect(Unit) {
            soundPlayer.stop()
            speaker.stop()
        }
        SettingsScreen(
            selectedCategory = selectedCategory,
            bilingualEnabled = bilingualEnabled,
            autoPlayEnabled = isAutoPlaying,
            shuffleEnabled = isShuffled,
            displayMode = displayMode,
            speechSpeed = speechSpeed,
            restReminder = restReminder,
            onOpenCategories = {
                categoryFromHome = false
                currentPage = AppPage.CATEGORIES
            },
            onOpenQuiz = {
                currentPage = AppPage.QUIZ
            },
            onBilingualChange = { enabled ->
                bilingualEnabled = enabled
                prefs.edit().putBoolean(KEY_BILINGUAL_ENABLED, enabled).apply()
            },
            onAutoPlayChange = { enabled ->
                isAutoPlaying = enabled
            },
            onShuffleChange = { enabled ->
                if (enabled) {
                    shuffleSeed++
                }
                isShuffled = enabled
                prefs.edit().putBoolean(KEY_SHUFFLE_ENABLED, enabled).apply()
            },
            onDisplayModeChange = { mode ->
                displayMode = mode
                prefs.edit().putString(KEY_DISPLAY_MODE, mode.name).apply()
            },
            onSpeechSpeedChange = { speed ->
                speechSpeed = speed
                prefs.edit().putString(KEY_SPEECH_SPEED, speed.name).apply()
            },
            onRestReminderChange = { option ->
                restReminder = option
                restTimerEpoch++
                prefs.edit().putString(KEY_REST_REMINDER, option.name).apply()
            },
            onBack = { currentPage = AppPage.HOME }
        )
        return
    }

    if (currentPage == AppPage.CATEGORIES) {
        LaunchedEffect(Unit) {
            soundPlayer.stop()
            speaker.stop()
        }
        CategoryPickerScreen(
            selectedCategory = selectedCategory,
            onSelectCategory = { newCategory ->
                selectedCategory = newCategory
                prefs.edit().putString(KEY_SELECTED_CATEGORY, newCategory.name).apply()
                currentPage = AppPage.HOME
            },
            onBack = {
                currentPage = if (categoryFromHome) AppPage.HOME else AppPage.SETTINGS
            }
        )
        return
    }

    val effectiveDisplayMode = if (selectedCategory.supportsRealistic) {
        displayMode
    } else {
        DisplayMode.CARTOON
    }

    if (currentPage == AppPage.QUIZ) {
        QuizGameScreen(
            selectedCategory = selectedCategory,
            displayMode = effectiveDisplayMode,
            speaker = speaker,
            soundPlayer = soundPlayer,
            onBack = { currentPage = AppPage.SETTINGS }
        )
        return
    }

    val animals = remember(selectedCategory, isShuffled, shuffleSeed) {
        val base = AnimalRepository.animalsFor(selectedCategory)
        if (isShuffled) base.shuffled(Random(shuffleSeed)) else base
    }

    // Prevent kids from accidentally exiting the app via edge back gesture:
    // require pressing back twice within 2 seconds on the home screen.
    var lastBackPressMs by remember { mutableLongStateOf(0L) }
    BackHandler {
        val now = System.currentTimeMillis()
        if (now - lastBackPressMs < 2000L) {
            (context as? Activity)?.finish()
        } else {
            lastBackPressMs = now
            Toast.makeText(context, "再按一次退出应用", Toast.LENGTH_SHORT).show()
        }
    }

    key(selectedCategory, isShuffled, shuffleSeed) {
        AnimalCardsHomeContent(
            animals = animals,
            selectedCategory = selectedCategory,
            bilingualEnabled = bilingualEnabled,
            displayMode = effectiveDisplayMode,
            isAutoPlaying = isAutoPlaying,
            speaker = speaker,
            soundPlayer = soundPlayer,
            onModeChange = { mode ->
                displayMode = mode
                prefs.edit().putString(KEY_DISPLAY_MODE, mode.name).apply()
            },
            onOpenSettings = { currentPage = AppPage.SETTINGS },
            onOpenCategories = {
                categoryFromHome = true
                currentPage = AppPage.CATEGORIES
            }
        )
    }

    if (showRestDialog) {
        AlertDialog(
            onDismissRequest = {
                showRestDialog = false
                restTimerEpoch++
            },
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Bedtime,
                    contentDescription = null,
                    tint = Color(0xFF7E57C2),
                    modifier = Modifier.size(36.dp)
                )
            },
            title = {
                Text(
                    text = "该休息一下眼睛啦",
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF2B241E)
                )
            },
            text = {
                Text(
                    text = "已经看满 ${restReminder.minutes} 分钟啦，让眼睛休息一下吧！",
                    fontSize = 15.sp,
                    color = Color(0xFF5D534A)
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showRestDialog = false
                        restTimerEpoch++
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF7E57C2),
                        contentColor = Color.White
                    )
                ) {
                    Text("再看一会儿")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showRestDialog = false
                        restReminder = RestReminderOption.OFF
                        prefs.edit().putString(KEY_REST_REMINDER, RestReminderOption.OFF.name).apply()
                    }
                ) {
                    Text("关闭提醒", color = Color(0xFF8C8177))
                }
            },
            containerColor = Color(0xFFFFFBF4),
            shape = RoundedCornerShape(28.dp)
        )
    }
}

@Composable
private fun AnimalCardsHomeContent(
    animals: List<Animal>,
    selectedCategory: AnimalCategory,
    bilingualEnabled: Boolean,
    displayMode: DisplayMode,
    isAutoPlaying: Boolean,
    speaker: AnimalSpeaker,
    soundPlayer: AnimalSoundPlayer,
    onModeChange: (DisplayMode) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenCategories: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { animals.size })
    var expandedFactAnimalId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(pagerState.settledPage) {
        if (!isAutoPlaying) {
            soundPlayer.stop()
            speaker.stop()
        }
        expandedFactAnimalId = null
    }

    // Auto-play slideshow loop: keep pagerState.currentPage OUT of keys so animateScrollToPage
    // is never cancelled mid-animation when currentPage flips halfway through the scroll.
    LaunchedEffect(isAutoPlaying, bilingualEnabled, animals) {
        if (!isAutoPlaying || animals.isEmpty()) return@LaunchedEffect
        while (true) {
            while (pagerState.isScrollInProgress) {
                delay(120)
            }
            val currentPage = pagerState.settledPage.coerceIn(0, animals.lastIndex)
            val animal = animals[currentPage]
            delay(450)
            speaker.speakChinese(animal.nameZh, SpeechTag.NAME_ZH)
            delay(1500)
            if (bilingualEnabled) {
                speaker.speakEnglish(animal.englishName)
                delay(1500)
            }
            val soundPath = animal.soundAssetPath
            if (soundPath != null) {
                soundPlayer.play(soundPath)
                var waited = 0
                while (soundPlayer.isPlaying && waited < 3000) {
                    delay(200)
                    waited += 200
                }
                soundPlayer.stop()
                delay(700)
            } else {
                delay(1300)
            }
            if (animals.size > 1) {
                val nextPage = (pagerState.settledPage + 1) % animals.size
                pagerState.animateScrollToPage(
                    page = nextPage,
                    animationSpec = tween(durationMillis = 480)
                )
            }
        }
    }

    val currentAnimal = animals[pagerState.currentPage]
    val accentColor by animateColorAsState(
        targetValue = Color(currentAnimal.accentColorHex),
        animationSpec = tween(durationMillis = 350),
        label = "accentColor"
    )
    val pageBackground by animateColorAsState(
        targetValue = if (displayMode == DisplayMode.CARTOON) {
            Color(currentAnimal.cartoonBgHex)
        } else {
            Color(0xFFF3F5F8)
        },
        animationSpec = tween(durationMillis = 350),
        label = "pageBackground"
    )

    // Prefetch adjacent pages and alternate mode for smooth swiping and instant mode toggle
    LaunchedEffect(pagerState.currentPage, displayMode, animals) {
        val current = pagerState.currentPage
        if (selectedCategory.supportsRealistic) {
            val altMode = if (displayMode == DisplayMode.CARTOON) {
                DisplayMode.REALISTIC
            } else {
                DisplayMode.CARTOON
            }
            AssetImageCache.load(context, animals[current].assetPathFor(altMode))
        }
        if (current > 0) {
            AssetImageCache.load(context, animals[current - 1].assetPathFor(displayMode))
        }
        if (current < animals.lastIndex) {
            AssetImageCache.load(context, animals[current + 1].assetPathFor(displayMode))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(pageBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopHeaderBar(
            selectedCategory = selectedCategory,
            currentIndex = pagerState.currentPage,
            totalCount = animals.size,
            displayMode = displayMode,
            accentColor = accentColor,
            onModeChange = onModeChange,
            onTitleClick = onOpenSettings,
            onCategoryBadgeClick = onOpenCategories
        )

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            HorizontalPager(
                state = pagerState,
                contentPadding = PaddingValues(horizontal = 24.dp),
                pageSpacing = 16.dp,
                beyondViewportPageCount = 1,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                val animal = animals[page]
                val pageOffset = (
                    (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
                    ).absoluteValue.coerceIn(0f, 1f)
                val cardScale = 1f - 0.06f * pageOffset
                val cardAlpha = 1f - 0.22f * pageOffset

                AnimalFeatureCard(
                    animal = animal,
                    displayMode = displayMode,
                    bilingualEnabled = bilingualEnabled,
                    showFunFact = expandedFactAnimalId == animal.id,
                    isSpeakingNameZh = speaker.isSpeaking &&
                        speaker.activeTag == SpeechTag.NAME_ZH &&
                        pagerState.currentPage == page,
                    isSpeakingNameEn = speaker.isSpeaking &&
                        speaker.activeTag == SpeechTag.NAME_EN &&
                        pagerState.currentPage == page,
                    isPlayingSound = soundPlayer.isPlaying &&
                        soundPlayer.currentAssetPath == animal.soundAssetPath,
                    onReadNameZhClick = {
                        soundPlayer.stop()
                        speaker.speakChinese(animal.nameZh, SpeechTag.NAME_ZH)
                    },
                    onReadNameEnClick = {
                        soundPlayer.stop()
                        speaker.speakEnglish(animal.englishName)
                    },
                    onPlaySoundClick = {
                        animal.soundAssetPath?.let { path ->
                            speaker.stop()
                            soundPlayer.togglePlay(path)
                        }
                    },
                    onToggleFunFact = {
                        if (expandedFactAnimalId == animal.id) {
                            expandedFactAnimalId = null
                            if (speaker.activeTag == SpeechTag.FUN_FACT) {
                                speaker.stop()
                            }
                        } else {
                            expandedFactAnimalId = animal.id
                            soundPlayer.stop()
                            if (animal.funFactZh.isNotBlank()) {
                                speaker.speakChinese(animal.funFactZh, SpeechTag.FUN_FACT)
                            }
                        }
                    },
                    onReadFunFactClick = {
                        soundPlayer.stop()
                        if (animal.funFactZh.isNotBlank()) {
                            speaker.speakChinese(animal.funFactZh, SpeechTag.FUN_FACT)
                        }
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = cardScale
                            scaleY = cardScale
                            alpha = cardAlpha
                        }
                )
            }

            // Left & right edge touch guards: consume accidental palm/edge swipes starting
            // at the outermost 22dp, and exclude system back gestures along the 200dp grip zone.
            EdgeTouchGuard(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .width(22.dp)
                    .fillMaxHeight()
            )
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .width(28.dp)
                    .height(200.dp)
                    .systemGestureExclusion()
            )
            EdgeTouchGuard(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .width(22.dp)
                    .fillMaxHeight()
            )
            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .width(28.dp)
                    .height(200.dp)
                    .systemGestureExclusion()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomPagerControls(
            currentIndex = pagerState.currentPage,
            totalCount = animals.size,
            accentColor = accentColor,
            onPrevious = {
                if (pagerState.currentPage > 0) {
                    scope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage - 1)
                    }
                }
            },
            onNext = {
                if (pagerState.currentPage < animals.lastIndex) {
                    scope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                    }
                }
            },
            onSelectPage = { targetPage, animate ->
                if (targetPage != pagerState.currentPage) {
                    scope.launch {
                        if (animate) {
                            pagerState.animateScrollToPage(targetPage)
                        } else {
                            pagerState.scrollToPage(targetPage)
                        }
                    }
                }
            }
        )
    }
}

@Composable
private fun EdgeTouchGuard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.pointerInput(Unit) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false)
                down.consume()
                do {
                    val event = awaitPointerEvent()
                    event.changes.forEach { it.consume() }
                } while (event.changes.any { it.pressed })
            }
        }
    )
}

@Composable
private fun TopHeaderBar(
    selectedCategory: AnimalCategory,
    currentIndex: Int,
    totalCount: Int,
    displayMode: DisplayMode,
    accentColor: Color,
    onModeChange: (DisplayMode) -> Unit,
    onTitleClick: () -> Unit,
    onCategoryBadgeClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onTitleClick() }
                    .padding(horizontal = 2.dp, vertical = 2.dp)
            ) {
                Text(
                    text = "奇妙认知卡",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF2B241E),
                    maxLines = 1,
                    softWrap = false
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Rounded.Settings,
                    contentDescription = "打开设置",
                    tint = Color(0xFF7D7268),
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White.copy(alpha = 0.88f),
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable { onCategoryBadgeClick() }
            ) {
                val badgeText = "${selectedCategory.label} · ${currentIndex + 1} / $totalCount"
                Text(
                    text = badgeText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }
        }

        if (selectedCategory.supportsRealistic) {
            ModeTogglePill(
                displayMode = displayMode,
                accentColor = accentColor,
                onModeChange = onModeChange
            )
        }
    }
}

@Composable
private fun ModeTogglePill(
    displayMode: DisplayMode,
    accentColor: Color,
    onModeChange: (DisplayMode) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = Color.White.copy(alpha = 0.9f),
        shadowElevation = 3.dp
    ) {
        Row(
            modifier = Modifier.padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DisplayMode.entries.forEach { mode ->
                val selected = mode == displayMode
                val bgColor by animateColorAsState(
                    targetValue = if (selected) accentColor else Color.Transparent,
                    animationSpec = tween(220),
                    label = "toggleBg"
                )
                val contentColor by animateColorAsState(
                    targetValue = if (selected) Color.White else Color(0xFF5D534A),
                    animationSpec = tween(220),
                    label = "toggleText"
                )
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(bgColor)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onModeChange(mode) }
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (mode == DisplayMode.CARTOON) {
                            Icons.Rounded.AutoAwesome
                        } else {
                            Icons.Rounded.PhotoCamera
                        },
                        contentDescription = mode.label,
                        tint = contentColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = mode.label,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = contentColor,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

@Composable
private fun AnimalFeatureCard(
    animal: Animal,
    displayMode: DisplayMode,
    bilingualEnabled: Boolean,
    showFunFact: Boolean,
    isSpeakingNameZh: Boolean,
    isSpeakingNameEn: Boolean,
    isPlayingSound: Boolean,
    onReadNameZhClick: () -> Unit,
    onReadNameEnClick: () -> Unit,
    onPlaySoundClick: () -> Unit,
    onToggleFunFact: () -> Unit,
    onReadFunFactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accentColor = Color(animal.accentColorHex)
    val cartoonBgColor = Color(animal.cartoonBgHex)
    val hasSound = animal.soundAssetPath != null
    val nameScale by animateFloatAsState(
        targetValue = if (isSpeakingNameZh) 1.06f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "nameScale"
    )
    val englishScale by animateFloatAsState(
        targetValue = if (isSpeakingNameEn) 1.08f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "englishScale"
    )
    val speakerScale by animateFloatAsState(
        targetValue = if (isPlayingSound) 1.18f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "speakerScale"
    )

    Card(
        modifier = modifier.clip(RoundedCornerShape(32.dp)),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Upper image stage (~66% in bilingual mode, ~70% otherwise)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(if (bilingualEnabled) 0.65f else 0.70f)
                    .padding(14.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {
                Crossfade(
                    targetState = displayMode,
                    animationSpec = tween(durationMillis = 320),
                    label = "animalImageCrossfade",
                    modifier = Modifier.fillMaxSize()
                ) { mode ->
                    val imageBitmap = rememberAssetImage(animal.assetPathFor(mode))
                    if (mode == DisplayMode.CARTOON) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(
                                            Color.White,
                                            cartoonBgColor
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (imageBitmap != null) {
                                Image(
                                    bitmap = imageBitmap,
                                    contentDescription = "${animal.nameZh}卡通图片",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(28.dp)
                                )
                            } else {
                                CircularProgressIndicator(
                                    color = accentColor,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(cartoonBgColor),
                            contentAlignment = Alignment.Center
                        ) {
                            if (imageBitmap != null) {
                                // Soft blurred ambient backdrop so there are no harsh letterbox bars
                                Image(
                                    bitmap = imageBitmap,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .blur(26.dp)
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color.Black.copy(alpha = 0.16f))
                                )
                                // Full uncropped animal photo (head & body always completely visible)
                                Image(
                                    bitmap = imageBitmap,
                                    contentDescription = "${animal.nameZh}写实照片",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(6.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                )
                            } else {
                                CircularProgressIndicator(
                                    color = accentColor,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                    }
                }

                // Top-left Fun Fact button
                if (animal.funFactZh.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (showFunFact) Color(0xFFFFB300) else Color.White.copy(alpha = 0.90f),
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(12.dp)
                            .clip(RoundedCornerShape(50))
                            .clickable { onToggleFunFact() }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = "趣味小百科",
                                tint = if (showFunFact) Color.White else Color(0xFFFFA000),
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "小百科",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (showFunFact) Color.White else Color(0xFF5D534A)
                            )
                        }
                    }
                }

                // Category badge
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.88f),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                ) {
                    Text(
                        text = animal.category,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = accentColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                // Sliding Fun Fact overlay at bottom of image stage
                androidx.compose.animation.AnimatedVisibility(
                    visible = showFunFact && animal.funFactZh.isNotBlank(),
                    enter = fadeIn(tween(200)) + slideInVertically(tween(240)) { it / 2 },
                    exit = fadeOut(tween(180)) + slideOutVertically(tween(200)) { it / 2 },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0xFF2B241E).copy(alpha = 0.86f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onReadFunFactClick() }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = Color(0xFFFFD54F),
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = animal.funFactZh,
                                fontSize = 14.sp,
                                lineHeight = 20.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.White,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "关闭小百科",
                                tint = Color.White.copy(alpha = 0.75f),
                                modifier = Modifier
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .clickable { onToggleFunFact() }
                                    .padding(2.dp)
                            )
                        }
                    }
                }
            }

            // Lower caption area: Tap Chinese text to read Chinese, English pill to read English, speaker for sound
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(if (bilingualEnabled) 0.35f else 0.30f)
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .scale(nameScale)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onReadNameZhClick() }
                            .padding(horizontal = 14.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = animal.pinyin,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Medium,
                            letterSpacing = 1.5.sp,
                            color = accentColor,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = animal.nameZh,
                            fontSize = 38.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF2B241E),
                            letterSpacing = 2.sp
                        )
                    }

                    if (hasSound) {
                        Spacer(modifier = Modifier.width(8.dp))
                        FilledIconButton(
                            onClick = onPlaySoundClick,
                            shape = CircleShape,
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = if (isPlayingSound) {
                                    accentColor
                                } else {
                                    accentColor.copy(alpha = 0.14f)
                                },
                                contentColor = if (isPlayingSound) Color.White else accentColor
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .scale(speakerScale)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "播放${animal.nameZh}叫声",
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                }

                if (bilingualEnabled) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (isSpeakingNameEn) accentColor.copy(alpha = 0.18f) else Color(0xFFF6F2EC),
                        modifier = Modifier
                            .scale(englishScale)
                            .clip(RoundedCornerShape(50))
                            .clickable { onReadNameEnClick() }
                    ) {
                        Text(
                            text = animal.englishName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.5.sp,
                            color = if (isSpeakingNameEn) accentColor else Color(0xFF5D534A),
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (hasSound) {
                        "点击文字读名称 · 点击喇叭听叫声"
                    } else {
                        "点击文字读名称 · 左右滑动切换"
                    },
                    fontSize = 12.sp,
                    color = Color(0xFF9B9188)
                )
            }
        }
    }
}

@Composable
private fun BottomPagerControls(
    currentIndex: Int,
    totalCount: Int,
    accentColor: Color,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSelectPage: (Int, Boolean) -> Unit
) {
    var barWidthPx by remember { mutableIntStateOf(0) }

    fun jumpByOffsetX(offsetX: Float, animate: Boolean) {
        if (barWidthPx <= 0 || totalCount <= 1) return
        val fraction = (offsetX / barWidthPx.toFloat()).coerceIn(0f, 1f)
        val target = (fraction * (totalCount - 1)).roundToInt().coerceIn(0, totalCount - 1)
        onSelectPage(target, animate)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        FilledIconButton(
            onClick = onPrevious,
            enabled = currentIndex > 0,
            shape = CircleShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = Color.White,
                contentColor = Color(0xFF2B241E),
                disabledContainerColor = Color.White.copy(alpha = 0.45f),
                disabledContentColor = Color(0xFFBDB5AE)
            ),
            modifier = Modifier.size(48.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                contentDescription = "上一个动物",
                modifier = Modifier.size(28.dp)
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
                .height(36.dp)
                .onSizeChanged { barWidthPx = it.width }
                .pointerInput(totalCount) {
                    detectTapGestures { offset ->
                        jumpByOffsetX(offset.x, animate = true)
                    }
                }
                .pointerInput(totalCount) {
                    detectHorizontalDragGestures { change, _ ->
                        change.consume()
                        jumpByOffsetX(change.position.x, animate = false)
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / totalCount.toFloat() },
                color = accentColor,
                trackColor = Color.White.copy(alpha = 0.85f),
                strokeCap = StrokeCap.Round,
                drawStopIndicator = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
            )
        }

        FilledIconButton(
            onClick = onNext,
            enabled = currentIndex < totalCount - 1,
            shape = CircleShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = Color.White,
                contentColor = Color(0xFF2B241E),
                disabledContainerColor = Color.White.copy(alpha = 0.45f),
                disabledContentColor = Color(0xFFBDB5AE)
            ),
            modifier = Modifier.size(48.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = "下一个动物",
                modifier = Modifier.size(28.dp)
            )
        }
    }
}
