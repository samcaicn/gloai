package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: Tts.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineTtsConfig {
    private int maxNumSentences;
    private OfflineTtsModelConfig model;
    private String ruleFars;
    private String ruleFsts;
    private float silenceScale;

    public OfflineTtsConfig() {
        this(null, null, null, 0, 0.0f, 31, null);
    }

    public OfflineTtsConfig(OfflineTtsModelConfig offlineTtsModelConfig, String str, String str2, int i, float f2) {
        f.e(offlineTtsModelConfig, "model");
        f.e(str, "ruleFsts");
        f.e(str2, "ruleFars");
        this.model = offlineTtsModelConfig;
        this.ruleFsts = str;
        this.ruleFars = str2;
        this.maxNumSentences = i;
        this.silenceScale = f2;
    }

    public static /* synthetic */ OfflineTtsConfig copy$default(OfflineTtsConfig offlineTtsConfig, OfflineTtsModelConfig offlineTtsModelConfig, String str, String str2, int i, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineTtsModelConfig = offlineTtsConfig.model;
        }
        if ((i2 & 2) != 0) {
            str = offlineTtsConfig.ruleFsts;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = offlineTtsConfig.ruleFars;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            i = offlineTtsConfig.maxNumSentences;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            f2 = offlineTtsConfig.silenceScale;
        }
        return offlineTtsConfig.copy(offlineTtsModelConfig, str3, str4, i3, f2);
    }

    public final OfflineTtsModelConfig component1() {
        return this.model;
    }

    public final String component2() {
        return this.ruleFsts;
    }

    public final String component3() {
        return this.ruleFars;
    }

    public final int component4() {
        return this.maxNumSentences;
    }

    public final float component5() {
        return this.silenceScale;
    }

    public final OfflineTtsConfig copy(OfflineTtsModelConfig offlineTtsModelConfig, String str, String str2, int i, float f2) {
        f.e(offlineTtsModelConfig, "model");
        f.e(str, "ruleFsts");
        f.e(str2, "ruleFars");
        return new OfflineTtsConfig(offlineTtsModelConfig, str, str2, i, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsConfig)) {
            return false;
        }
        OfflineTtsConfig offlineTtsConfig = (OfflineTtsConfig) obj;
        return f.a(this.model, offlineTtsConfig.model) && f.a(this.ruleFsts, offlineTtsConfig.ruleFsts) && f.a(this.ruleFars, offlineTtsConfig.ruleFars) && this.maxNumSentences == offlineTtsConfig.maxNumSentences && Float.compare(this.silenceScale, offlineTtsConfig.silenceScale) == 0;
    }

    public final int getMaxNumSentences() {
        return this.maxNumSentences;
    }

    public final OfflineTtsModelConfig getModel() {
        return this.model;
    }

    public final String getRuleFars() {
        return this.ruleFars;
    }

    public final String getRuleFsts() {
        return this.ruleFsts;
    }

    public final float getSilenceScale() {
        return this.silenceScale;
    }

    public int hashCode() {
        return (((((((this.model.hashCode() * 31) + this.ruleFsts.hashCode()) * 31) + this.ruleFars.hashCode()) * 31) + this.maxNumSentences) * 31) + Float.floatToIntBits(this.silenceScale);
    }

    public final void setMaxNumSentences(int i) {
        this.maxNumSentences = i;
    }

    public final void setModel(OfflineTtsModelConfig offlineTtsModelConfig) {
        f.e(offlineTtsModelConfig, "<set-?>");
        this.model = offlineTtsModelConfig;
    }

    public final void setRuleFars(String str) {
        f.e(str, "<set-?>");
        this.ruleFars = str;
    }

    public final void setRuleFsts(String str) {
        f.e(str, "<set-?>");
        this.ruleFsts = str;
    }

    public final void setSilenceScale(float f2) {
        this.silenceScale = f2;
    }

    public String toString() {
        return "OfflineTtsConfig(model=" + this.model + ", ruleFsts=" + this.ruleFsts + ", ruleFars=" + this.ruleFars + ", maxNumSentences=" + this.maxNumSentences + ", silenceScale=" + this.silenceScale + ')';
    }

    public /* synthetic */ OfflineTtsConfig(OfflineTtsModelConfig offlineTtsModelConfig, String str, String str2, int i, float f2, int i2, d dVar) {
        this((i2 & 1) != 0 ? new OfflineTtsModelConfig(null, null, null, null, 0, false, null, 127, null) : offlineTtsModelConfig, (i2 & 2) != 0 ? "" : str, (i2 & 4) == 0 ? str2 : "", (i2 & 8) != 0 ? 1 : i, (i2 & 16) != 0 ? 0.2f : f2);
    }
}
