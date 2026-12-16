package com.ss.avframework.engine;

import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import java.nio.Buffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class Receiver extends NativeObject {
    private native void nativeCloseStream();

    private native long nativeGetCurrentPos(boolean z, long j);

    private native TEBundle nativeGetOption();

    private native int nativeGetStreamInfo(TEBundle tEBundle);

    public static native int nativeMixer(Buffer buffer, Buffer buffer2, float f2, float f3, int i, int i2, boolean z);

    private native int nativeOpenStream(String str);

    private native int nativeOpenStreamWithFd(int i);

    private native int nativeSeek(long j, boolean z, long j2);

    private native void nativeSetOption(TEBundle tEBundle);

    public void b() {
        nativeCloseStream();
    }
}
