package com.meicam.sdk;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVideoKeyFrameRetriever {
    public long m_internalObject = 0;
    public int m_videoFrameHeight;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class KeyFrame {
        public Bitmap bitmap;
        public long timestamp;
    }

    public NvsVideoKeyFrameRetriever(String str, int i2, boolean z) {
        nativeCreateVideoRetrieverReader(str, z);
        this.m_videoFrameHeight = i2;
    }

    private native void nativeCleanup(long j2);

    private native void nativeCreateVideoRetrieverReader(String str, boolean z);

    private native KeyFrame nativeGetNextKeyFrame(long j2, int i2);

    private native void nativeStartGettingKeyFrame(long j2, long j3);

    public void finalize() {
        long j2 = this.m_internalObject;
        if (j2 != 0) {
            nativeCleanup(j2);
            this.m_internalObject = 0L;
        }
        super.finalize();
    }

    public KeyFrame getNextKeyFrame() {
        long j2 = this.m_internalObject;
        if (j2 == 0) {
            return null;
        }
        return nativeGetNextKeyFrame(j2, this.m_videoFrameHeight);
    }

    public void release() {
        long j2 = this.m_internalObject;
        if (j2 != 0) {
            nativeCleanup(j2);
            this.m_internalObject = 0L;
        }
    }

    public void startGettingKeyFrame(long j2) {
        nativeStartGettingKeyFrame(this.m_internalObject, j2);
    }
}
