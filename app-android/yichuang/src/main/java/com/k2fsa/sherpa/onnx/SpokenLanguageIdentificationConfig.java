package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: SpokenLanguageIdentification.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpokenLanguageIdentificationConfig {
    private boolean debug;
    private int numThreads;
    private String provider;
    private SpokenLanguageIdentificationWhisperConfig whisper;

    public SpokenLanguageIdentificationConfig() {
        this(null, 0, false, null, 15, null);
    }

    public SpokenLanguageIdentificationConfig(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, int i, boolean z, String str) {
        f.e(spokenLanguageIdentificationWhisperConfig, "whisper");
        f.e(str, "provider");
        this.whisper = spokenLanguageIdentificationWhisperConfig;
        this.numThreads = i;
        this.debug = z;
        this.provider = str;
    }

    public static /* synthetic */ SpokenLanguageIdentificationConfig copy$default(SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig, SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            spokenLanguageIdentificationWhisperConfig = spokenLanguageIdentificationConfig.whisper;
        }
        if ((i2 & 2) != 0) {
            i = spokenLanguageIdentificationConfig.numThreads;
        }
        if ((i2 & 4) != 0) {
            z = spokenLanguageIdentificationConfig.debug;
        }
        if ((i2 & 8) != 0) {
            str = spokenLanguageIdentificationConfig.provider;
        }
        return spokenLanguageIdentificationConfig.copy(spokenLanguageIdentificationWhisperConfig, i, z, str);
    }

    public final SpokenLanguageIdentificationWhisperConfig component1() {
        return this.whisper;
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

    public final SpokenLanguageIdentificationConfig copy(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, int i, boolean z, String str) {
        f.e(spokenLanguageIdentificationWhisperConfig, "whisper");
        f.e(str, "provider");
        return new SpokenLanguageIdentificationConfig(spokenLanguageIdentificationWhisperConfig, i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpokenLanguageIdentificationConfig)) {
            return false;
        }
        SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig = (SpokenLanguageIdentificationConfig) obj;
        return f.a(this.whisper, spokenLanguageIdentificationConfig.whisper) && this.numThreads == spokenLanguageIdentificationConfig.numThreads && this.debug == spokenLanguageIdentificationConfig.debug && f.a(this.provider, spokenLanguageIdentificationConfig.provider);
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

    public final SpokenLanguageIdentificationWhisperConfig getWhisper() {
        return this.whisper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.whisper.hashCode() * 31) + this.numThreads) * 31;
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

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setProvider(String str) {
        f.e(str, "<set-?>");
        this.provider = str;
    }

    public final void setWhisper(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig) {
        f.e(spokenLanguageIdentificationWhisperConfig, "<set-?>");
        this.whisper = spokenLanguageIdentificationWhisperConfig;
    }

    public String toString() {
        return "SpokenLanguageIdentificationConfig(whisper=" + this.whisper + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public /* synthetic */ SpokenLanguageIdentificationConfig(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, int i, boolean z, String str, int i2, d dVar) {
        this((i2 & 1) != 0 ? new SpokenLanguageIdentificationWhisperConfig(null, null, 0, 7, null) : spokenLanguageIdentificationWhisperConfig, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? "cpu" : str);
    }
}
