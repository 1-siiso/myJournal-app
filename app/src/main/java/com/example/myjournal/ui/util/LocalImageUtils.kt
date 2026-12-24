package com.example.myjournal.ui.util

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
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
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

object LocalMediaStorage {

    /**
     * Copies a picked content:// URI into app-private storage so it stays accessible
     * across app restarts without temporary permission expiration.
     */
    fun copyUriToInternalStorage(context: Context, uri: Uri, folder: String = "media"): String? {
        return try {
            val targetDir = File(context.filesDir, folder).apply { mkdirs() }
            val ext = guessExtension(context, uri)
            val file = File(targetDir, "${UUID.randomUUID()}.$ext")
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(file).use { output ->
                    input.copyTo(output)
                }
            } ?: return null
            file.absolutePath
        } catch (_: Exception) {
            null
        }
    }

    private fun guessExtension(context: Context, uri: Uri): String {
        val name = getDisplayName(context, uri)
        if (name != null && name.contains('.')) {
            return name.substringAfterLast('.').lowercase().take(5)
        }
        val mime = context.contentResolver.getType(uri) ?: ""
        return when {
            mime.contains("png") -> "png"
            mime.contains("webp") -> "webp"
            mime.contains("jpeg") || mime.contains("jpg") -> "jpg"
            mime.contains("mp4") -> "mp4"
            mime.contains("m4a") -> "m4a"
            mime.contains("mp3") || mime.contains("mpeg") -> "mp3"
            mime.contains("wav") -> "wav"
            mime.contains("ogg") -> "ogg"
            else -> "dat"
        }
    }

    fun getDisplayName(context: Context, uri: Uri): String? {
        return try {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
                ?.use { cursor ->
                    if (cursor.moveToFirst()) cursor.getString(0) else null
                }
        } catch (_: Exception) {
            null
        }
    }

    fun loadBitmap(context: Context, pathOrUri: String, maxSizePx: Int = 640): ImageBitmap? {
        return try {
            val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            val file = File(pathOrUri)
            if (file.exists()) {
                BitmapFactory.decodeFile(file.absolutePath, options)
            } else {
                val uri = Uri.parse(pathOrUri)
                context.contentResolver.openInputStream(uri)?.use {
                    BitmapFactory.decodeStream(it, null, options)
                }
            }
            if (options.outWidth <= 0 || options.outHeight <= 0) return null

            var sampleSize = 1
            while (options.outWidth / sampleSize > maxSizePx || options.outHeight / sampleSize > maxSizePx) {
                sampleSize *= 2
            }

            val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
            val bitmap = if (file.exists()) {
                BitmapFactory.decodeFile(file.absolutePath, decodeOpts)
            } else {
                val uri = Uri.parse(pathOrUri)
                context.contentResolver.openInputStream(uri)?.use {
                    BitmapFactory.decodeStream(it, null, decodeOpts)
                }
            }
            bitmap?.asImageBitmap()
        } catch (_: Exception) {
            null
        }
    }
}

@Composable
fun rememberLocalImageBitmap(pathOrUri: String?, maxSizePx: Int = 640): ImageBitmap? {
    val context = LocalContext.current
    var bitmap by remember(pathOrUri) { mutableStateOf<ImageBitmap?>(null) }

    LaunchedEffect(pathOrUri) {
        bitmap = if (pathOrUri.isNullOrBlank()) {
            null
        } else {
            withContext(Dispatchers.IO) {
                LocalMediaStorage.loadBitmap(context, pathOrUri, maxSizePx)
            }
        }
    }

    return bitmap
}
