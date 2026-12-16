package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import kotlin.jvm.functions.Function3;
import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineSpeakerDiarization.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSpeakerDiarization {
    public static final Companion Companion = new Companion(null);
    private final OfflineSpeakerDiarizationConfig config;
    private long ptr;

    /* compiled from: OfflineSpeakerDiarization.kt */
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

    public OfflineSpeakerDiarization(AssetManager assetManager, OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig) {
        long newFromFile;
        f.e(offlineSpeakerDiarizationConfig, "config");
        this.config = offlineSpeakerDiarizationConfig;
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, offlineSpeakerDiarizationConfig);
        } else {
            newFromFile = newFromFile(offlineSpeakerDiarizationConfig);
        }
        this.ptr = newFromFile;
    }

    private final native void delete(long j);

    private final native int getSampleRate(long j);

    private final native long newFromAsset(AssetManager assetManager, OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig);

    private final native long newFromFile(OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig);

    private final native OfflineSpeakerDiarizationSegment[] process(long j, float[] fArr);

    private final native OfflineSpeakerDiarizationSegment[] processWithCallback(long j, float[] fArr, Function3<? super Integer, ? super Integer, ? super Long, Integer> function3, long j2);

    public static /* synthetic */ OfflineSpeakerDiarizationSegment[] processWithCallback$default(OfflineSpeakerDiarization offlineSpeakerDiarization, float[] fArr, Function3 function3, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 0;
        }
        return offlineSpeakerDiarization.processWithCallback(fArr, function3, j);
    }

    private final native void setConfig(long j, OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig);

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final OfflineSpeakerDiarizationConfig getConfig() {
        return this.config;
    }

    public final OfflineSpeakerDiarizationSegment[] process(float[] fArr) {
        f.e(fArr, "samples");
        return process(this.ptr, fArr);
    }

    public final OfflineSpeakerDiarizationSegment[] processWithCallback(float[] fArr, Function3<? super Integer, ? super Integer, ? super Long, Integer> function3, long j) {
        f.e(fArr, "samples");
        f.e(function3, "callback");
        return processWithCallback(this.ptr, fArr, function3, j);
    }

    public final void release() {
        finalize();
    }

    public final int sampleRate() {
        return getSampleRate(this.ptr);
    }

    public final void setConfig(OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig) {
        f.e(offlineSpeakerDiarizationConfig, "config");
        setConfig(this.ptr, offlineSpeakerDiarizationConfig);
    }

    public /* synthetic */ OfflineSpeakerDiarization(AssetManager assetManager, OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, offlineSpeakerDiarizationConfig);
    }
}
