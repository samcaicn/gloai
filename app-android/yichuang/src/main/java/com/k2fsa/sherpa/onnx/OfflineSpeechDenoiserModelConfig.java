package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineSpeechDenoiser.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSpeechDenoiserModelConfig {
    private boolean debug;
    private OfflineSpeechDenoiserGtcrnModelConfig gtcrn;
    private int numThreads;
    private String provider;

    public OfflineSpeechDenoiserModelConfig() {
        this(null, 0, false, null, 15, null);
    }

    public OfflineSpeechDenoiserModelConfig(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, int i, boolean z, String str) {
        f.e(offlineSpeechDenoiserGtcrnModelConfig, "gtcrn");
        f.e(str, "provider");
        this.gtcrn = offlineSpeechDenoiserGtcrnModelConfig;
        this.numThreads = i;
        this.debug = z;
        this.provider = str;
    }

    public static /* synthetic */ OfflineSpeechDenoiserModelConfig copy$default(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig, OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineSpeechDenoiserGtcrnModelConfig = offlineSpeechDenoiserModelConfig.gtcrn;
        }
        if ((i2 & 2) != 0) {
            i = offlineSpeechDenoiserModelConfig.numThreads;
        }
        if ((i2 & 4) != 0) {
            z = offlineSpeechDenoiserModelConfig.debug;
        }
        if ((i2 & 8) != 0) {
            str = offlineSpeechDenoiserModelConfig.provider;
        }
        return offlineSpeechDenoiserModelConfig.copy(offlineSpeechDenoiserGtcrnModelConfig, i, z, str);
    }

    public final OfflineSpeechDenoiserGtcrnModelConfig component1() {
        return this.gtcrn;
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

    public final OfflineSpeechDenoiserModelConfig copy(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, int i, boolean z, String str) {
        f.e(offlineSpeechDenoiserGtcrnModelConfig, "gtcrn");
        f.e(str, "provider");
        return new OfflineSpeechDenoiserModelConfig(offlineSpeechDenoiserGtcrnModelConfig, i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSpeechDenoiserModelConfig)) {
            return false;
        }
        OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig = (OfflineSpeechDenoiserModelConfig) obj;
        return f.a(this.gtcrn, offlineSpeechDenoiserModelConfig.gtcrn) && this.numThreads == offlineSpeechDenoiserModelConfig.numThreads && this.debug == offlineSpeechDenoiserModelConfig.debug && f.a(this.provider, offlineSpeechDenoiserModelConfig.provider);
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final OfflineSpeechDenoiserGtcrnModelConfig getGtcrn() {
        return this.gtcrn;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final String getProvider() {
        return this.provider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.gtcrn.hashCode() * 31) + this.numThreads) * 31;
        boolean z = this.debug;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode + i) * 31) + this.provider.hashCode();
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setGtcrn(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig) {
        f.e(offlineSpeechDenoiserGtcrnModelConfig, "<set-?>");
        this.gtcrn = offlineSpeechDenoiserGtcrnModelConfig;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setProvider(String str) {
        f.e(str, "<set-?>");
        this.provider = str;
    }

    public String toString() {
        return "OfflineSpeechDenoiserModelConfig(gtcrn=" + this.gtcrn + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public /* synthetic */ OfflineSpeechDenoiserModelConfig(OfflineSpeechDenoiserGtcrnModelConfig offlineSpeechDenoiserGtcrnModelConfig, int i, boolean z, String str, int i2, d dVar) {
        this((i2 & 1) != 0 ? new OfflineSpeechDenoiserGtcrnModelConfig(null, 1, null) : offlineSpeechDenoiserGtcrnModelConfig, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? "cpu" : str);
    }
}
