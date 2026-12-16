package com.ss.avframework.buffer;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NV21Buffer implements VideoFrame.Buffer {
    private final int a;
    private final int b;
    private final Runnable c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f435d;

    /* renamed from: e, reason: collision with root package name */
    private int f436e;

    /* renamed from: f, reason: collision with root package name */
    private long f437f;

    private static native void nativeCropAndScale(int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr, int i7, int i8, ByteBuffer byteBuffer, int i9, ByteBuffer byteBuffer2, int i10, ByteBuffer byteBuffer3, int i11);

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int a() {
        return this.a;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int b() {
        return this.b;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void f() {
        Runnable runnable;
        synchronized (this.f435d) {
            int i = this.f436e - 1;
            this.f436e = i;
            if (i == 0 && (runnable = this.c) != null) {
                runnable.run();
            }
        }
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public long g() {
        return this.f437f;
    }
}
