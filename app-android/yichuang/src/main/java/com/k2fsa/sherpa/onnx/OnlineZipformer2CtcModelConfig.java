package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineZipformer2CtcModelConfig {
    private String model;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineZipformer2CtcModelConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public OnlineZipformer2CtcModelConfig(String str) {
        glide.e(str, "model");
        this.model = str;
    }

    public /* synthetic */ OnlineZipformer2CtcModelConfig(String str, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ OnlineZipformer2CtcModelConfig copy$default(OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onlineZipformer2CtcModelConfig.model;
        }
        return onlineZipformer2CtcModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OnlineZipformer2CtcModelConfig copy(String str) {
        glide.e(str, "model");
        return new OnlineZipformer2CtcModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnlineZipformer2CtcModelConfig) && glide.a(this.model, ((OnlineZipformer2CtcModelConfig) obj).model);
    }

    public final String getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(String str) {
        glide.e(str, "<set-?>");
        this.model = str;
    }

    public String toString() {
        return "OnlineZipformer2CtcModelConfig(model=" + this.model + ')';
    }
}
