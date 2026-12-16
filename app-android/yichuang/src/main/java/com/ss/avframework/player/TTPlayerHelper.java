package com.ss.avframework.player;

import com.ss.avframework.utils.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TTPlayerHelper {
    private static final String a = "TTPlayerHelper";

    private static native void nativeCloseAudio(long j, boolean z);

    private static native long nativeCreateTTAudioSink(Object obj, int i, int i2);

    private static native int nativeReadTTAudioBuffer(long j, ByteBuffer byteBuffer, int i, int i2, int i3);
}
