package com.animalcards.app.model

enum class DisplayMode(val label: String) {
    CARTOON("卡通"),
    REALISTIC("写实")
}

enum class AnimalCategory(
    val label: String,
    val subtitle: String,
    val supportsRealistic: Boolean = true
) {
    ALL("全部动物", "展示内置的全部动物"),
    COMMON("常见", "小朋友最熟悉的经典动物"),
    LAND("陆地", "生活在草原、森林与农场"),
    OCEAN("海洋", "生活在海洋与极地水域"),
    SKY("天空", "展翅翱翔的鸟类与昆虫"),
    DINOSAURS("恐龙世界", "霸王龙、三角龙等史前恐龙", supportsRealistic = false),
    VEHICLES("各种车辆", "工程车、交通工具、高铁与坦克"),
    FRUITS("常见水果", "苹果、西瓜、草莓等香甜水果"),
    VEGETABLES("常见蔬菜", "西红柿、胡萝卜、西兰花等健康蔬菜"),
    DAILY_ITEMS("日常用品", "牙刷、水杯、书包等生活好物"),
    NATURE_SPACE("自然与宇宙", "太阳、彩虹、火箭与神秘星球")
}

private val ANIMAL_HABITAT_CATEGORIES = setOf(
    AnimalCategory.COMMON,
    AnimalCategory.LAND,
    AnimalCategory.OCEAN,
    AnimalCategory.SKY
)

data class Animal(
    val id: String,
    val nameZh: String,
    val pinyin: String,
    val englishName: String,
    val category: String,
    val accentColorHex: Long,
    val cartoonBgHex: Long,
    val soundFileName: String? = null,
    val filterCategories: Set<AnimalCategory> = emptySet(),
    val funFactZh: String = ""
) {
    val realisticAssetPath: String
        get() = "animals/realistic/$id.jpg"

    val cartoonAssetPath: String
        get() = "animals/cartoon/$id.png"

    val soundAssetPath: String?
        get() = soundFileName?.let { "animals/sounds/$it" }

    fun assetPathFor(mode: DisplayMode): String = when (mode) {
        DisplayMode.CARTOON -> cartoonAssetPath
        DisplayMode.REALISTIC -> realisticAssetPath
    }

    fun matches(target: AnimalCategory): Boolean = when (target) {
        AnimalCategory.ALL -> filterCategories.any { it in ANIMAL_HABITAT_CATEGORIES }
        else -> target in filterCategories
    }
}
