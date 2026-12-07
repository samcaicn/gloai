package com.tuptup.speech.ui

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.hardware.Camera
import android.media.AudioManager
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.util.Log
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.widget.VideoView
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import java.io.File
import java.io.FileOutputStream

private const val TAG = "StudioMedia"

/** 素材持久目录：相册选中后复制进来，避免 content:// 临时授权在重启后失效 */
fun studioAssetsDir(ctx: Context): File = File(ctx.filesDir, "studio_assets").apply { mkdirs() }

/** 把 content:// URI 复制进 filesDir/studio_assets，返回绝对路径。失败返回 null。 */
fun copyUriToStudio(ctx: Context, uri: Uri, prefix: String = "asset"): String? = runCatching {
    val ext = when {
        uri.toString().contains("video") -> ".mp4"
        uri.toString().contains("audio") -> ".mp3"
        else -> ".jpg"
    }
    val dest = File(studioAssetsDir(ctx), "${prefix}_${System.currentTimeMillis()}$ext")
    ctx.contentResolver.openInputStream(uri)?.use { input ->
        FileOutputStream(dest).use { out -> input.copyTo(out, 64 * 1024) }
    } ?: return@runCatching null
    if (dest.length() <= 0L) { dest.delete(); return@runCatching null }
    dest.absolutePath
}.getOrElse {
    Log.w(TAG, "copyUriToStudio failed: ${it.message}")
    null
}

/** 读取本地图片：gif 取首帧，超长图按屏幕上限采样避免 OOM */
@Composable
fun StudioImage(path: String, modifier: Modifier, contentScale: ContentScale = ContentScale.Crop) {
    val ctx = LocalContext.current
    val bitmap = remember(path) {
        if (path.isBlank()) null else runCatching {
            val f = File(path)
            if (!f.exists()) null
            else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                ImageDecoder.decodeBitmap(ImageDecoder.createSource(f)) { decoder, _, _ ->
                    decoder.isMutableRequired = false
                    decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                }
            } else BitmapFactory.decodeFile(path)
        }.getOrNull()
    }
    if (bitmap != null) {
        Image(bitmap.asImageBitmap(), contentDescription = null, modifier = modifier, contentScale = contentScale)
    } else {
        Box(modifier, contentAlignment = Alignment.Center) { androidx.compose.material3.Text("图片加载失败", color = androidx.compose.ui.graphics.Color.White) }
    }
}

/** 相机图层：android.hardware.Camera 直接预览（不引入 CameraX，CI 无新依赖） */
@SuppressLint("MissingPermission")
@Composable
fun StudioCameraPreview(modifier: Modifier) {
    val ctx = LocalContext.current
    AndroidView(
        modifier = modifier,
        factory = { c ->
            SurfaceView(c).apply {
                holder.addCallback(object : SurfaceHolder.Callback {
                    private var cam: Camera? = null
                    override fun surfaceCreated(holder: SurfaceHolder) {
                        try {
                            cam = Camera.open(0).apply {
                                setDisplayOrientation(90)
                                setParameters(parameters.apply {
                                    supportedPreviewSizes?.maxByOrNull { it.width * it.height }
                                        ?.let { setPreviewSize(it.width, it.height) }
                                })
                                setPreviewDisplay(holder)
                                startPreview()
                            }
                        } catch (e: Exception) { Log.w(TAG, "camera preview failed: ${e.message}") }
                    }
                    override fun surfaceChanged(h: SurfaceHolder, f: Int, w: Int, ht: Int) {
                        cam?.let { runCatching { it.stopPreview(); it.setPreviewDisplay(h); it.startPreview() } }
                    }
                    override fun surfaceDestroyed(h: SurfaceHolder) {
                        cam?.let { runCatching { it.stopPreview(); it.release() } }
                        cam = null
                    }
                })
            }
        }
    )
}

/** 视频图层：本地视频循环播放，配合静音（背景音乐走独立通道，不抢声） */
@Composable
fun StudioVideo(path: String, modifier: Modifier) {
    AndroidView(
        modifier = modifier,
        factory = { c ->
            VideoView(c).apply {
                if (path.isNotBlank() && File(path).exists()) {
                    setVideoPath(path)
                    setOnPreparedListener { mp ->
                        mp.setVolume(0f, 0f)   // 画面素材静音，播讲走 TTS 主通道
                        mp.isLooping = true
                        start()
                    }
                }
            }
        },
        update = { v ->
            if (path.isNotBlank() && File(path).exists() && !v.isPlaying) {
                v.setVideoPath(path)
                v.setOnPreparedListener { mp -> mp.setVolume(0f, 0f); mp.isLooping = true; v.start() }
            }
        }
    )
}

/** 背景音乐：独立 MediaPlayer，循环播放，音量 0..100；与 TTS 并行不抢占播讲通道 */
class StudioMusicPlayer {
    private var player: MediaPlayer? = null
    var playingPath: String = ""
        private set

    fun play(ctx: Context, path: String, volume: Int) {
        if (path.isBlank() || !File(path).exists()) return
        stop()
        try {
            player = MediaPlayer().apply {
                setDataSource(path)
                setAudioStreamType(AudioManager.STREAM_MUSIC)
                isLooping = true
                setVolume(volume / 100f, volume / 100f)
                prepare()
                start()
            }
            playingPath = path
        } catch (e: Exception) { Log.w(TAG, "music play failed: ${e.message}"); stop() }
    }

    fun setVolume(volume: Int) = runCatching { player?.setVolume(volume / 100f, volume / 100f) }

    fun stop() {
        runCatching { player?.stop(); player?.release() }
        player = null; playingPath = ""
    }
}

/** Compose 侧持有播放器：页面退出即释放，避免后台 lingering 音频 */
@Composable
fun rememberStudioMusicPlayer(): StudioMusicPlayer {
    val ctx = LocalContext.current
    val p = remember { StudioMusicPlayer() }
    DisposableEffect(Unit) { onDispose { p.stop() } }
    return p
}

/** 贴片库工具：生成渐变背景 PNG 存到 studio_assets，返回绝对路径 */
object StudioMediaHelper {
    fun saveGradientPatch(ctx: Context, colors: IntArray, name: String): String? = runCatching {
        val dir = java.io.File(ctx.filesDir, "studio_assets").apply { mkdirs() }
        val f = java.io.File(dir, name)
        val bmp = android.graphics.Bitmap.createBitmap(720, 1280, android.graphics.Bitmap.Config.ARGB_8888)
        val cv = android.graphics.Canvas(bmp)
        cv.drawRect(0f, 0f, 720f, 1280f, android.graphics.Paint().apply {
            shader = android.graphics.LinearGradient(
                0f, 0f, 0f, 1280f,
                colors[0], colors[1], android.graphics.Shader.TileMode.CLAMP)
        })
        f.outputStream().use { bmp.compress(android.graphics.Bitmap.CompressFormat.PNG, 90, it) }
        bmp.recycle()
        f.absolutePath
    }.getOrNull()
}
