package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import kotlin.jvm.functions.Function1;
import l.m.b.d;
import l.m.b.f;

/* compiled from: Tts.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineTts {
    public static final Companion Companion = new Companion(null);
    private OfflineTtsConfig config;
    private long ptr;

    /* compiled from: Tts.kt */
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

    public OfflineTts(AssetManager assetManager, OfflineTtsConfig offlineTtsConfig) {
        long newFromFile;
        f.e(offlineTtsConfig, "config");
        this.config = offlineTtsConfig;
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, offlineTtsConfig);
        } else {
            newFromFile = newFromFile(offlineTtsConfig);
        }
        this.ptr = newFromFile;
    }

    public static /* synthetic */ void allocate$default(OfflineTts offlineTts, AssetManager assetManager, int i, Object obj) {
        if ((i & 1) != 0) {
            assetManager = null;
        }
        offlineTts.allocate(assetManager);
    }

    private final native void delete(long j);

    public static /* synthetic */ GeneratedAudio generate$default(OfflineTts offlineTts, String str, int i, float f2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        return offlineTts.generate(str, i, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native Object[] generateImpl(long j, String str, int i, float f2);

    public static /* synthetic */ GeneratedAudio generateWithCallback$default(OfflineTts offlineTts, String str, int i, float f2, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        return offlineTts.generateWithCallback(str, i, f2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native Object[] generateWithCallbackImpl(long j, String str, int i, float f2, Function1<? super float[], Integer> function1);

    private final native int getNumSpeakers(long j);

    private final native int getSampleRate(long j);

    private final native long newFromAsset(AssetManager assetManager, OfflineTtsConfig offlineTtsConfig);

    private final native long newFromFile(OfflineTtsConfig offlineTtsConfig);

    public final void allocate(AssetManager assetManager) {
        long newFromFile;
        if (this.ptr == 0) {
            if (assetManager != null) {
                newFromFile = newFromAsset(assetManager, this.config);
            } else {
                newFromFile = newFromFile(this.config);
            }
            this.ptr = newFromFile;
        }
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final void free() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final GeneratedAudio generate(String str, int i, float f2) {
        f.e(str, "text");
        Object[] generateImpl = generateImpl(this.ptr, str, i, f2);
        Object obj = generateImpl[0];
        f.d(obj, "null cannot be cast to non-null type kotlin.FloatArray");
        Object obj2 = generateImpl[1];
        f.d(obj2, "null cannot be cast to non-null type kotlin.Int");
        return new GeneratedAudio((float[]) obj, ((Integer) obj2).intValue());
    }

    public final GeneratedAudio generateWithCallback(String str, int i, float f2, Function1<? super float[], Integer> function1) {
        f.e(str, "text");
        f.e(function1, "callback");
        Object[] generateWithCallbackImpl = generateWithCallbackImpl(this.ptr, str, i, f2, function1);
        Object obj = generateWithCallbackImpl[0];
        f.d(obj, "null cannot be cast to non-null type kotlin.FloatArray");
        Object obj2 = generateWithCallbackImpl[1];
        f.d(obj2, "null cannot be cast to non-null type kotlin.Int");
        return new GeneratedAudio((float[]) obj, ((Integer) obj2).intValue());
    }

    public final OfflineTtsConfig getConfig() {
        return this.config;
    }

    public final int numSpeakers() {
        return getNumSpeakers(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final int sampleRate() {
        return getSampleRate(this.ptr);
    }

    public final void setConfig(OfflineTtsConfig offlineTtsConfig) {
        f.e(offlineTtsConfig, "<set-?>");
        this.config = offlineTtsConfig;
    }

    public /* synthetic */ OfflineTts(AssetManager assetManager, OfflineTtsConfig offlineTtsConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, offlineTtsConfig);
    }
}
