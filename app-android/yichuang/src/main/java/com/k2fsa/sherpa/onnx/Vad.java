package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: Vad.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class Vad {
    public static final Companion Companion = new Companion(null);
    private VadModelConfig config;
    private long ptr;

    /* compiled from: Vad.kt */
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

    public Vad(AssetManager assetManager, VadModelConfig vadModelConfig) {
        f.e(vadModelConfig, "config");
        this.config = vadModelConfig;
        if (assetManager != null) {
            this.ptr = newFromAsset(assetManager, vadModelConfig);
        } else {
            this.ptr = newFromFile(vadModelConfig);
        }
    }

    private final native void acceptWaveform(long j, float[] fArr);

    private final native void clear(long j);

    private final native float compute(long j, float[] fArr);

    private final native void delete(long j);

    private final native boolean empty(long j);

    private final native void flush(long j);

    private final native Object[] front(long j);

    private final native boolean isSpeechDetected(long j);

    private final native long newFromAsset(AssetManager assetManager, VadModelConfig vadModelConfig);

    private final native long newFromFile(VadModelConfig vadModelConfig);

    private final native void pop(long j);

    private final native void reset(long j);

    public final void acceptWaveform(float[] fArr) {
        f.e(fArr, "samples");
        acceptWaveform(this.ptr, fArr);
    }

    public final void clear() {
        clear(this.ptr);
    }

    public final float compute(float[] fArr) {
        f.e(fArr, "samples");
        return compute(this.ptr, fArr);
    }

    public final boolean empty() {
        return empty(this.ptr);
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final void flush() {
        flush(this.ptr);
    }

    public final SpeechSegment front() {
        Object[] front = front(this.ptr);
        Object obj = front[0];
        f.d(obj, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) obj).intValue();
        Object obj2 = front[1];
        f.d(obj2, "null cannot be cast to non-null type kotlin.FloatArray");
        return new SpeechSegment(intValue, (float[]) obj2);
    }

    public final VadModelConfig getConfig() {
        return this.config;
    }

    public final boolean isSpeechDetected() {
        return isSpeechDetected(this.ptr);
    }

    public final void pop() {
        pop(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final void reset() {
        reset(this.ptr);
    }

    public final void setConfig(VadModelConfig vadModelConfig) {
        f.e(vadModelConfig, "<set-?>");
        this.config = vadModelConfig;
    }

    public /* synthetic */ Vad(AssetManager assetManager, VadModelConfig vadModelConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, vadModelConfig);
    }
}
