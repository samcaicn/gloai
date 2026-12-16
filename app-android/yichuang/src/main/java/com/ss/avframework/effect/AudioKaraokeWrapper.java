package com.ss.avframework.effect;

import com.ss.avframework.engine.NativeObject;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import java.nio.Buffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AudioKaraokeWrapper extends NativeObject {
    private static native long nativeCreate(int i, int i2, String str, String str2);

    private static native long nativeCreateWithLyricInfo(int i, int i2, String str, int[] iArr);

    private native void nativeGetScoreInfo(double[] dArr, long j);

    private native void nativeProcess(Buffer buffer, int i, int i2, long j);

    public native double[] nativeGetMidiDrawingData(int[] iArr);

    public native void nativeSeekLyricPos(double d2);

    public native void nativeSetSongScore(double d2);

    public native void nativeSetTranspose(int i);

    private AudioKaraokeWrapper() {
        AVLog.f("AudioKaraokeWrapper", "Ctor AudioKaraokeWrapper " + this);
    }
}
