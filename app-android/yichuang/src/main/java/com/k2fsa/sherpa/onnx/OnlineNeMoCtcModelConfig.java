package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineNeMoCtcModelConfig {
    private String model;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineNeMoCtcModelConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public OnlineNeMoCtcModelConfig(String str) {
        glide.e(str, "model");
        this.model = str;
    }

    public /* synthetic */ OnlineNeMoCtcModelConfig(String str, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ OnlineNeMoCtcModelConfig copy$default(OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onlineNeMoCtcModelConfig.model;
        }
        return onlineNeMoCtcModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OnlineNeMoCtcModelConfig copy(String str) {
        glide.e(str, "model");
        return new OnlineNeMoCtcModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnlineNeMoCtcModelConfig) && glide.a(this.model, ((OnlineNeMoCtcModelConfig) obj).model);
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
        return "OnlineNeMoCtcModelConfig(model=" + this.model + ')';
    }
}
