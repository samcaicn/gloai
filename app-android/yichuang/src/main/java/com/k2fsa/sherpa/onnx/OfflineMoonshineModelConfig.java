package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineMoonshineModelConfig {
    private String cachedDecoder;
    private String encoder;
    private String preprocessor;
    private String uncachedDecoder;

    public OfflineMoonshineModelConfig() {
        this(null, null, null, null, 15, null);
    }

    public OfflineMoonshineModelConfig(String str, String str2, String str3, String str4) {
        f.e(str, "preprocessor");
        f.e(str2, "encoder");
        f.e(str3, "uncachedDecoder");
        f.e(str4, "cachedDecoder");
        this.preprocessor = str;
        this.encoder = str2;
        this.uncachedDecoder = str3;
        this.cachedDecoder = str4;
    }

    public static /* synthetic */ OfflineMoonshineModelConfig copy$default(OfflineMoonshineModelConfig offlineMoonshineModelConfig, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineMoonshineModelConfig.preprocessor;
        }
        if ((i & 2) != 0) {
            str2 = offlineMoonshineModelConfig.encoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineMoonshineModelConfig.uncachedDecoder;
        }
        if ((i & 8) != 0) {
            str4 = offlineMoonshineModelConfig.cachedDecoder;
        }
        return offlineMoonshineModelConfig.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.preprocessor;
    }

    public final String component2() {
        return this.encoder;
    }

    public final String component3() {
        return this.uncachedDecoder;
    }

    public final String component4() {
        return this.cachedDecoder;
    }

    public final OfflineMoonshineModelConfig copy(String str, String str2, String str3, String str4) {
        f.e(str, "preprocessor");
        f.e(str2, "encoder");
        f.e(str3, "uncachedDecoder");
        f.e(str4, "cachedDecoder");
        return new OfflineMoonshineModelConfig(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineMoonshineModelConfig)) {
            return false;
        }
        OfflineMoonshineModelConfig offlineMoonshineModelConfig = (OfflineMoonshineModelConfig) obj;
        return f.a(this.preprocessor, offlineMoonshineModelConfig.preprocessor) && f.a(this.encoder, offlineMoonshineModelConfig.encoder) && f.a(this.uncachedDecoder, offlineMoonshineModelConfig.uncachedDecoder) && f.a(this.cachedDecoder, offlineMoonshineModelConfig.cachedDecoder);
    }

    public final String getCachedDecoder() {
        return this.cachedDecoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getPreprocessor() {
        return this.preprocessor;
    }

    public final String getUncachedDecoder() {
        return this.uncachedDecoder;
    }

    public int hashCode() {
        return (((((this.preprocessor.hashCode() * 31) + this.encoder.hashCode()) * 31) + this.uncachedDecoder.hashCode()) * 31) + this.cachedDecoder.hashCode();
    }

    public final void setCachedDecoder(String str) {
        f.e(str, "<set-?>");
        this.cachedDecoder = str;
    }

    public final void setEncoder(String str) {
        f.e(str, "<set-?>");
        this.encoder = str;
    }

    public final void setPreprocessor(String str) {
        f.e(str, "<set-?>");
        this.preprocessor = str;
    }

    public final void setUncachedDecoder(String str) {
        f.e(str, "<set-?>");
        this.uncachedDecoder = str;
    }

    public String toString() {
        return "OfflineMoonshineModelConfig(preprocessor=" + this.preprocessor + ", encoder=" + this.encoder + ", uncachedDecoder=" + this.uncachedDecoder + ", cachedDecoder=" + this.cachedDecoder + ')';
    }

    public /* synthetic */ OfflineMoonshineModelConfig(String str, String str2, String str3, String str4, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
