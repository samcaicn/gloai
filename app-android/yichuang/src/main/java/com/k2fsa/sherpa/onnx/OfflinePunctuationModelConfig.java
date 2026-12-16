package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflinePunctuation.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflinePunctuationModelConfig {
    private String ctTransformer;
    private boolean debug;
    private int numThreads;
    private String provider;

    public OfflinePunctuationModelConfig() {
        this(null, 0, false, null, 15, null);
    }

    public OfflinePunctuationModelConfig(String str, int i, boolean z, String str2) {
        f.e(str, "ctTransformer");
        f.e(str2, "provider");
        this.ctTransformer = str;
        this.numThreads = i;
        this.debug = z;
        this.provider = str2;
    }

    public static /* synthetic */ OfflinePunctuationModelConfig copy$default(OfflinePunctuationModelConfig offlinePunctuationModelConfig, String str, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offlinePunctuationModelConfig.ctTransformer;
        }
        if ((i2 & 2) != 0) {
            i = offlinePunctuationModelConfig.numThreads;
        }
        if ((i2 & 4) != 0) {
            z = offlinePunctuationModelConfig.debug;
        }
        if ((i2 & 8) != 0) {
            str2 = offlinePunctuationModelConfig.provider;
        }
        return offlinePunctuationModelConfig.copy(str, i, z, str2);
    }

    public final String component1() {
        return this.ctTransformer;
    }

    public final int component2() {
        return this.numThreads;
    }

    public final boolean component3() {
        return this.debug;
    }

    public final String component4() {
        return this.provider;
    }

    public final OfflinePunctuationModelConfig copy(String str, int i, boolean z, String str2) {
        f.e(str, "ctTransformer");
        f.e(str2, "provider");
        return new OfflinePunctuationModelConfig(str, i, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflinePunctuationModelConfig)) {
            return false;
        }
        OfflinePunctuationModelConfig offlinePunctuationModelConfig = (OfflinePunctuationModelConfig) obj;
        return f.a(this.ctTransformer, offlinePunctuationModelConfig.ctTransformer) && this.numThreads == offlinePunctuationModelConfig.numThreads && this.debug == offlinePunctuationModelConfig.debug && f.a(this.provider, offlinePunctuationModelConfig.provider);
    }

    public final String getCtTransformer() {
        return this.ctTransformer;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final String getProvider() {
        return this.provider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.ctTransformer.hashCode() * 31) + this.numThreads) * 31;
        boolean z = this.debug;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode + i) * 31) + this.provider.hashCode();
    }

    public final void setCtTransformer(String str) {
        f.e(str, "<set-?>");
        this.ctTransformer = str;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setProvider(String str) {
        f.e(str, "<set-?>");
        this.provider = str;
    }

    public String toString() {
        return "OfflinePunctuationModelConfig(ctTransformer=" + this.ctTransformer + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public /* synthetic */ OfflinePunctuationModelConfig(String str, int i, boolean z, String str2, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? "cpu" : str2);
    }
}
