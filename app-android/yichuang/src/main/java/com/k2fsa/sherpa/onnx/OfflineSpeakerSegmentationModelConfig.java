package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineSpeakerDiarization.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSpeakerSegmentationModelConfig {
    private boolean debug;
    private int numThreads;
    private String provider;
    private OfflineSpeakerSegmentationPyannoteModelConfig pyannote;

    public OfflineSpeakerSegmentationModelConfig() {
        this(null, 0, false, null, 15, null);
    }

    public OfflineSpeakerSegmentationModelConfig(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, int i, boolean z, String str) {
        f.e(offlineSpeakerSegmentationPyannoteModelConfig, "pyannote");
        f.e(str, "provider");
        this.pyannote = offlineSpeakerSegmentationPyannoteModelConfig;
        this.numThreads = i;
        this.debug = z;
        this.provider = str;
    }

    public static /* synthetic */ OfflineSpeakerSegmentationModelConfig copy$default(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineSpeakerSegmentationPyannoteModelConfig = offlineSpeakerSegmentationModelConfig.pyannote;
        }
        if ((i2 & 2) != 0) {
            i = offlineSpeakerSegmentationModelConfig.numThreads;
        }
        if ((i2 & 4) != 0) {
            z = offlineSpeakerSegmentationModelConfig.debug;
        }
        if ((i2 & 8) != 0) {
            str = offlineSpeakerSegmentationModelConfig.provider;
        }
        return offlineSpeakerSegmentationModelConfig.copy(offlineSpeakerSegmentationPyannoteModelConfig, i, z, str);
    }

    public final OfflineSpeakerSegmentationPyannoteModelConfig component1() {
        return this.pyannote;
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

    public final OfflineSpeakerSegmentationModelConfig copy(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, int i, boolean z, String str) {
        f.e(offlineSpeakerSegmentationPyannoteModelConfig, "pyannote");
        f.e(str, "provider");
        return new OfflineSpeakerSegmentationModelConfig(offlineSpeakerSegmentationPyannoteModelConfig, i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSpeakerSegmentationModelConfig)) {
            return false;
        }
        OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig = (OfflineSpeakerSegmentationModelConfig) obj;
        return f.a(this.pyannote, offlineSpeakerSegmentationModelConfig.pyannote) && this.numThreads == offlineSpeakerSegmentationModelConfig.numThreads && this.debug == offlineSpeakerSegmentationModelConfig.debug && f.a(this.provider, offlineSpeakerSegmentationModelConfig.provider);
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

    public final OfflineSpeakerSegmentationPyannoteModelConfig getPyannote() {
        return this.pyannote;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.pyannote.hashCode() * 31) + this.numThreads) * 31;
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

    public final void setPyannote(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig) {
        f.e(offlineSpeakerSegmentationPyannoteModelConfig, "<set-?>");
        this.pyannote = offlineSpeakerSegmentationPyannoteModelConfig;
    }

    public String toString() {
        return "OfflineSpeakerSegmentationModelConfig(pyannote=" + this.pyannote + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public /* synthetic */ OfflineSpeakerSegmentationModelConfig(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, int i, boolean z, String str, int i2, d dVar) {
        this((i2 & 1) != 0 ? new OfflineSpeakerSegmentationPyannoteModelConfig(null, 1, null) : offlineSpeakerSegmentationPyannoteModelConfig, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? "cpu" : str);
    }
}
