package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: SpokenLanguageIdentification.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpokenLanguageIdentification {
    public static final Companion Companion = new Companion(null);
    private long ptr;

    /* compiled from: SpokenLanguageIdentification.kt */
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

    public SpokenLanguageIdentification(AssetManager assetManager, SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig) {
        long newFromFile;
        f.e(spokenLanguageIdentificationConfig, "config");
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, spokenLanguageIdentificationConfig);
        } else {
            newFromFile = newFromFile(spokenLanguageIdentificationConfig);
        }
        this.ptr = newFromFile;
    }

    private final native String compute(long j, long j2);

    private final native long createStream(long j);

    private final native void delete(long j);

    private final native long newFromAsset(AssetManager assetManager, SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig);

    private final native long newFromFile(SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig);

    public final String compute(OfflineStream offlineStream) {
        f.e(offlineStream, "stream");
        return compute(this.ptr, offlineStream.getPtr());
    }

    public final OfflineStream createStream() {
        return new OfflineStream(createStream(this.ptr));
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final void release() {
        finalize();
    }

    public /* synthetic */ SpokenLanguageIdentification(AssetManager assetManager, SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, spokenLanguageIdentificationConfig);
    }
}
