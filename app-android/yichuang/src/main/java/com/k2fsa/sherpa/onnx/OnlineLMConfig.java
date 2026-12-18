package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineLMConfig {
    private String model;
    private float scale;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineLMConfig() {
        this(null, 0.0f, 3, 0 == true ? 1 : 0);
    }

    public OnlineLMConfig(String str, float f2) {
        glide.e(str, "model");
        this.model = str;
        this.scale = f2;
    }

    public /* synthetic */ OnlineLMConfig(String str, float f2, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0.5f : f2);
    }

    public static /* synthetic */ OnlineLMConfig copy$default(OnlineLMConfig onlineLMConfig, String str, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onlineLMConfig.model;
        }
        if ((i2 & 2) != 0) {
            f2 = onlineLMConfig.scale;
        }
        return onlineLMConfig.copy(str, f2);
    }

    public final String component1() {
        return this.model;
    }

    public final float component2() {
        return this.scale;
    }

    public final OnlineLMConfig copy(String str, float f2) {
        glide.e(str, "model");
        return new OnlineLMConfig(str, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineLMConfig)) {
            return false;
        }
        OnlineLMConfig onlineLMConfig = (OnlineLMConfig) obj;
        return glide.a(this.model, onlineLMConfig.model) && Float.compare(this.scale, onlineLMConfig.scale) == 0;
    }

    public final String getModel() {
        return this.model;
    }

    public final float getScale() {
        return this.scale;
    }

    public int hashCode() {
        return (this.model.hashCode() * 31) + Float.floatToIntBits(this.scale);
    }

    public final void setModel(String str) {
        glide.e(str, "<set-?>");
        this.model = str;
    }

    public final void setScale(float f2) {
        this.scale = f2;
    }

    public String toString() {
        return "OnlineLMConfig(model=" + this.model + ", scale=" + this.scale + ')';
    }
}
