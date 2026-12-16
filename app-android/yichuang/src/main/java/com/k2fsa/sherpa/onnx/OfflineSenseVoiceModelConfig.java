package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSenseVoiceModelConfig {
    private String language;
    private String model;
    private boolean useInverseTextNormalization;

    public OfflineSenseVoiceModelConfig() {
        this(null, null, false, 7, null);
    }

    public OfflineSenseVoiceModelConfig(String str, String str2, boolean z) {
        f.e(str, "model");
        f.e(str2, "language");
        this.model = str;
        this.language = str2;
        this.useInverseTextNormalization = z;
    }

    public static /* synthetic */ OfflineSenseVoiceModelConfig copy$default(OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineSenseVoiceModelConfig.model;
        }
        if ((i & 2) != 0) {
            str2 = offlineSenseVoiceModelConfig.language;
        }
        if ((i & 4) != 0) {
            z = offlineSenseVoiceModelConfig.useInverseTextNormalization;
        }
        return offlineSenseVoiceModelConfig.copy(str, str2, z);
    }

    public final String component1() {
        return this.model;
    }

    public final String component2() {
        return this.language;
    }

    public final boolean component3() {
        return this.useInverseTextNormalization;
    }

    public final OfflineSenseVoiceModelConfig copy(String str, String str2, boolean z) {
        f.e(str, "model");
        f.e(str2, "language");
        return new OfflineSenseVoiceModelConfig(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSenseVoiceModelConfig)) {
            return false;
        }
        OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig = (OfflineSenseVoiceModelConfig) obj;
        return f.a(this.model, offlineSenseVoiceModelConfig.model) && f.a(this.language, offlineSenseVoiceModelConfig.language) && this.useInverseTextNormalization == offlineSenseVoiceModelConfig.useInverseTextNormalization;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getModel() {
        return this.model;
    }

    public final boolean getUseInverseTextNormalization() {
        return this.useInverseTextNormalization;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.model.hashCode() * 31) + this.language.hashCode()) * 31;
        boolean z = this.useInverseTextNormalization;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public final void setLanguage(String str) {
        f.e(str, "<set-?>");
        this.language = str;
    }

    public final void setModel(String str) {
        f.e(str, "<set-?>");
        this.model = str;
    }

    public final void setUseInverseTextNormalization(boolean z) {
        this.useInverseTextNormalization = z;
    }

    public String toString() {
        return "OfflineSenseVoiceModelConfig(model=" + this.model + ", language=" + this.language + ", useInverseTextNormalization=" + this.useInverseTextNormalization + ')';
    }

    public /* synthetic */ OfflineSenseVoiceModelConfig(String str, String str2, boolean z, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? true : z);
    }
}
