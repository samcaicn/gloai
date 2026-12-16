package com.k2fsa.sherpa.onnx;

import com.meicam.sdk.NvsMakeupEffectInfo;
import l.m.b.d;
import l.m.b.f;

/* compiled from: Tts.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineTtsVitsModelConfig {
    private String dataDir;
    private String dictDir;
    private float lengthScale;
    private String lexicon;
    private String model;
    private float noiseScale;
    private float noiseScaleW;
    private String tokens;

    public OfflineTtsVitsModelConfig() {
        this(null, null, null, null, null, 0.0f, 0.0f, 0.0f, NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL, null);
    }

    public OfflineTtsVitsModelConfig(String str, String str2, String str3, String str4, String str5, float f2, float f3, float f4) {
        f.e(str, "model");
        f.e(str2, "lexicon");
        f.e(str3, "tokens");
        f.e(str4, "dataDir");
        f.e(str5, "dictDir");
        this.model = str;
        this.lexicon = str2;
        this.tokens = str3;
        this.dataDir = str4;
        this.dictDir = str5;
        this.noiseScale = f2;
        this.noiseScaleW = f3;
        this.lengthScale = f4;
    }

    public final String component1() {
        return this.model;
    }

    public final String component2() {
        return this.lexicon;
    }

    public final String component3() {
        return this.tokens;
    }

    public final String component4() {
        return this.dataDir;
    }

    public final String component5() {
        return this.dictDir;
    }

    public final float component6() {
        return this.noiseScale;
    }

    public final float component7() {
        return this.noiseScaleW;
    }

    public final float component8() {
        return this.lengthScale;
    }

    public final OfflineTtsVitsModelConfig copy(String str, String str2, String str3, String str4, String str5, float f2, float f3, float f4) {
        f.e(str, "model");
        f.e(str2, "lexicon");
        f.e(str3, "tokens");
        f.e(str4, "dataDir");
        f.e(str5, "dictDir");
        return new OfflineTtsVitsModelConfig(str, str2, str3, str4, str5, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsVitsModelConfig)) {
            return false;
        }
        OfflineTtsVitsModelConfig offlineTtsVitsModelConfig = (OfflineTtsVitsModelConfig) obj;
        return f.a(this.model, offlineTtsVitsModelConfig.model) && f.a(this.lexicon, offlineTtsVitsModelConfig.lexicon) && f.a(this.tokens, offlineTtsVitsModelConfig.tokens) && f.a(this.dataDir, offlineTtsVitsModelConfig.dataDir) && f.a(this.dictDir, offlineTtsVitsModelConfig.dictDir) && Float.compare(this.noiseScale, offlineTtsVitsModelConfig.noiseScale) == 0 && Float.compare(this.noiseScaleW, offlineTtsVitsModelConfig.noiseScaleW) == 0 && Float.compare(this.lengthScale, offlineTtsVitsModelConfig.lengthScale) == 0;
    }

    public final String getDataDir() {
        return this.dataDir;
    }

    public final String getDictDir() {
        return this.dictDir;
    }

    public final float getLengthScale() {
        return this.lengthScale;
    }

    public final String getLexicon() {
        return this.lexicon;
    }

    public final String getModel() {
        return this.model;
    }

    public final float getNoiseScale() {
        return this.noiseScale;
    }

    public final float getNoiseScaleW() {
        return this.noiseScaleW;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public int hashCode() {
        return (((((((((((((this.model.hashCode() * 31) + this.lexicon.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.dataDir.hashCode()) * 31) + this.dictDir.hashCode()) * 31) + Float.floatToIntBits(this.noiseScale)) * 31) + Float.floatToIntBits(this.noiseScaleW)) * 31) + Float.floatToIntBits(this.lengthScale);
    }

    public final void setDataDir(String str) {
        f.e(str, "<set-?>");
        this.dataDir = str;
    }

    public final void setDictDir(String str) {
        f.e(str, "<set-?>");
        this.dictDir = str;
    }

    public final void setLengthScale(float f2) {
        this.lengthScale = f2;
    }

    public final void setLexicon(String str) {
        f.e(str, "<set-?>");
        this.lexicon = str;
    }

    public final void setModel(String str) {
        f.e(str, "<set-?>");
        this.model = str;
    }

    public final void setNoiseScale(float f2) {
        this.noiseScale = f2;
    }

    public final void setNoiseScaleW(float f2) {
        this.noiseScaleW = f2;
    }

    public final void setTokens(String str) {
        f.e(str, "<set-?>");
        this.tokens = str;
    }

    public String toString() {
        return "OfflineTtsVitsModelConfig(model=" + this.model + ", lexicon=" + this.lexicon + ", tokens=" + this.tokens + ", dataDir=" + this.dataDir + ", dictDir=" + this.dictDir + ", noiseScale=" + this.noiseScale + ", noiseScaleW=" + this.noiseScaleW + ", lengthScale=" + this.lengthScale + ')';
    }

    public /* synthetic */ OfflineTtsVitsModelConfig(String str, String str2, String str3, String str4, String str5, float f2, float f3, float f4, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) == 0 ? str5 : "", (i & 32) != 0 ? 0.667f : f2, (i & 64) != 0 ? 0.8f : f3, (i & 128) != 0 ? 1.0f : f4);
    }
}
