package com.k2fsa.sherpa.onnx;

import kotlin.jvm.functions.Function1;
import l.h;
import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineStream.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineStream {
    public static final Companion Companion = new Companion(null);
    private long ptr;

    /* compiled from: OfflineStream.kt */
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

    public OfflineStream(long j) {
        this.ptr = j;
    }

    private final native void acceptWaveform(long j, float[] fArr, int i);

    private final native void delete(long j);

    public final void acceptWaveform(float[] fArr, int i) {
        f.e(fArr, "samples");
        acceptWaveform(this.ptr, fArr, i);
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final long getPtr() {
        return this.ptr;
    }

    public final void release() {
        finalize();
    }

    public final void setPtr(long j) {
        this.ptr = j;
    }

    public final void use(Function1<? super OfflineStream, h> function1) {
        f.e(function1, "block");
        try {
            function1.invoke(this);
        } finally {
            release();
        }
    }
}
