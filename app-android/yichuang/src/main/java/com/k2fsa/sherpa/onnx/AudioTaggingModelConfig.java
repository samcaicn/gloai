package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: AudioTagging.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class AudioTaggingModelConfig {
    private String ced;
    private boolean debug;
    private int numThreads;
    private String provider;
    private OfflineZipformerAudioTaggingModelConfig zipformer;

    public AudioTaggingModelConfig() {
        this(null, null, 0, false, null, 31, null);
    }

    public AudioTaggingModelConfig(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, boolean z, String str2) {
        f.e(offlineZipformerAudioTaggingModelConfig, "zipformer");
        f.e(str, "ced");
        f.e(str2, "provider");
        this.zipformer = offlineZipformerAudioTaggingModelConfig;
        this.ced = str;
        this.numThreads = i;
        this.debug = z;
        this.provider = str2;
    }

    public static /* synthetic */ AudioTaggingModelConfig copy$default(AudioTaggingModelConfig audioTaggingModelConfig, OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineZipformerAudioTaggingModelConfig = audioTaggingModelConfig.zipformer;
        }
        if ((i2 & 2) != 0) {
            str = audioTaggingModelConfig.ced;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            i = audioTaggingModelConfig.numThreads;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z = audioTaggingModelConfig.debug;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            str2 = audioTaggingModelConfig.provider;
        }
        return audioTaggingModelConfig.copy(offlineZipformerAudioTaggingModelConfig, str3, i3, z2, str2);
    }

    public final OfflineZipformerAudioTaggingModelConfig component1() {
        return this.zipformer;
    }

    public final String component2() {
        return this.ced;
    }

    public final int component3() {
        return this.numThreads;
    }

    public final boolean component4() {
        return this.debug;
    }

    public final String component5() {
        return this.provider;
    }

    public final AudioTaggingModelConfig copy(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, boolean z, String str2) {
        f.e(offlineZipformerAudioTaggingModelConfig, "zipformer");
        f.e(str, "ced");
        f.e(str2, "provider");
        return new AudioTaggingModelConfig(offlineZipformerAudioTaggingModelConfig, str, i, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioTaggingModelConfig)) {
            return false;
        }
        AudioTaggingModelConfig audioTaggingModelConfig = (AudioTaggingModelConfig) obj;
        return f.a(this.zipformer, audioTaggingModelConfig.zipformer) && f.a(this.ced, audioTaggingModelConfig.ced) && this.numThreads == audioTaggingModelConfig.numThreads && this.debug == audioTaggingModelConfig.debug && f.a(this.provider, audioTaggingModelConfig.provider);
    }

    public final String getCed() {
        return this.ced;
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

    public final OfflineZipformerAudioTaggingModelConfig getZipformer() {
        return this.zipformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((this.zipformer.hashCode() * 31) + this.ced.hashCode()) * 31) + this.numThreads) * 31;
        boolean z = this.debug;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode + i) * 31) + this.provider.hashCode();
    }

    public final void setCed(String str) {
        f.e(str, "<set-?>");
        this.ced = str;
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

    public final void setZipformer(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig) {
        f.e(offlineZipformerAudioTaggingModelConfig, "<set-?>");
        this.zipformer = offlineZipformerAudioTaggingModelConfig;
    }

    public String toString() {
        return "AudioTaggingModelConfig(zipformer=" + this.zipformer + ", ced=" + this.ced + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public /* synthetic */ AudioTaggingModelConfig(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, boolean z, String str2, int i2, d dVar) {
        this((i2 & 1) != 0 ? new OfflineZipformerAudioTaggingModelConfig(null, 1, null) : offlineZipformerAudioTaggingModelConfig, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "cpu" : str2);
    }
}
