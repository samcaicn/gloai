package com.tuptup.speech.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * 直播场景（背景）条目。来源两态：
 * - builtin：素材随 APK 内置在 assets/scenes/v/<id>.mp4（离线可用）
 * - 远程：素材放在 R2 边缘，按需下载并缓存到 filesDir/scenes_cache/<id>.mp4
 */
data class SceneItem(
    val id: Int,
    val name: String,
    val group: String,          // default / experience
    val builtin: Boolean = false,
    val bgType: Int = 2,        // 1=图片 2=视频
    val ktMode: Int = 0,        // 抠像模式（0 无）
    val thumb: String = "",     // 缩略图 URL（R2）
    val video: String? = null,  // 远程背景视频 URL（R2）
    val asset: String? = null   // 内置素材相对 assets 的路径
)

data class SceneGroup(val id: String, val name: String, val sceneIds: List<Int>)

data class SceneCatalogData(val groups: List<SceneGroup>, val scenes: List<SceneItem>) {
    fun byId(id: Int): SceneItem? = scenes.firstOrNull { it.id == id }
    fun ofGroup(groupId: String): List<SceneItem> =
        scenes.filter { it.group == groupId }
}

/**
 * 场景目录：复刻易创相机「场景组」。
 * 索引内置在 assets/scenes/index.json（与 R2 上的 scenes/index.json 同源），
 * 内置 2 个小体积场景，其余经 R2 边缘分发。
 */
object SceneCatalog {
    const val INDEX_URL = "https://zhibo.tuptup.top/scenes/index.json"

    private val http = OkHttpClient()

    fun parse(text: String): SceneCatalogData {
        val root = JSONObject(text)
        val groups = mutableListOf<SceneGroup>()
        val gArr = root.optJSONArray("groups") ?: JSONArray()
        for (i in 0 until gArr.length()) {
            val g = gArr.getJSONObject(i)
            val ids = mutableListOf<Int>()
            val a = g.optJSONArray("scenes") ?: JSONArray()
            for (j in 0 until a.length()) ids.add(a.getInt(j))
            groups.add(SceneGroup(g.optString("id"), g.optString("name"), ids))
        }
        val scenes = mutableListOf<SceneItem>()
        val sArr = root.optJSONArray("scenes") ?: JSONArray()
        for (i in 0 until sArr.length()) {
            val s = sArr.getJSONObject(i)
            scenes.add(
                SceneItem(
                    id = s.getInt("id"),
                    name = s.optString("name"),
                    group = s.optString("group"),
                    builtin = s.optBoolean("builtin", false),
                    bgType = s.optInt("bgType", 2),
                    ktMode = s.optInt("ktMode", 0),
                    thumb = s.optString("thumb"),
                    video = if (s.isNull("video")) null else s.optString("video"),
                    asset = if (s.isNull("asset")) null else s.optString("asset")
                )
            )
        }
        return SceneCatalogData(groups, scenes)
    }

    /** 内置索引优先（离线可用），失败回退联网拉取最新索引 */
    fun load(ctx: Context): SceneCatalogData {
        val assetText = runCatching {
            ctx.assets.open("scenes/index.json").bufferedReader().use { it.readText() }
        }.getOrNull()
        if (!assetText.isNullOrBlank()) return parse(assetText)

        val remote = runCatching {
            http.newCall(Request.Builder().url(INDEX_URL).build()).execute().use { r ->
                if (r.isSuccessful) r.body?.string() else null
            }
        }.getOrNull()
        return parse(remote ?: "{}")
    }

    fun cacheDir(ctx: Context): File = File(ctx.filesDir, "scenes_cache").apply { mkdirs() }

    fun localVideo(ctx: Context, id: Int): File = File(cacheDir(ctx), "$id.mp4")

    /**
     * 取背景视频本地路径：内置素材先落地到缓存；远程素材按需下载并缓存。
     * 失败返回 null（调用方显示占位）。
     */
    suspend fun resolveVideo(ctx: Context, item: SceneItem): File? = withContext(Dispatchers.IO) {
        val dst = localVideo(ctx, item.id)
        if (dst.exists() && dst.length() > 1024) return@withContext dst
        runCatching {
            if (item.builtin && !item.asset.isNullOrBlank()) {
                ctx.assets.open(item.asset).use { input ->
                    dst.outputStream().use { out -> input.copyTo(out, 64 * 1024) }
                }
            } else {
                val url = item.video ?: return@withContext null
                http.newCall(Request.Builder().url(url).build()).execute().use { r ->
                    if (!r.isSuccessful) return@withContext null
                    val body = r.body ?: return@withContext null
                    dst.outputStream().use { out -> body.byteStream().copyTo(out, 64 * 1024) }
                }
            }
            if (dst.length() > 1024) dst else null
        }.getOrElse { null }
    }
}
