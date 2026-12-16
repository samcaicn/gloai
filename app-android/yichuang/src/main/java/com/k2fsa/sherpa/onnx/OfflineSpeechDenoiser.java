package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineSpeechDenoiser.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSpeechDenoiser {
    public static final Companion Companion = new Companion(null);
    private long ptr;

    /* compiled from: OfflineSpeechDenoiser.kt */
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

    public OfflineSpeechDenoiser(AssetManager assetManager, OfflineSpeechDenoiserConfig offlineSpeechDenoiserConfig) {
        long newFromFile;
        f.e(offlineSpeechDenoiserConfig, "config");
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, offlineSpeechDenoiserConfig);
        } else {
            newFromFile = newFromFile(offlineSpeechDenoiserConfig);
        }
        this.ptr = newFromFile;
    }

    private final native void delete(long j);

    private final native int getSampleRate(long j);

    private final native long newFromAsset(AssetManager assetManager, OfflineSpeechDenoiserConfig offlineSpeechDenoiserConfig);

    private final native long newFromFile(OfflineSpeechDenoiserConfig offlineSpeechDenoiserConfig);

    private final native DenoisedAudio run(long j, float[] fArr, int i);

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final int getSampleRate() {
        return getSampleRate(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final DenoisedAudio run(float[] fArr, int i) {
        f.e(fArr, "samples");
        return run(this.ptr, fArr, i);
    }

    public /* synthetic */ OfflineSpeechDenoiser(AssetManager assetManager, OfflineSpeechDenoiserConfig offlineSpeechDenoiserConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, offlineSpeechDenoiserConfig);
    }
}
