package com.k2fsa.sherpa.onnx;

import l.m.b.f;

/* compiled from: OfflinePunctuation.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflinePunctuationConfig {
    private OfflinePunctuationModelConfig model;

    public OfflinePunctuationConfig(OfflinePunctuationModelConfig offlinePunctuationModelConfig) {
        f.e(offlinePunctuationModelConfig, "model");
        this.model = offlinePunctuationModelConfig;
    }

    public static /* synthetic */ OfflinePunctuationConfig copy$default(OfflinePunctuationConfig offlinePunctuationConfig, OfflinePunctuationModelConfig offlinePunctuationModelConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            offlinePunctuationModelConfig = offlinePunctuationConfig.model;
        }
        return offlinePunctuationConfig.copy(offlinePunctuationModelConfig);
    }

    public final OfflinePunctuationModelConfig component1() {
        return this.model;
    }

    public final OfflinePunctuationConfig copy(OfflinePunctuationModelConfig offlinePunctuationModelConfig) {
        f.e(offlinePunctuationModelConfig, "model");
        return new OfflinePunctuationConfig(offlinePunctuationModelConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflinePunctuationConfig) && f.a(this.model, ((OfflinePunctuationConfig) obj).model);
    }

    public final OfflinePunctuationModelConfig getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(OfflinePunctuationModelConfig offlinePunctuationModelConfig) {
        f.e(offlinePunctuationModelConfig, "<set-?>");
        this.model = offlinePunctuationModelConfig;
    }

    public String toString() {
        return "OfflinePunctuationConfig(model=" + this.model + ')';
    }
}
