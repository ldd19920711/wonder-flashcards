package com.animalcards.app.model

enum class SpeechSpeed(
    val label: String,
    val rate: Float
) {
    SLOW("慢速", 0.72f),
    NORMAL("标准", 0.88f),
    FAST("较快", 1.08f)
}

enum class RestReminderOption(
    val label: String,
    val minutes: Int
) {
    OFF("关闭", 0),
    MIN_10("10分钟", 10),
    MIN_15("15分钟", 15),
    MIN_20("20分钟", 20)
}
