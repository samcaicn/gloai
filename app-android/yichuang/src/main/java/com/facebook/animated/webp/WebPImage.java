package com.facebook.animated.webp;

import com.facebook.common.internal.h;
import com.facebook.imagepipeline.a.a.b;
import com.facebook.imagepipeline.a.a.c;
import com.facebook.imagepipeline.nativecode.d;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebPImage implements c, com.facebook.imagepipeline.a.b.c {
    private long mNativeContext;

    private static native WebPImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer);

    private static native WebPImage nativeCreateFromNativeMemory(long j, int i);

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDuration();

    private native WebPFrame nativeGetFrame(int i);

    private native int nativeGetFrameCount();

    private native int[] nativeGetFrameDurations();

    private native int nativeGetHeight();

    private native int nativeGetLoopCount();

    private native int nativeGetSizeInBytes();

    private native int nativeGetWidth();

    @Override // com.facebook.imagepipeline.a.a.c
    public boolean f() {
        return true;
    }

    public WebPImage() {
    }

    WebPImage(long j) {
        this.mNativeContext = j;
    }

    public void finalize() {
        nativeFinalize();
    }

    public static WebPImage a(ByteBuffer byteBuffer) {
        d.a();
        byteBuffer.rewind();
        return nativeCreateFromDirectByteBuffer(byteBuffer);
    }

    public static WebPImage a(long j, int i) {
        d.a();
        h.a(j != 0);
        return nativeCreateFromNativeMemory(j, i);
    }

    @Override // com.facebook.imagepipeline.a.b.c
    public c b(long j, int i) {
        return a(j, i);
    }

    @Override // com.facebook.imagepipeline.a.b.c
    public c b(ByteBuffer byteBuffer) {
        return a(byteBuffer);
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public int a() {
        return nativeGetWidth();
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public int b() {
        return nativeGetHeight();
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public int c() {
        return nativeGetFrameCount();
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public int[] d() {
        return nativeGetFrameDurations();
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public int e() {
        return nativeGetLoopCount();
    }

    @Override // com.facebook.imagepipeline.a.a.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public WebPFrame c(int i) {
        return nativeGetFrame(i);
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public int g() {
        return nativeGetSizeInBytes();
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public b b(int i) {
        WebPFrame c = c(i);
        try {
            return new b(i, c.d(), c.e(), c.b(), c.c(), c.g() ? b.a.BLEND_WITH_PREVIOUS : b.a.NO_BLEND, c.f() ? b.EnumC0127b.DISPOSE_TO_BACKGROUND : b.EnumC0127b.DISPOSE_DO_NOT);
        } finally {
            c.a();
        }
    }
}
