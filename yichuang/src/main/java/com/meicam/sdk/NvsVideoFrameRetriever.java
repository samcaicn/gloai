package com.meicam.sdk;

import android.graphics.Bitmap;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVideoFrameRetriever {
    public static final int CREATE_RETRIEVER_FLAG_PREFERENTIAL_EXPORT_HLG_RGB10A2_BITMAP = 2;
    public static final int CREATE_RETRIEVER_FLAG_PREFERENTIAL_USE_HARDWARE_READER = 1;
    private static final String TAG = "Meicam";
    public static final int VIDEO_FRAME_HEIGHT_GRADE_360 = 0;
    public static final int VIDEO_FRAME_HEIGHT_GRADE_480 = 1;
    public static final int VIDEO_FRAME_HEIGHT_GRADE_720 = 2;
    public long m_internalReader = 0;
    private String m_videoPath;

    public NvsVideoFrameRetriever(String str) {
        this.m_videoPath = str;
        nativeCreateVideoRetrieverReader(str, 0);
    }

    public NvsVideoFrameRetriever(String str, int i2) {
        this.m_videoPath = str;
        nativeCreateVideoRetrieverReader(str, i2);
    }

    private native void nativeCleanup(long j2);

    private native void nativeCreateVideoRetrieverReader(String str, int i2);

    private native Bitmap nativeGetFrameAtTime(long j2, long j3, int i2, int i3);

    private native void nativeSetFrameTimeTolerance(long j2, long j3);

    public void finalize() {
        release();
        super.finalize();
    }

    public Bitmap getFrameAtTime(long j2, int i2) {
        if (this.m_internalReader == 0) {
            return null;
        }
        if (NvsUtils.checkWebPathInMainThread(this.m_videoPath)) {
            Log.w(TAG, "Should not run getFrameAtTime with web url in the main thread.");
        }
        return nativeGetFrameAtTime(this.m_internalReader, j2, i2, 0);
    }

    public Bitmap getFrameAtTimeWithCustomVideoFrameHeight(long j2, int i2) {
        if (this.m_internalReader == 0 || i2 <= 0) {
            return null;
        }
        if (NvsUtils.checkWebPathInMainThread(this.m_videoPath)) {
            Log.w(TAG, "Should not run getFrameAtTimeWithCustomVideoFrameHeight with web url in the main thread.");
        }
        return nativeGetFrameAtTime(this.m_internalReader, j2, 0, i2);
    }

    public void release() {
        long j2 = this.m_internalReader;
        if (j2 != 0) {
            nativeCleanup(j2);
            this.m_internalReader = 0L;
        }
    }

    public void setFrameTimeTolerance(long j2) {
        long j3 = this.m_internalReader;
        if (j3 == 0) {
            return;
        }
        nativeSetFrameTimeTolerance(j3, j2);
    }
}
