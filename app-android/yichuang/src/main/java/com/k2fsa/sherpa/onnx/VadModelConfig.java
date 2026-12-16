package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: Vad.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class VadModelConfig {
    private boolean debug;
    private int numThreads;
    private String provider;
    private int sampleRate;
    private SileroVadModelConfig sileroVadModelConfig;
    private TenVadModelConfig tenVadModelConfig;

    public VadModelConfig() {
        this(null, null, 0, 0, null, false, 63, null);
    }

    public VadModelConfig(SileroVadModelConfig sileroVadModelConfig, TenVadModelConfig tenVadModelConfig, int i, int i2, String str, boolean z) {
        f.e(sileroVadModelConfig, "sileroVadModelConfig");
        f.e(tenVadModelConfig, "tenVadModelConfig");
        f.e(str, "provider");
        this.sileroVadModelConfig = sileroVadModelConfig;
        this.tenVadModelConfig = tenVadModelConfig;
        this.sampleRate = i;
        this.numThreads = i2;
        this.provider = str;
        this.debug = z;
    }

    public static /* synthetic */ VadModelConfig copy$default(VadModelConfig vadModelConfig, SileroVadModelConfig sileroVadModelConfig, TenVadModelConfig tenVadModelConfig, int i, int i2, String str, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            sileroVadModelConfig = vadModelConfig.sileroVadModelConfig;
        }
        if ((i3 & 2) != 0) {
            tenVadModelConfig = vadModelConfig.tenVadModelConfig;
        }
        TenVadModelConfig tenVadModelConfig2 = tenVadModelConfig;
        if ((i3 & 4) != 0) {
            i = vadModelConfig.sampleRate;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = vadModelConfig.numThreads;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            str = vadModelConfig.provider;
        }
        String str2 = str;
        if ((i3 & 32) != 0) {
            z = vadModelConfig.debug;
        }
        return vadModelConfig.copy(sileroVadModelConfig, tenVadModelConfig2, i4, i5, str2, z);
    }

    public final SileroVadModelConfig component1() {
        return this.sileroVadModelConfig;
    }

    public final TenVadModelConfig component2() {
        return this.tenVadModelConfig;
    }

    public final int component3() {
        return this.sampleRate;
    }

    public final int component4() {
        return this.numThreads;
    }

    public final String component5() {
        return this.provider;
    }

    public final boolean component6() {
        return this.debug;
    }

    public final VadModelConfig copy(SileroVadModelConfig sileroVadModelConfig, TenVadModelConfig tenVadModelConfig, int i, int i2, String str, boolean z) {
        f.e(sileroVadModelConfig, "sileroVadModelConfig");
        f.e(tenVadModelConfig, "tenVadModelConfig");
        f.e(str, "provider");
        return new VadModelConfig(sileroVadModelConfig, tenVadModelConfig, i, i2, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VadModelConfig)) {
            return false;
        }
        VadModelConfig vadModelConfig = (VadModelConfig) obj;
        return f.a(this.sileroVadModelConfig, vadModelConfig.sileroVadModelConfig) && f.a(this.tenVadModelConfig, vadModelConfig.tenVadModelConfig) && this.sampleRate == vadModelConfig.sampleRate && this.numThreads == vadModelConfig.numThreads && f.a(this.provider, vadModelConfig.provider) && this.debug == vadModelConfig.debug;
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

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final SileroVadModelConfig getSileroVadModelConfig() {
        return this.sileroVadModelConfig;
    }

    public final TenVadModelConfig getTenVadModelConfig() {
        return this.tenVadModelConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((this.sileroVadModelConfig.hashCode() * 31) + this.tenVadModelConfig.hashCode()) * 31) + this.sampleRate) * 31) + this.numThreads) * 31) + this.provider.hashCode()) * 31;
        boolean z = this.debug;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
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

    public final void setSampleRate(int i) {
        this.sampleRate = i;
    }

    public final void setSileroVadModelConfig(SileroVadModelConfig sileroVadModelConfig) {
        f.e(sileroVadModelConfig, "<set-?>");
        this.sileroVadModelConfig = sileroVadModelConfig;
    }

    public final void setTenVadModelConfig(TenVadModelConfig tenVadModelConfig) {
        f.e(tenVadModelConfig, "<set-?>");
        this.tenVadModelConfig = tenVadModelConfig;
    }

    public String toString() {
        return "VadModelConfig(sileroVadModelConfig=" + this.sileroVadModelConfig + ", tenVadModelConfig=" + this.tenVadModelConfig + ", sampleRate=" + this.sampleRate + ", numThreads=" + this.numThreads + ", provider=" + this.provider + ", debug=" + this.debug + ')';
    }

    public /* synthetic */ VadModelConfig(SileroVadModelConfig sileroVadModelConfig, TenVadModelConfig tenVadModelConfig, int i, int i2, String str, boolean z, int i3, d dVar) {
        this((i3 & 1) != 0 ? new SileroVadModelConfig(null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 63, null) : sileroVadModelConfig, (i3 & 2) != 0 ? new TenVadModelConfig(null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 63, null) : tenVadModelConfig, (i3 & 4) != 0 ? 16000 : i, (i3 & 8) != 0 ? 1 : i2, (i3 & 16) != 0 ? "cpu" : str, (i3 & 32) != 0 ? false : z);
    }
}
