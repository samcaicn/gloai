package com.cdv.io;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvMediaEncodecCallback {
    private static final String TAG = "NvMediaEncodecCallback";
    private HandlerThread mCallbackThread = null;
    private long m_contextInterface;

    public NvMediaEncodecCallback(long j) {
        this.m_contextInterface = 0L;
        this.m_contextInterface = j;
    }

    private void closeCallbackThread() {
        HandlerThread handlerThread = this.mCallbackThread;
        if (handlerThread != null && Build.VERSION.SDK_INT >= 21) {
            if (handlerThread.isAlive()) {
                this.mCallbackThread.quitSafely();
            }
            try {
                this.mCallbackThread.join();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            this.mCallbackThread = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnError(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnOutputBufferAvailable(long j, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnOutputFormatChanged(long j, MediaFormat mediaFormat);

    public void cleanUp() {
        closeCallbackThread();
    }

    public boolean setCallbackToCodec(MediaCodec mediaCodec) {
        String str;
        if (mediaCodec == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        if (this.mCallbackThread == null) {
            HandlerThread handlerThread = new HandlerThread("callback handler");
            this.mCallbackThread = handlerThread;
            if (handlerThread == null) {
                str = "Failed to create background handler thread!";
                Log.e(TAG, str);
                return false;
            }
            handlerThread.start();
        }
        Looper looper = this.mCallbackThread.getLooper();
        if (looper != null) {
            mediaCodec.setCallback(new MediaCodec.Callback() { // from class: com.cdv.io.NvMediaEncodecCallback.1
                @Override // android.media.MediaCodec.Callback
                public void onError(MediaCodec mediaCodec2, MediaCodec.CodecException codecException) {
                    if (NvMediaEncodecCallback.this.m_contextInterface == 0) {
                        return;
                    }
                    int errorCode = codecException != null ? codecException.getErrorCode() : -1;
                    Log.d(NvMediaEncodecCallback.TAG, "onErrorCode:" + errorCode);
                    NvMediaEncodecCallback.nativeOnError(NvMediaEncodecCallback.this.m_contextInterface, errorCode);
                }

                @Override // android.media.MediaCodec.Callback
                public void onInputBufferAvailable(MediaCodec mediaCodec2, int i) {
                    Log.d(NvMediaEncodecCallback.TAG, "onInputBufferAvailable");
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputBufferAvailable(MediaCodec mediaCodec2, int i, MediaCodec.BufferInfo bufferInfo) {
                    if (NvMediaEncodecCallback.this.m_contextInterface == 0 || bufferInfo == null) {
                        return;
                    }
                    try {
                        NvMediaEncodecCallback.nativeOnOutputBufferAvailable(NvMediaEncodecCallback.this.m_contextInterface, mediaCodec2.getOutputBuffer(i), bufferInfo);
                        mediaCodec2.releaseOutputBuffer(i, false);
                    } catch (Exception e2) {
                        Log.e(NvMediaEncodecCallback.TAG, "MediaCodec.releaseOutputBuffer failed!");
                        e2.printStackTrace();
                    }
                }

                @Override // android.media.MediaCodec.Callback
                public void onOutputFormatChanged(MediaCodec mediaCodec2, MediaFormat mediaFormat) {
                    if (NvMediaEncodecCallback.this.m_contextInterface == 0) {
                        return;
                    }
                    Log.d(NvMediaEncodecCallback.TAG, "onOutputFormatChanged");
                    NvMediaEncodecCallback.nativeOnOutputFormatChanged(NvMediaEncodecCallback.this.m_contextInterface, mediaFormat);
                }
            }, new Handler(looper));
            return true;
        }
        closeCallbackThread();
        str = "Failed to getLooper of the background thread!";
        Log.e(TAG, str);
        return false;
    }
}
