package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: KeywordSpotter.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class KeywordSpotter {
    public static final Companion Companion = new Companion(null);
    private final KeywordSpotterConfig config;
    private long ptr;

    /* compiled from: KeywordSpotter.kt */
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

    public KeywordSpotter(AssetManager assetManager, KeywordSpotterConfig keywordSpotterConfig) {
        long newFromFile;
        f.e(keywordSpotterConfig, "config");
        this.config = keywordSpotterConfig;
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, keywordSpotterConfig);
        } else {
            newFromFile = newFromFile(keywordSpotterConfig);
        }
        this.ptr = newFromFile;
    }

    private final native long createStream(long j, String str);

    public static /* synthetic */ OnlineStream createStream$default(KeywordSpotter keywordSpotter, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return keywordSpotter.createStream(str);
    }

    private final native void decode(long j, long j2);

    private final native void delete(long j);

    private final native Object[] getResult(long j, long j2);

    private final native boolean isReady(long j, long j2);

    private final native long newFromAsset(AssetManager assetManager, KeywordSpotterConfig keywordSpotterConfig);

    private final native long newFromFile(KeywordSpotterConfig keywordSpotterConfig);

    private final native void reset(long j, long j2);

    public final OnlineStream createStream(String str) {
        f.e(str, "keywords");
        return new OnlineStream(createStream(this.ptr, str));
    }

    public final void decode(OnlineStream onlineStream) {
        f.e(onlineStream, "stream");
        decode(this.ptr, onlineStream.getPtr());
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final KeywordSpotterConfig getConfig() {
        return this.config;
    }

    public final KeywordSpotterResult getResult(OnlineStream onlineStream) {
        f.e(onlineStream, "stream");
        Object[] result = getResult(this.ptr, onlineStream.getPtr());
        Object obj = result[0];
        f.d(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = result[1];
        f.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        Object obj3 = result[2];
        f.d(obj3, "null cannot be cast to non-null type kotlin.FloatArray");
        return new KeywordSpotterResult((String) obj, (String[]) obj2, (float[]) obj3);
    }

    public final boolean isReady(OnlineStream onlineStream) {
        f.e(onlineStream, "stream");
        return isReady(this.ptr, onlineStream.getPtr());
    }

    public final void release() {
        finalize();
    }

    public final void reset(OnlineStream onlineStream) {
        f.e(onlineStream, "stream");
        reset(this.ptr, onlineStream.getPtr());
    }

    public /* synthetic */ KeywordSpotter(AssetManager assetManager, KeywordSpotterConfig keywordSpotterConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, keywordSpotterConfig);
    }
}
