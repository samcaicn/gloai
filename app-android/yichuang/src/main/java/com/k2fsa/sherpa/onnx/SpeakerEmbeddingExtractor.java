package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: Speaker.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpeakerEmbeddingExtractor {
    public static final Companion Companion = new Companion(null);
    private long ptr;

    /* compiled from: Speaker.kt */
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

    public SpeakerEmbeddingExtractor(AssetManager assetManager, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig) {
        long newFromFile;
        f.e(speakerEmbeddingExtractorConfig, "config");
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, speakerEmbeddingExtractorConfig);
        } else {
            newFromFile = newFromFile(speakerEmbeddingExtractorConfig);
        }
        this.ptr = newFromFile;
    }

    private final native float[] compute(long j, long j2);

    private final native long createStream(long j);

    private final native void delete(long j);

    private final native int dim(long j);

    private final native boolean isReady(long j, long j2);

    private final native long newFromAsset(AssetManager assetManager, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig);

    private final native long newFromFile(SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig);

    public final float[] compute(OnlineStream onlineStream) {
        f.e(onlineStream, "stream");
        return compute(this.ptr, onlineStream.getPtr());
    }

    public final OnlineStream createStream() {
        return new OnlineStream(createStream(this.ptr));
    }

    public final int dim() {
        return dim(this.ptr);
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final boolean isReady(OnlineStream onlineStream) {
        f.e(onlineStream, "stream");
        return isReady(this.ptr, onlineStream.getPtr());
    }

    public final void release() {
        finalize();
    }

    public /* synthetic */ SpeakerEmbeddingExtractor(AssetManager assetManager, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, speakerEmbeddingExtractorConfig);
    }
}
