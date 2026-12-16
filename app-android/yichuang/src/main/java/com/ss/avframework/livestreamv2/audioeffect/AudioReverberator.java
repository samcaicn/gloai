package com.ss.avframework.livestreamv2.audioeffect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AudioReverberator {
    private long a;
    private long b;

    private native long deleteInstance(long j);

    private native long deleteStereoWiden(long j);

    private static native void init(String str);

    private static native long newInstance(int i, int i2, String str);

    private static native long newStereoWiden(int i, int i2);

    private native int process(long j, long j2, float[] fArr, float[] fArr2, int i, int i2);

    static {
        System.loadLibrary("audioeffect");
        init(AudioReverberator.class.getCanonicalName().replaceAll("\\.", "/"));
    }

    public void finalize() throws Throwable {
        if (this.a == 0 && this.b == 0) {
            return;
        }
        a();
    }

    public synchronized void a() {
        this.a = 0L;
        deleteInstance(0L);
        this.b = 0L;
        deleteStereoWiden(0L);
    }
}
