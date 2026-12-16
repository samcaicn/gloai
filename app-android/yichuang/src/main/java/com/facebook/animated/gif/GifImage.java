package com.facebook.animated.gif;

import com.facebook.common.internal.h;
import com.facebook.imagepipeline.a.a.b;
import com.facebook.imagepipeline.a.a.c;
import com.facebook.imageutils.b;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GifImage implements c, com.facebook.imagepipeline.a.b.c {
    private static volatile boolean a;
    private long mNativeContext;

    private static native GifImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer);

    private static native GifImage nativeCreateFromNativeMemory(long j, int i);

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDuration();

    private native GifFrame nativeGetFrame(int i);

    private native int nativeGetFrameCount();

    private native int[] nativeGetFrameDurations();

    private native int nativeGetHeight();

    private native int nativeGetLoopCount();

    private native int nativeGetSizeInBytes();

    private native int nativeGetWidth();

    @Override // com.facebook.imagepipeline.a.a.c
    public boolean f() {
        return false;
    }

    private static synchronized void h() {
        synchronized (GifImage.class) {
            if (!a) {
                a = true;
                b.a("gifimage");
            }
        }
    }

    public static GifImage a(ByteBuffer byteBuffer) {
        h();
        byteBuffer.rewind();
        return nativeCreateFromDirectByteBuffer(byteBuffer);
    }

    public static GifImage a(long j, int i) {
        h();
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

    public GifImage() {
    }

    GifImage(long j) {
        this.mNativeContext = j;
    }

    public void finalize() {
        nativeFinalize();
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
        int nativeGetLoopCount = nativeGetLoopCount();
        if (nativeGetLoopCount == -1) {
            return 1;
        }
        if (nativeGetLoopCount != 0) {
            return nativeGetLoopCount + 1;
        }
        return 0;
    }

    @Override // com.facebook.imagepipeline.a.a.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GifFrame c(int i) {
        return nativeGetFrame(i);
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public int g() {
        return nativeGetSizeInBytes();
    }

    @Override // com.facebook.imagepipeline.a.a.c
    public com.facebook.imagepipeline.a.a.b b(int i) {
        GifFrame c = c(i);
        try {
            return new com.facebook.imagepipeline.a.a.b(i, c.d(), c.e(), c.b(), c.c(), b.a.BLEND_WITH_PREVIOUS, d(c.f()));
        } finally {
            c.a();
        }
    }

    private static b.EnumC0127b d(int i) {
        if (i == 0) {
            return b.EnumC0127b.DISPOSE_DO_NOT;
        }
        if (i == 1) {
            return b.EnumC0127b.DISPOSE_DO_NOT;
        }
        if (i == 2) {
            return b.EnumC0127b.DISPOSE_TO_BACKGROUND;
        }
        if (i == 3) {
            return b.EnumC0127b.DISPOSE_TO_PREVIOUS;
        }
        return b.EnumC0127b.DISPOSE_DO_NOT;
    }
}
