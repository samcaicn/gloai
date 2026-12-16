package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: Tts.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineTtsKittenModelConfig {
    private String dataDir;
    private float lengthScale;
    private String model;
    private String tokens;
    private String voices;

    public OfflineTtsKittenModelConfig() {
        this(null, null, null, null, 0.0f, 31, null);
    }

    public OfflineTtsKittenModelConfig(String str, String str2, String str3, String str4, float f2) {
        f.e(str, "model");
        f.e(str2, "voices");
        f.e(str3, "tokens");
        f.e(str4, "dataDir");
        this.model = str;
        this.voices = str2;
        this.tokens = str3;
        this.dataDir = str4;
        this.lengthScale = f2;
    }

    public static /* synthetic */ OfflineTtsKittenModelConfig copy$default(OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, String str, String str2, String str3, String str4, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineTtsKittenModelConfig.model;
        }
        if ((i & 2) != 0) {
            str2 = offlineTtsKittenModelConfig.voices;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = offlineTtsKittenModelConfig.tokens;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = offlineTtsKittenModelConfig.dataDir;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            f2 = offlineTtsKittenModelConfig.lengthScale;
        }
        return offlineTtsKittenModelConfig.copy(str, str5, str6, str7, f2);
    }

    public final String component1() {
        return this.model;
    }

    public final String component2() {
        return this.voices;
    }

    public final String component3() {
        return this.tokens;
    }

    public final String component4() {
        return this.dataDir;
    }

    public final float component5() {
        return this.lengthScale;
    }

    public final OfflineTtsKittenModelConfig copy(String str, String str2, String str3, String str4, float f2) {
        f.e(str, "model");
        f.e(str2, "voices");
        f.e(str3, "tokens");
        f.e(str4, "dataDir");
        return new OfflineTtsKittenModelConfig(str, str2, str3, str4, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsKittenModelConfig)) {
            return false;
        }
        OfflineTtsKittenModelConfig offlineTtsKittenModelConfig = (OfflineTtsKittenModelConfig) obj;
        return f.a(this.model, offlineTtsKittenModelConfig.model) && f.a(this.voices, offlineTtsKittenModelConfig.voices) && f.a(this.tokens, offlineTtsKittenModelConfig.tokens) && f.a(this.dataDir, offlineTtsKittenModelConfig.dataDir) && Float.compare(this.lengthScale, offlineTtsKittenModelConfig.lengthScale) == 0;
    }

    public final String getDataDir() {
        return this.dataDir;
    }

    public final float getLengthScale() {
        return this.lengthScale;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final String getVoices() {
        return this.voices;
    }

    public int hashCode() {
        return (((((((this.model.hashCode() * 31) + this.voices.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.dataDir.hashCode()) * 31) + Float.floatToIntBits(this.lengthScale);
    }

    public final void setDataDir(String str) {
        f.e(str, "<set-?>");
        this.dataDir = str;
    }

    public final void setLengthScale(float f2) {
        this.lengthScale = f2;
    }

    public final void setModel(String str) {
        f.e(str, "<set-?>");
        this.model = str;
    }

    public final void setTokens(String str) {
        f.e(str, "<set-?>");
        this.tokens = str;
    }

    public final void setVoices(String str) {
        f.e(str, "<set-?>");
        this.voices = str;
    }

    public String toString() {
        return "OfflineTtsKittenModelConfig(model=" + this.model + ", voices=" + this.voices + ", tokens=" + this.tokens + ", dataDir=" + this.dataDir + ", lengthScale=" + this.lengthScale + ')';
    }

    public /* synthetic */ OfflineTtsKittenModelConfig(String str, String str2, String str3, String str4, float f2, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) == 0 ? str4 : "", (i & 16) != 0 ? 1.0f : f2);
    }
}
