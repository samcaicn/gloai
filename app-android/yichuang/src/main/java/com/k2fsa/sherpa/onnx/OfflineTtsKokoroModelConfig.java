package com.k2fsa.sherpa.onnx;

import com.meicam.sdk.NvsMakeupEffectInfo;
import l.m.b.d;
import l.m.b.f;

/* compiled from: Tts.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineTtsKokoroModelConfig {
    private String dataDir;
    private String dictDir;
    private String lang;
    private float lengthScale;
    private String lexicon;
    private String model;
    private String tokens;
    private String voices;

    public OfflineTtsKokoroModelConfig() {
        this(null, null, null, null, null, null, null, 0.0f, NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL, null);
    }

    public OfflineTtsKokoroModelConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, float f2) {
        f.e(str, "model");
        f.e(str2, "voices");
        f.e(str3, "tokens");
        f.e(str4, "dataDir");
        f.e(str5, "lexicon");
        f.e(str6, "lang");
        f.e(str7, "dictDir");
        this.model = str;
        this.voices = str2;
        this.tokens = str3;
        this.dataDir = str4;
        this.lexicon = str5;
        this.lang = str6;
        this.dictDir = str7;
        this.lengthScale = f2;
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

    public final String component5() {
        return this.lexicon;
    }

    public final String component6() {
        return this.lang;
    }

    public final String component7() {
        return this.dictDir;
    }

    public final float component8() {
        return this.lengthScale;
    }

    public final OfflineTtsKokoroModelConfig copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, float f2) {
        f.e(str, "model");
        f.e(str2, "voices");
        f.e(str3, "tokens");
        f.e(str4, "dataDir");
        f.e(str5, "lexicon");
        f.e(str6, "lang");
        f.e(str7, "dictDir");
        return new OfflineTtsKokoroModelConfig(str, str2, str3, str4, str5, str6, str7, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsKokoroModelConfig)) {
            return false;
        }
        OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig = (OfflineTtsKokoroModelConfig) obj;
        return f.a(this.model, offlineTtsKokoroModelConfig.model) && f.a(this.voices, offlineTtsKokoroModelConfig.voices) && f.a(this.tokens, offlineTtsKokoroModelConfig.tokens) && f.a(this.dataDir, offlineTtsKokoroModelConfig.dataDir) && f.a(this.lexicon, offlineTtsKokoroModelConfig.lexicon) && f.a(this.lang, offlineTtsKokoroModelConfig.lang) && f.a(this.dictDir, offlineTtsKokoroModelConfig.dictDir) && Float.compare(this.lengthScale, offlineTtsKokoroModelConfig.lengthScale) == 0;
    }

    public final String getDataDir() {
        return this.dataDir;
    }

    public final String getDictDir() {
        return this.dictDir;
    }

    public final String getLang() {
        return this.lang;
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

    public final String getTokens() {
        return this.tokens;
    }

    public final String getVoices() {
        return this.voices;
    }

    public int hashCode() {
        return (((((((((((((this.model.hashCode() * 31) + this.voices.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.dataDir.hashCode()) * 31) + this.lexicon.hashCode()) * 31) + this.lang.hashCode()) * 31) + this.dictDir.hashCode()) * 31) + Float.floatToIntBits(this.lengthScale);
    }

    public final void setDataDir(String str) {
        f.e(str, "<set-?>");
        this.dataDir = str;
    }

    public final void setDictDir(String str) {
        f.e(str, "<set-?>");
        this.dictDir = str;
    }

    public final void setLang(String str) {
        f.e(str, "<set-?>");
        this.lang = str;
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

    public final void setTokens(String str) {
        f.e(str, "<set-?>");
        this.tokens = str;
    }

    public final void setVoices(String str) {
        f.e(str, "<set-?>");
        this.voices = str;
    }

    public String toString() {
        return "OfflineTtsKokoroModelConfig(model=" + this.model + ", voices=" + this.voices + ", tokens=" + this.tokens + ", dataDir=" + this.dataDir + ", lexicon=" + this.lexicon + ", lang=" + this.lang + ", dictDir=" + this.dictDir + ", lengthScale=" + this.lengthScale + ')';
    }

    public /* synthetic */ OfflineTtsKokoroModelConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, float f2, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) == 0 ? str7 : "", (i & 128) != 0 ? 1.0f : f2);
    }
}
