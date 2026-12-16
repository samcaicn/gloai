package com.ss.bytertc.engine;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativePositionAudioRender {
    private long a;
    private Object b;

    private native void nativeEnableAudioSpatialRender(long j, boolean z);

    private native int nativeUpdatePosition(long j, int i, int i2, int i3);

    private native int nativeUpdateSelfOrientation(long j, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10);

    public void a() {
        synchronized (this.b) {
            this.a = 0L;
        }
    }
}
