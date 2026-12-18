package com.animalcards.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Construction
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Forest
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Water
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.animalcards.app.data.AnimalRepository
import com.animalcards.app.model.AnimalCategory
import com.animalcards.app.model.DisplayMode
import com.animalcards.app.model.RestReminderOption
import com.animalcards.app.model.SpeechSpeed

@Composable
fun SettingsScreen(
    selectedCategory: AnimalCategory,
    bilingualEnabled: Boolean,
    autoPlayEnabled: Boolean,
    shuffleEnabled: Boolean,
    displayMode: DisplayMode,
    speechSpeed: SpeechSpeed,
    restReminder: RestReminderOption,
    onOpenCategories: () -> Unit,
    onOpenQuiz: () -> Unit,
    onBilingualChange: (Boolean) -> Unit,
    onAutoPlayChange: (Boolean) -> Unit,
    onShuffleChange: (Boolean) -> Unit,
    onDisplayModeChange: (DisplayMode) -> Unit,
    onSpeechSpeedChange: (SpeechSpeed) -> Unit,
    onRestReminderChange: (RestReminderOption) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val selectedStyle = categoryVisualStyle(selectedCategory)
    val selectedCount = AnimalRepository.animalsFor(selectedCategory).size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBF4))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledIconButton(
                onClick = onBack,
                shape = CircleShape,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFF2B241E)
                ),
                modifier = Modifier.size(44.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "返回首页",
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "设置",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF2B241E)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            // Entry card -> Second-level Category Picker screen
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFEDE6DC)),
                shadowElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .clickable { onOpenCategories() }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(selectedStyle.softBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = selectedStyle.icon,
                            contentDescription = "内容分类",
                            tint = selectedStyle.accent,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "内容分类",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2B241E)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "切换动物、恐龙、车辆、水果、蔬菜等",
                            fontSize = 12.sp,
                            color = Color(0xFF8C8177)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = selectedStyle.softBg
                    ) {
                        Text(
                            text = "${selectedCategory.label} · ${selectedCount}种",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = selectedStyle.accent,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = "进入分类页",
                        tint = Color(0xFF9B9188),
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Entry card -> Find-It Quiz Game
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFEDE6DC)),
                shadowElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .clickable { onOpenQuiz() }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFFFF4D6)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Extension,
                            contentDescription = "找一找小游戏",
                            tint = Color(0xFFFFA000),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "找一找小游戏",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2B241E)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "听语音找对应卡片，边玩边巩固记忆",
                            fontSize = 12.sp,
                            color = Color(0xFF8C8177)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xFFFFF4D6)
                    ) {
                        Text(
                            text = "去玩一局",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = "开始找一找",
                        tint = Color(0xFF9B9188),
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Learning & Display Preferences
            Text(
                text = "学习与播放",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2B241E)
            )
            Spacer(modifier = Modifier.height(10.dp))

            // Bilingual toggle
            ToggleSettingCard(
                icon = Icons.Rounded.Translate,
                iconTint = Color(0xFFFF8A4C),
                iconBg = Color(0xFFFFF1E6),
                title = "中英双语模式",
                subtitle = "展示英文名称，点击英文可听英语读音",
                checked = bilingualEnabled,
                accentColor = Color(0xFFFF8A4C),
                onCheckedChange = onBilingualChange
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Auto-play toggle
            ToggleSettingCard(
                icon = Icons.Rounded.PlayCircle,
                iconTint = Color(0xFF4CAF50),
                iconBg = Color(0xFFEAF7EC),
                title = "自动放映模式",
                subtitle = "返回首页后自动朗读、播叫声并循环翻页",
                checked = autoPlayEnabled,
                accentColor = Color(0xFF4CAF50),
                onCheckedChange = onAutoPlayChange
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Shuffle toggle
            ToggleSettingCard(
                icon = Icons.Rounded.Shuffle,
                iconTint = Color(0xFF039BE5),
                iconBg = Color(0xFFE4F4FD),
                title = "随机顺序",
                subtitle = "打乱当前分类的动物展示顺序",
                checked = shuffleEnabled,
                accentColor = Color(0xFF039BE5),
                onCheckedChange = onShuffleChange
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Default display mode (remembered automatically)
            OptionSelectorCard(
                icon = if (displayMode == DisplayMode.CARTOON) Icons.Rounded.AutoAwesome else Icons.Rounded.PhotoCamera,
                iconTint = Color(0xFF5C6BC0),
                iconBg = Color(0xFFECEFFA),
                title = "默认展示模式",
                subtitle = "自动记住上次选择，下次打开保持一致",
                options = DisplayMode.entries,
                selected = displayMode,
                labelOf = { it.label },
                accentColor = Color(0xFF5C6BC0),
                onSelect = onDisplayModeChange
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Speech speed selector
            OptionSelectorCard(
                icon = Icons.Rounded.Speed,
                iconTint = Color(0xFF26A69A),
                iconBg = Color(0xFFE6F6F4),
                title = "朗读语速",
                subtitle = "慢速更适合小宝宝跟读认字",
                options = SpeechSpeed.entries,
                selected = speechSpeed,
                labelOf = { it.label },
                accentColor = Color(0xFF26A69A),
                onSelect = onSpeechSpeedChange
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Rest reminder timer
            OptionSelectorCard(
                icon = Icons.Rounded.Bedtime,
                iconTint = Color(0xFF7E57C2),
                iconBg = Color(0xFFF1ECFA),
                title = "定时休息提醒",
                subtitle = "到点温柔提醒护眼休息",
                options = RestReminderOption.entries,
                selected = restReminder,
                labelOf = { it.label },
                accentColor = Color(0xFF7E57C2),
                onSelect = onRestReminderChange
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun CategoryPickerScreen(
    selectedCategory: AnimalCategory,
    onSelectCategory: (AnimalCategory) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val orderedCategories = listOf(
        AnimalCategory.COMMON,
        AnimalCategory.LAND,
        AnimalCategory.OCEAN,
        AnimalCategory.SKY,
        AnimalCategory.ALL,
        AnimalCategory.DINOSAURS,
        AnimalCategory.VEHICLES,
        AnimalCategory.FRUITS,
        AnimalCategory.VEGETABLES,
        AnimalCategory.DAILY_ITEMS,
        AnimalCategory.NATURE_SPACE
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBF4))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledIconButton(
                onClick = onBack,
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
            Text(
                text = "内容分类",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF2B241E)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "点击分类即可切换，首页将展示对应分类的卡片",
            fontSize = 13.sp,
            color = Color(0xFF8C8177)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            orderedCategories.forEach { category ->
                val isSelected = category == selectedCategory
                val count = AnimalRepository.animalsFor(category).size
                val style = categoryVisualStyle(category)

                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color.White,
                    border = if (isSelected) {
                        BorderStroke(2.dp, style.accent)
                    } else {
                        BorderStroke(1.dp, Color(0xFFEDE6DC))
                    },
                    shadowElevation = if (isSelected) 4.dp else 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { onSelectCategory(category) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(style.softBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = style.icon,
                                contentDescription = category.label,
                                tint = style.accent,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = category.label,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF2B241E)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = style.softBg
                                ) {
                                    Text(
                                        text = "${count}种",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = style.accent,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = category.subtitle,
                                fontSize = 12.sp,
                                color = Color(0xFF8C8177)
                            )
                        }

                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "已选中",
                                tint = style.accent,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ToggleSettingCard(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    title: String,
    subtitle: String,
    checked: Boolean,
    accentColor: Color,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFEDE6DC)),
        shadowElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable { onCheckedChange(!checked) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2B241E)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = Color(0xFF8C8177)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = accentColor
                )
            )
        }
    }
}

@Composable
private fun <T> OptionSelectorCard(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    title: String,
    subtitle: String,
    options: List<T>,
    selected: T,
    labelOf: (T) -> String,
    accentColor: Color,
    onSelect: (T) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFEDE6DC)),
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(iconBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = iconTint,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2B241E)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = Color(0xFF8C8177)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                options.forEach { option ->
                    val isSelected = option == selected
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) accentColor else Color(0xFFF6F2EC),
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelect(option) }
                    ) {
                        Text(
                            text = labelOf(option),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else Color(0xFF5D534A),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 9.dp)
                        )
                    }
                }
            }
        }
    }
}

