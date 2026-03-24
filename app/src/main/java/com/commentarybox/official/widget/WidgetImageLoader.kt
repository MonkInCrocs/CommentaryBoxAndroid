package com.commentarybox.official.widget

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request

object WidgetImageLoader {
    private val client = OkHttpClient()

    suspend fun loadBitmap(url: String?): Bitmap? = withContext(Dispatchers.IO) {
        if (url.isNullOrEmpty()) return@withContext null
        try {
            val request = Request.Builder().url(url).build()
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return@withContext null
                response.body?.byteStream()?.use {
                    BitmapFactory.decodeStream(it)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
