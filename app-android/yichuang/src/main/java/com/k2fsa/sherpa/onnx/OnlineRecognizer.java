package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineRecognizer {
    public static final Companion Companion = new Companion(null);
    private final OnlineRecognizerConfig config;
    private long ptr;

    /* compiled from: OnlineRecognizer.kt */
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

    public OnlineRecognizer(AssetManager assetManager, OnlineRecognizerConfig onlineRecognizerConfig) {
        glide.e(onlineRecognizerConfig, "config");
        this.config = onlineRecognizerConfig;
        this.ptr = assetManager != null ? newFromAsset(assetManager, onlineRecognizerConfig) : newFromFile(onlineRecognizerConfig);
    }

    public /* synthetic */ OnlineRecognizer(AssetManager assetManager, OnlineRecognizerConfig onlineRecognizerConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, onlineRecognizerConfig);
    }

    private final native long createStream(long j, String str);

    public static /* synthetic */ OnlineStream createStream$default(OnlineRecognizer onlineRecognizer, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return onlineRecognizer.createStream(str);
    }

    private final native void decode(long j, long j2);

    private final native void delete(long j);

    private final native Object[] getResult(long j, long j2);

    private final native boolean isEndpoint(long j, long j2);

    private final native boolean isReady(long j, long j2);

    private final native long newFromAsset(AssetManager assetManager, OnlineRecognizerConfig onlineRecognizerConfig);

    private final native long newFromFile(OnlineRecognizerConfig onlineRecognizerConfig);

    private final native void reset(long j, long j2);

    public final OnlineStream createStream(String str) {
        glide.e(str, "hotwords");
        return new OnlineStream(createStream(this.ptr, str));
    }

    public final void decode(OnlineStream onlineStream) {
        glide.e(onlineStream, "stream");
        decode(this.ptr, onlineStream.getPtr());
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final OnlineRecognizerConfig getConfig() {
        return this.config;
    }

    public final OnlineRecognizerResult getResult(OnlineStream onlineStream) {
        glide.e(onlineStream, "stream");
        Object[] result = getResult(this.ptr, onlineStream.getPtr());
        Object obj = result[0];
        glide.d(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = result[1];
        glide.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        Object obj3 = result[2];
        glide.d(obj3, "null cannot be cast to non-null type kotlin.FloatArray");
        return new OnlineRecognizerResult((String) obj, (String[]) obj2, (float[]) obj3);
    }

    public final boolean isEndpoint(OnlineStream onlineStream) {
        glide.e(onlineStream, "stream");
        return isEndpoint(this.ptr, onlineStream.getPtr());
    }

    public final boolean isReady(OnlineStream onlineStream) {
        glide.e(onlineStream, "stream");
        return isReady(this.ptr, onlineStream.getPtr());
    }

    public final void release() {
        finalize();
    }

    public final void reset(OnlineStream onlineStream) {
        glide.e(onlineStream, "stream");
        reset(this.ptr, onlineStream.getPtr());
    }
}
