package com.k2fsa.sherpa.onnx;

import com.meicam.sdk.NvsMakeupEffectInfo;
import l.m.b.d;
import l.m.b.f;

/* compiled from: Tts.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineTtsMatchaModelConfig {
    private String acousticModel;
    private String dataDir;
    private String dictDir;
    private float lengthScale;
    private String lexicon;
    private float noiseScale;
    private String tokens;
    private String vocoder;

    public OfflineTtsMatchaModelConfig() {
        this(null, null, null, null, null, null, 0.0f, 0.0f, NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL, null);
    }

    public OfflineTtsMatchaModelConfig(String str, String str2, String str3, String str4, String str5, String str6, float f2, float f3) {
        f.e(str, "acousticModel");
        f.e(str2, "vocoder");
        f.e(str3, "lexicon");
        f.e(str4, "tokens");
        f.e(str5, "dataDir");
        f.e(str6, "dictDir");
        this.acousticModel = str;
        this.vocoder = str2;
        this.lexicon = str3;
        this.tokens = str4;
        this.dataDir = str5;
        this.dictDir = str6;
        this.noiseScale = f2;
        this.lengthScale = f3;
    }

    public final String component1() {
        return this.acousticModel;
    }

    public final String component2() {
        return this.vocoder;
    }

    public final String component3() {
        return this.lexicon;
    }

    public final String component4() {
        return this.tokens;
    }

    public final String component5() {
        return this.dataDir;
    }

    public final String component6() {
        return this.dictDir;
    }

    public final float component7() {
        return this.noiseScale;
    }

    public final float component8() {
        return this.lengthScale;
    }

    public final OfflineTtsMatchaModelConfig copy(String str, String str2, String str3, String str4, String str5, String str6, float f2, float f3) {
        f.e(str, "acousticModel");
        f.e(str2, "vocoder");
        f.e(str3, "lexicon");
        f.e(str4, "tokens");
        f.e(str5, "dataDir");
        f.e(str6, "dictDir");
        return new OfflineTtsMatchaModelConfig(str, str2, str3, str4, str5, str6, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsMatchaModelConfig)) {
            return false;
        }
        OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig = (OfflineTtsMatchaModelConfig) obj;
        return f.a(this.acousticModel, offlineTtsMatchaModelConfig.acousticModel) && f.a(this.vocoder, offlineTtsMatchaModelConfig.vocoder) && f.a(this.lexicon, offlineTtsMatchaModelConfig.lexicon) && f.a(this.tokens, offlineTtsMatchaModelConfig.tokens) && f.a(this.dataDir, offlineTtsMatchaModelConfig.dataDir) && f.a(this.dictDir, offlineTtsMatchaModelConfig.dictDir) && Float.compare(this.noiseScale, offlineTtsMatchaModelConfig.noiseScale) == 0 && Float.compare(this.lengthScale, offlineTtsMatchaModelConfig.lengthScale) == 0;
    }

    public final String getAcousticModel() {
        return this.acousticModel;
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

    public final float getNoiseScale() {
        return this.noiseScale;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final String getVocoder() {
        return this.vocoder;
    }

    public int hashCode() {
        return (((((((((((((this.acousticModel.hashCode() * 31) + this.vocoder.hashCode()) * 31) + this.lexicon.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.dataDir.hashCode()) * 31) + this.dictDir.hashCode()) * 31) + Float.floatToIntBits(this.noiseScale)) * 31) + Float.floatToIntBits(this.lengthScale);
    }

    public final void setAcousticModel(String str) {
        f.e(str, "<set-?>");
        this.acousticModel = str;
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

    public final void setNoiseScale(float f2) {
        this.noiseScale = f2;
    }

    public final void setTokens(String str) {
        f.e(str, "<set-?>");
        this.tokens = str;
    }

    public final void setVocoder(String str) {
        f.e(str, "<set-?>");
        this.vocoder = str;
    }

    public String toString() {
        return "OfflineTtsMatchaModelConfig(acousticModel=" + this.acousticModel + ", vocoder=" + this.vocoder + ", lexicon=" + this.lexicon + ", tokens=" + this.tokens + ", dataDir=" + this.dataDir + ", dictDir=" + this.dictDir + ", noiseScale=" + this.noiseScale + ", lengthScale=" + this.lengthScale + ')';
    }

    public /* synthetic */ OfflineTtsMatchaModelConfig(String str, String str2, String str3, String str4, String str5, String str6, float f2, float f3, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) == 0 ? str6 : "", (i & 64) != 0 ? 1.0f : f2, (i & 128) == 0 ? f3 : 1.0f);
    }
}
