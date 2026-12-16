package com.ss.avframework.buffer;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class WrapperNativeTextureBuffer extends c implements VideoFrame.b {
    private long b;

    private native void nativeRelease(long j);

    private native void nativeRetain(long j);

    private native VideoFrame.I420Buffer nativeToI420(long j);

    @Override // com.ss.avframework.buffer.c, com.ss.avframework.buffer.VideoFrame.Buffer
    public synchronized void f() {
        nativeRelease(this.b);
    }
}
