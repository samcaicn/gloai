package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: WaveReader.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class WaveReader {
    public static final Companion Companion = new Companion(null);

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    /* compiled from: WaveReader.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(d dVar) {
            this();
        }

        public final WaveData readWave(AssetManager assetManager, String str) {
            f.e(assetManager, "assetManager");
            f.e(str, "filename");
            Object[] readWaveFromAsset = readWaveFromAsset(assetManager, str);
            Object obj = readWaveFromAsset[0];
            f.d(obj, "null cannot be cast to non-null type kotlin.FloatArray");
            Object obj2 = readWaveFromAsset[1];
            f.d(obj2, "null cannot be cast to non-null type kotlin.Int");
            return new WaveData((float[]) obj, ((Integer) obj2).intValue());
        }

        public final native Object[] readWaveFromAsset(AssetManager assetManager, String str);

        public final native Object[] readWaveFromFile(String str);

        public final WaveData readWave(String str) {
            f.e(str, "filename");
            Object[] readWaveFromFile = readWaveFromFile(str);
            Object obj = readWaveFromFile[0];
            f.d(obj, "null cannot be cast to non-null type kotlin.FloatArray");
            Object obj2 = readWaveFromFile[1];
            f.d(obj2, "null cannot be cast to non-null type kotlin.Int");
            return new WaveData((float[]) obj, ((Integer) obj2).intValue());
        }
    }
}
