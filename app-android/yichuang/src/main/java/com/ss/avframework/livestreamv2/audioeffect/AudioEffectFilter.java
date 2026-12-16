package com.ss.avframework.livestreamv2.audioeffect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AudioEffectFilter {
    private long a;

    private native long deleteInstance(long j);

    private static native void init(String str);

    private static native long newInstance(int i, int i2, int i3);

    private static native long newInstance2(int i, int i2, String str);

    private native int runImpl(long j, float[][] fArr, float[][] fArr2, int i);

    static {
        System.loadLibrary("audioeffect");
        init(AudioEffectFilter.class.getCanonicalName().replaceAll("\\.", "/"));
    }

    public void finalize() throws Throwable {
        if (this.a != 0) {
            a();
        }
    }

    public synchronized void a() {
        this.a = 0L;
        deleteInstance(0L);
    }
}
