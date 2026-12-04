package com.tuptup.speech.audio

import android.Manifest
import android.content.pm.PackageManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.util.Log
import androidx.core.content.ContextCompat
import com.tuptup.speech.data.Settings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 麦克风 PCM 采集：16kHz / 16bit / 单声道（火山 ASR 要求）。
 * 两种模式：
 * - push：长按说话，调用方在按下/松开时 start()/stop()
 * - continuous：持续监听，按固定时长切片回调
 */
class MicCapture(private val settings: Settings) {
    companion object {
        private const val TAG = "MicCapture"
        private const val SAMPLE_RATE = 16000
        private const val CHANNEL = AudioFormat.CHANNEL_IN_MONO
        private const val FORMAT = AudioFormat.ENCODING_PCM_16BIT
    }

    private val recording = AtomicBoolean(false)
    private var audioRecord: AudioRecord? = null
    private var readerThread: Thread? = null

    val isRecording: Boolean get() = recording.get()

    fun hasPermission(context: android.content.Context): Boolean =
        ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED

    /** 开始采集，每段 200ms 回调一次（6400 字节）。 */
    fun start(onChunk: (ByteArray) -> Unit): String? {
        if (recording.getAndSet(true)) return "已在录音中"
        val minBuf = AudioRecord.getMinBufferSize(SAMPLE_RATE, CHANNEL, FORMAT)
        if (minBuf <= 0) { recording.set(false); return "设备不支持麦克风" }
        val rec = try {
            AudioRecord(MediaRecorder.AudioSource.MIC, SAMPLE_RATE, CHANNEL, FORMAT, minBuf * 2)
        } catch (e: Exception) {
            recording.set(false)
            return "麦克风打开失败：${e.message?.take(40)}"
        }
        if (rec.state != AudioRecord.STATE_INITIALIZED) {
            rec.release(); recording.set(false)
            return "麦克风初始化失败（可能被其他应用占用）"
        }
        audioRecord = rec
        rec.startRecording()
        val chunkSize = SAMPLE_RATE / 5 * 2 // 200ms = 6400 bytes
        readerThread = Thread {
            val buf = ByteArray(chunkSize)
            try {
                while (recording.get() && rec.recordingState == AudioRecord.RECORDSTATE_RECORDING) {
                    val n = rec.read(buf, 0, buf.size)
                    if (n > 0) {
                        onChunk(buf.copyOf(n))
                    }
                }
            } catch (e: Exception) {
                Log.w(TAG, "read failed: ${e.message}")
            } finally {
                Log.d(TAG, "reader thread stopped")
            }
        }.also { it.isDaemon = true; it.start() }
        Log.d(TAG, "started: buf=$minBuf chunk=$chunkSize")
        return null
    }

    /** 停止采集，返回是否已停止 */
    fun stop(): Boolean {
        if (!recording.getAndSet(false)) return false
        try {
            audioRecord?.stop()
            audioRecord?.release()
        } catch (e: Exception) {
            Log.w(TAG, "stop failed: ${e.message}")
        }
        audioRecord = null
        readerThread = null
        Log.d(TAG, "stopped")
        return true
    }

    /** 采集固定时长并返回完整 PCM（用于「长按说话」松开后一次性识别）。 */
    suspend fun recordOnce(durationMs: Long = 3000): Pair<ByteArray?, String?> = withContext(Dispatchers.IO) {
        val chunks = mutableListOf<ByteArray>()
        val err = start { chunks.add(it) }
        if (err != null) return@withContext Pair(null, err)
        try {
            Thread.sleep(durationMs)
        } finally {
            stop()
        }
        val total = chunks.sumOf { it.size }
        if (total == 0) return@withContext Pair(null, "没采集到声音")
        val pcm = ByteArray(total)
        var pos = 0
        chunks.forEach { System.arraycopy(it, 0, pcm, pos, it.size); pos += it.size }
        Pair(pcm, null)
    }
}
