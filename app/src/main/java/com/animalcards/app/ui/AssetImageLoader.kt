package com.animalcards.app.ui

import android.content.Context
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object AssetImageCache {
    private val cache = LruCache<String, ImageBitmap>(24)

    fun get(path: String): ImageBitmap? = synchronized(cache) {
        cache.get(path)
    }

    suspend fun load(context: Context, path: String): ImageBitmap? {
        get(path)?.let { return it }
        return withContext(Dispatchers.IO) {
            runCatching {
                context.assets.open(path).use { stream ->
                    BitmapFactory.decodeStream(stream)?.asImageBitmap()
                }
            }.getOrNull()?.also { bitmap ->
                synchronized(cache) {
                    cache.put(path, bitmap)
                }
            }
        }
    }
}

@Composable
fun rememberAssetImage(assetPath: String): ImageBitmap? {
    val context = LocalContext.current
    var bitmap by remember(assetPath) { mutableStateOf(AssetImageCache.get(assetPath)) }

    LaunchedEffect(assetPath) {
        if (bitmap == null) {
            bitmap = AssetImageCache.load(context, assetPath)
        }
    }
    return bitmap
}