private data class CategoryStyle(
    val icon: ImageVector,
    val accent: Color,
    val softBg: Color
)

private fun categoryVisualStyle(category: AnimalCategory): CategoryStyle = when (category) {
    AnimalCategory.COMMON -> CategoryStyle(
        icon = Icons.Rounded.Star,
        accent = Color(0xFFFF8A4C),
        softBg = Color(0xFFFFF1E6)
    )
    AnimalCategory.LAND -> CategoryStyle(
        icon = Icons.Rounded.Forest,
        accent = Color(0xFF4CAF50),
        softBg = Color(0xFFEAF7EC)
    )
    AnimalCategory.OCEAN -> CategoryStyle(
        icon = Icons.Rounded.Water,
        accent = Color(0xFF039BE5),
        softBg = Color(0xFFE4F4FD)
    )
    AnimalCategory.SKY -> CategoryStyle(
        icon = Icons.Rounded.Flight,
        accent = Color(0xFF7E57C2),
        softBg = Color(0xFFF1ECFA)
    )
    AnimalCategory.ALL -> CategoryStyle(
        icon = Icons.Rounded.GridView,
        accent = Color(0xFF607D8B),
        softBg = Color(0xFFEDF1F4)
    )
    AnimalCategory.VEHICLES -> CategoryStyle(
        icon = Icons.Rounded.Construction,
        accent = Color(0xFFF57C00),
        softBg = Color(0xFFFFF2E2)
    )
    AnimalCategory.FRUITS -> CategoryStyle(
        icon = Icons.Rounded.LocalFlorist,
        accent = Color(0xFFE53935),
        softBg = Color(0xFFFDEAEA)
    )
    AnimalCategory.VEGETABLES -> CategoryStyle(
        icon = Icons.Rounded.Eco,
        accent = Color(0xFF2E7D32),
        softBg = Color(0xFFE8F5E9)
    )
    AnimalCategory.DINOSAURS -> CategoryStyle(
        icon = Icons.Rounded.Pets,
        accent = Color(0xFF00897B),
        softBg = Color(0xFFE4F5F3)
    )
    AnimalCategory.DAILY_ITEMS -> CategoryStyle(
        icon = Icons.Rounded.Home,
        accent = Color(0xFF5C6BC0),
        softBg = Color(0xFFECEFFA)
    )
    AnimalCategory.NATURE_SPACE -> CategoryStyle(
        icon = Icons.Rounded.WbSunny,
        accent = Color(0xFFFFA000),
        softBg = Color(0xFFFFF5E0)
    )
}
