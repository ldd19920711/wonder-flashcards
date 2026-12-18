package com.animalcards.app

import com.animalcards.app.data.AnimalRepository
import com.animalcards.app.model.AnimalCategory
import com.animalcards.app.model.DisplayMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import javax.imageio.ImageIO

class AnimalRepositoryTest {

    @Test
    fun repositoryContainsAtLeast50UniqueAnimals() {
        val animals = AnimalRepository.animals
        assertTrue("Expected at least 50 animals, got ${animals.size}", animals.size >= 50)
        assertEquals(
            "Animal IDs must be unique",
            animals.size,
            animals.map { it.id }.toSet().size
        )
    }

    @Test
    fun everyAnimalHasValidChineseNameAndPinyin() {
        AnimalRepository.animals.forEach { animal ->
            assertTrue("Blank Chinese name for ${animal.id}", animal.nameZh.isNotBlank())
            assertTrue("Blank Pinyin for ${animal.id}", animal.pinyin.isNotBlank())
            assertTrue("Blank English name for ${animal.id}", animal.englishName.isNotBlank())
            assertTrue("Blank fun fact for ${animal.id}", animal.funFactZh.isNotBlank())
            assertEquals(
                "animals/cartoon/${animal.id}.png",
                animal.assetPathFor(DisplayMode.CARTOON)
            )
            assertEquals(
                "animals/realistic/${animal.id}.jpg",
                animal.assetPathFor(DisplayMode.REALISTIC)
            )
        }
    }

    @Test
    fun allBundledRealisticAndCartoonAssetsExist() {
        val assetsRoot = File("src/main/assets")
        assertTrue("Assets root missing at ${assetsRoot.absolutePath}", assetsRoot.exists())

        AnimalRepository.animals.forEach { animal ->
            val realisticFile = File(assetsRoot, animal.realisticAssetPath)
            val cartoonFile = File(assetsRoot, animal.cartoonAssetPath)
            assertTrue("Missing realistic image: ${realisticFile.path}", realisticFile.exists() && realisticFile.length() > 1000)
            assertTrue("Missing cartoon image: ${cartoonFile.path}", cartoonFile.exists() && cartoonFile.length() > 1000)
            for (file in listOf(realisticFile, cartoonFile)) {
                assertTrue("Cannot decode ${file.path}", ImageIO.read(file) != null)
            }
            animal.soundAssetPath?.let { soundPath ->
                val soundFile = File(assetsRoot, soundPath)
                assertTrue("Missing sound file: ${soundFile.path}", soundFile.exists() && soundFile.length() > 4000)
            }
        }
        val soundCount = AnimalRepository.animals.count { it.soundAssetPath != null }
        assertTrue("Expected at least 20 animals with sounds, got $soundCount", soundCount >= 20)
    }

    @Test
    fun everyFilterCategoryContainsAnimals() {
        AnimalCategory.entries.forEach { category ->
            val list = AnimalRepository.animalsFor(category)
            assertTrue("Category ${category.label} should not be empty", list.isNotEmpty())
        }
        val allAnimals = AnimalRepository.animalsFor(AnimalCategory.ALL)
        val dinosaurs = AnimalRepository.animalsFor(AnimalCategory.DINOSAURS)
        val vehicles = AnimalRepository.animalsFor(AnimalCategory.VEHICLES)
        val fruits = AnimalRepository.animalsFor(AnimalCategory.FRUITS)
        val vegetables = AnimalRepository.animalsFor(AnimalCategory.VEGETABLES)
        val dailyItems = AnimalRepository.animalsFor(AnimalCategory.DAILY_ITEMS)
        val natureSpace = AnimalRepository.animalsFor(AnimalCategory.NATURE_SPACE)
        assertTrue("Expected at least 50 animals in 全部动物", allAnimals.size >= 50)
        assertTrue("Expected at least 10 dinosaurs in 恐龙世界", dinosaurs.size >= 10)
        assertTrue("Expected at least 23 vehicles in 各种车辆", vehicles.size >= 23)
        assertTrue("Expected at least 15 fruits in 常见水果", fruits.size >= 15)
        assertTrue("Expected at least 15 vegetables in 常见蔬菜", vegetables.size >= 15)
        assertTrue("Expected at least 12 daily items in 日常用品", dailyItems.size >= 12)
        assertTrue("Expected at least 12 nature/space in 自然与宇宙", natureSpace.size >= 12)
        assertEquals(
            AnimalRepository.animals.size,
            allAnimals.size + dinosaurs.size + vehicles.size + fruits.size + vegetables.size + dailyItems.size + natureSpace.size
        )
    }
}
