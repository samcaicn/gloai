package com.k2fsa.sherpa.onnx;

import kotlin.jvm.functions.Function1;
import l.h;
import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineStream.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineStream {
    public static final Companion Companion = new Companion(null);
    private long ptr;

    /* compiled from: OnlineStream.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(d dVar) {
            this();
        }
    }

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public OnlineStream() {
        this(0L, 1, null);
    }

    public OnlineStream(long j2) {
        this.ptr = j2;
    }

    public /* synthetic */ OnlineStream(long j2, int i2, d dVar) {
        this((i2 & 1) != 0 ? 0L : j2);
    }

    private final native void acceptWaveform(long j2, float[] fArr, int i2);

    private final native void delete(long j2);

    private final native void inputFinished(long j2);

    public final void acceptWaveform(float[] fArr, int i2) {
        glide.e(fArr, "samples");
        acceptWaveform(this.ptr, fArr, i2);
    }

    public final void finalize() {
        long j2 = this.ptr;
        if (j2 != 0) {
            delete(j2);
            this.ptr = 0L;
        }
    }

    public final long getPtr() {
        return this.ptr;
    }

    public final void inputFinished() {
        inputFinished(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final void setPtr(long j2) {
        this.ptr = j2;
    }

    public final void use(Function1<? super OnlineStream, h> function1) {
        glide.e(function1, "block");
        try {
            function1.invoke(this);
        } finally {
            release();
        }
    }
}
