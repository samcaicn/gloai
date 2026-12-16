package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflinePunctuation.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflinePunctuation {
    public static final Companion Companion = new Companion(null);
    private long ptr;

    /* compiled from: OfflinePunctuation.kt */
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

    public OfflinePunctuation(AssetManager assetManager, OfflinePunctuationConfig offlinePunctuationConfig) {
        long newFromFile;
        f.e(offlinePunctuationConfig, "config");
        if (assetManager != null) {
            newFromFile = newFromAsset(assetManager, offlinePunctuationConfig);
        } else {
            newFromFile = newFromFile(offlinePunctuationConfig);
        }
        this.ptr = newFromFile;
    }

    private final native String addPunctuation(long j, String str);

    private final native void delete(long j);

    private final native long newFromAsset(AssetManager assetManager, OfflinePunctuationConfig offlinePunctuationConfig);

    private final native long newFromFile(OfflinePunctuationConfig offlinePunctuationConfig);

    public final String addPunctuation(String str) {
        f.e(str, "text");
        return addPunctuation(this.ptr, str);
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

    public /* synthetic */ OfflinePunctuation(AssetManager assetManager, OfflinePunctuationConfig offlinePunctuationConfig, int i, d dVar) {
        this((i & 1) != 0 ? null : assetManager, offlinePunctuationConfig);
    }
}
