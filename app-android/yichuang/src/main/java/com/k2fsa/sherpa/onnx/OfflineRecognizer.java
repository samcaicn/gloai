package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineRecognizer {
    public static final Companion Companion = new Companion(null);
    private final OfflineRecognizerConfig config;
    private long ptr;

    /* compiled from: OfflineRecognizer.kt */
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

    public OfflineRecognizer(AssetManager assetManager, OfflineRecognizerConfig offlineRecognizerConfig) {
        long newFromFile;
        f.e(offlineRecognizerConfig, "config");
        this.config = offlineRecognizerConfig;
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, offlineRecognizerConfig);
        } else {
            newFromFile = newFromFile(offlineRecognizerConfig);
        }
        this.ptr = newFromFile;
    }

    private final native long createStream(long j);

    private final native void decode(long j, long j2);

    private final native void delete(long j);

    private final native Object[] getResult(long j);

    private final native long newFromAsset(AssetManager assetManager, OfflineRecognizerConfig offlineRecognizerConfig);

    private final native long newFromFile(OfflineRecognizerConfig offlineRecognizerConfig);

    private final native void setConfig(long j, OfflineRecognizerConfig offlineRecognizerConfig);

    public final OfflineStream createStream() {
        return new OfflineStream(createStream(this.ptr));
    }

    public final void decode(OfflineStream offlineStream) {
        f.e(offlineStream, "stream");
        decode(this.ptr, offlineStream.getPtr());
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final OfflineRecognizerConfig getConfig() {
        return this.config;
    }

    public final OfflineRecognizerResult getResult(OfflineStream offlineStream) {
        f.e(offlineStream, "stream");
        Object[] result = getResult(offlineStream.getPtr());
        Object obj = result[0];
        f.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = result[1];
        f.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        String[] strArr = (String[]) obj2;
        Object obj3 = result[2];
        f.d(obj3, "null cannot be cast to non-null type kotlin.FloatArray");
        float[] fArr = (float[]) obj3;
        Object obj4 = result[3];
        f.d(obj4, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj4;
        Object obj5 = result[4];
        f.d(obj5, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) obj5;
        Object obj6 = result[5];
        f.d(obj6, "null cannot be cast to non-null type kotlin.String");
        Object obj7 = result[6];
        f.d(obj7, "null cannot be cast to non-null type kotlin.FloatArray");
        return new OfflineRecognizerResult(str, strArr, fArr, str2, str3, (String) obj6, (float[]) obj7);
    }

    public final void release() {
        finalize();
    }

    public final void setConfig(OfflineRecognizerConfig offlineRecognizerConfig) {
        f.e(offlineRecognizerConfig, "config");
        setConfig(this.ptr, offlineRecognizerConfig);
    }

    public /* synthetic */ OfflineRecognizer(AssetManager assetManager, OfflineRecognizerConfig offlineRecognizerConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, offlineRecognizerConfig);
    }
}
