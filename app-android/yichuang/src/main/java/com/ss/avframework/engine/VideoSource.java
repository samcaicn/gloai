package com.ss.avframework.engine;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class VideoSource extends a {
    private native VideoFrame.I420Buffer nativeGetBlackFrameBuffer(int i, int i2);

    public boolean a(StaticsReport staticsReport) {
        return false;
    }

    public native void nativeAdaptedOutputFormat(int i, int i2, int i3, boolean z);

    public native int nativeOnFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j);

    public void a(int i, int i2, int i3, boolean z) {
        nativeAdaptedOutputFormat(i, i2, i3, z);
    }
}
