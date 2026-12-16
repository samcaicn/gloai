package com.tencent.liteav.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import android.os.Process;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@JNINamespace("liteav::audio")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class SystemLoopbackRecorder {
    private static final String TAG = "SystemLoopbackRecorder";
    private static final Object mLock = new Object();
    private static final List<SystemLoopbackRecorder> sListeners = new LinkedList();
    private volatile long mNativeSystemLoopbackRecorder;

    @CalledByNative
    public SystemLoopbackRecorder(long j) {
        this.mNativeSystemLoopbackRecorder = j;
    }

    private static native void nativeSetMediaProjectionSession(long j, MediaProjection mediaProjection);

    public static void notifyMediaProjectionState(MediaProjection mediaProjection) {
        StringBuilder sb = new StringBuilder("Received MediaProjection state ");
        sb.append(mediaProjection != null);
        Log.i(TAG, sb.toString(), new Object[0]);
        synchronized (mLock) {
            Iterator<SystemLoopbackRecorder> it = sListeners.iterator();
            while (it.hasNext()) {
                it.next().setMediaProjectionSession(mediaProjection);
            }
        }
    }

    @CalledByNative
    public void registerMediaProjectionListener() {
        synchronized (mLock) {
            sListeners.add(this);
        }
    }

    public void setMediaProjectionSession(MediaProjection mediaProjection) {
        if (this.mNativeSystemLoopbackRecorder != 0) {
            nativeSetMediaProjectionSession(this.mNativeSystemLoopbackRecorder, mediaProjection);
        }
    }

    @CalledByNative
    public void unregisterMediaProjectionListener() {
        synchronized (mLock) {
            sListeners.remove(this);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class Recorder {
        private AudioRecord a;
        private AudioManager b;

        @CalledByNative("Recorder")
        public Recorder() {
            Context applicationContext = ContextUtils.getApplicationContext();
            ContextUtils.getApplicationContext();
            this.b = (AudioManager) applicationContext.getSystemService("audio");
        }

        @SuppressLint({"MissingPermission", "NewApi"})
        private static AudioRecord a(MediaProjection mediaProjection, int i, int i2, int i3) {
            AudioPlaybackCaptureConfiguration.Builder builder = new AudioPlaybackCaptureConfiguration.Builder(mediaProjection);
            builder.addMatchingUsage(1);
            builder.addMatchingUsage(14);
            AudioPlaybackCaptureConfiguration build = builder.build();
            if (build == null) {
                return null;
            }
            int i4 = i2 == 1 ? 16 : 12;
            AudioFormat build2 = new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(i4).build();
            int minBufferSize = AudioRecord.getMinBufferSize(i, i4, 2);
            AudioRecord audioRecord = null;
            for (int i5 = 1; i5 <= 2 && audioRecord == null; i5++) {
                int i6 = minBufferSize * i5;
                if (i6 >= i3 * 4 || i5 >= 2) {
                    audioRecord = new AudioRecord.Builder().setAudioFormat(build2).setBufferSizeInBytes(i6).setAudioPlaybackCaptureConfig(build).build();
                    if (audioRecord.getState() != 1) {
                        Log.e(SystemLoopbackRecorder.TAG, "Audio record state error", new Object[0]);
                        a(audioRecord);
                        audioRecord = null;
                    } else {
                        audioRecord.startRecording();
                        Log.i(SystemLoopbackRecorder.TAG, "Create audio record success", new Object[0]);
                    }
                }
            }
            return audioRecord;
        }

        @CalledByNative("Recorder")
        public int read(ByteBuffer byteBuffer, int i) {
            if (this.a == null) {
                return -1;
            }
            byteBuffer.position(0);
            int read = this.a.read(byteBuffer, i);
            if (read > 0) {
                return read;
            }
            Log.e(SystemLoopbackRecorder.TAG, "Read failed ".concat(String.valueOf(read)), new Object[0]);
            return -1;
        }

        @CalledByNative("Recorder")
        public int startRecording(MediaProjection mediaProjection, int i, int i2, int i3) {
            try {
                AudioManager audioManager = this.b;
                if (audioManager != null) {
                    audioManager.setAllowedCapturePolicy(3);
                }
            } catch (Throwable th) {
                Log.e(SystemLoopbackRecorder.TAG, "ForbidCaptureAudioFromCurrentApp error " + th.getMessage(), new Object[0]);
            }
            AudioManager audioManager2 = this.b;
            int mode = audioManager2 != null ? audioManager2.getMode() : 0;
            a(0);
            this.a = a(mediaProjection, i, i2, i3);
            a(mode);
            if (this.a == null) {
                return -1;
            }
            Process.setThreadPriority(-19);
            return 0;
        }

        @CalledByNative("Recorder")
        public void stopRecording() {
            a(this.a);
            this.a = null;
        }

        private static void a(AudioRecord audioRecord) {
            if (audioRecord == null) {
                return;
            }
            try {
                if (audioRecord.getRecordingState() == 3) {
                    audioRecord.stop();
                }
                audioRecord.release();
            } catch (Throwable th) {
                Log.e(SystemLoopbackRecorder.TAG, "Destroy AudioRecord failed." + th.getMessage(), new Object[0]);
            }
        }

        private void a(int i) {
            try {
                AudioManager audioManager = this.b;
                if (audioManager != null) {
                    audioManager.setMode(i);
                }
            } catch (Throwable th) {
                Log.e(SystemLoopbackRecorder.TAG, "Set audio mode exception " + th.getMessage(), new Object[0]);
            }
        }
    }
}
