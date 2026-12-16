package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineRecognizerConfig {
    private float blankPenalty;
    private String decodingMethod;
    private FeatureConfig featConfig;
    private String hotwordsFile;
    private float hotwordsScore;
    private HomophoneReplacerConfig hr;
    private int maxActivePaths;
    private OfflineModelConfig modelConfig;
    private String ruleFars;
    private String ruleFsts;

    public OfflineRecognizerConfig() {
        this(null, null, null, null, 0, null, 0.0f, null, null, 0.0f, 1023, null);
    }

    public OfflineRecognizerConfig(FeatureConfig featureConfig, OfflineModelConfig offlineModelConfig, HomophoneReplacerConfig homophoneReplacerConfig, String str, int i, String str2, float f2, String str3, String str4, float f3) {
        f.e(featureConfig, "featConfig");
        f.e(offlineModelConfig, "modelConfig");
        f.e(homophoneReplacerConfig, "hr");
        f.e(str, "decodingMethod");
        f.e(str2, "hotwordsFile");
        f.e(str3, "ruleFsts");
        f.e(str4, "ruleFars");
        this.featConfig = featureConfig;
        this.modelConfig = offlineModelConfig;
        this.hr = homophoneReplacerConfig;
        this.decodingMethod = str;
        this.maxActivePaths = i;
        this.hotwordsFile = str2;
        this.hotwordsScore = f2;
        this.ruleFsts = str3;
        this.ruleFars = str4;
        this.blankPenalty = f3;
    }

    public final FeatureConfig component1() {
        return this.featConfig;
    }

    public final float component10() {
        return this.blankPenalty;
    }

    public final OfflineModelConfig component2() {
        return this.modelConfig;
    }

    public final HomophoneReplacerConfig component3() {
        return this.hr;
    }

    public final String component4() {
        return this.decodingMethod;
    }

    public final int component5() {
        return this.maxActivePaths;
    }

    public final String component6() {
        return this.hotwordsFile;
    }

    public final float component7() {
        return this.hotwordsScore;
    }

    public final String component8() {
        return this.ruleFsts;
    }

    public final String component9() {
        return this.ruleFars;
    }

    public final OfflineRecognizerConfig copy(FeatureConfig featureConfig, OfflineModelConfig offlineModelConfig, HomophoneReplacerConfig homophoneReplacerConfig, String str, int i, String str2, float f2, String str3, String str4, float f3) {
        f.e(featureConfig, "featConfig");
        f.e(offlineModelConfig, "modelConfig");
        f.e(homophoneReplacerConfig, "hr");
        f.e(str, "decodingMethod");
        f.e(str2, "hotwordsFile");
        f.e(str3, "ruleFsts");
        f.e(str4, "ruleFars");
        return new OfflineRecognizerConfig(featureConfig, offlineModelConfig, homophoneReplacerConfig, str, i, str2, f2, str3, str4, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineRecognizerConfig)) {
            return false;
        }
        OfflineRecognizerConfig offlineRecognizerConfig = (OfflineRecognizerConfig) obj;
        return f.a(this.featConfig, offlineRecognizerConfig.featConfig) && f.a(this.modelConfig, offlineRecognizerConfig.modelConfig) && f.a(this.hr, offlineRecognizerConfig.hr) && f.a(this.decodingMethod, offlineRecognizerConfig.decodingMethod) && this.maxActivePaths == offlineRecognizerConfig.maxActivePaths && f.a(this.hotwordsFile, offlineRecognizerConfig.hotwordsFile) && Float.compare(this.hotwordsScore, offlineRecognizerConfig.hotwordsScore) == 0 && f.a(this.ruleFsts, offlineRecognizerConfig.ruleFsts) && f.a(this.ruleFars, offlineRecognizerConfig.ruleFars) && Float.compare(this.blankPenalty, offlineRecognizerConfig.blankPenalty) == 0;
    }

    public final float getBlankPenalty() {
        return this.blankPenalty;
    }

    public final String getDecodingMethod() {
        return this.decodingMethod;
    }

    public final FeatureConfig getFeatConfig() {
        return this.featConfig;
    }

    public final String getHotwordsFile() {
        return this.hotwordsFile;
    }

    public final float getHotwordsScore() {
        return this.hotwordsScore;
    }

    public final HomophoneReplacerConfig getHr() {
        return this.hr;
    }

    public final int getMaxActivePaths() {
        return this.maxActivePaths;
    }

    public final OfflineModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public final String getRuleFars() {
        return this.ruleFars;
    }

    public final String getRuleFsts() {
        return this.ruleFsts;
    }

    public int hashCode() {
        return (((((((((((((((((this.featConfig.hashCode() * 31) + this.modelConfig.hashCode()) * 31) + this.hr.hashCode()) * 31) + this.decodingMethod.hashCode()) * 31) + this.maxActivePaths) * 31) + this.hotwordsFile.hashCode()) * 31) + Float.floatToIntBits(this.hotwordsScore)) * 31) + this.ruleFsts.hashCode()) * 31) + this.ruleFars.hashCode()) * 31) + Float.floatToIntBits(this.blankPenalty);
    }

    public final void setBlankPenalty(float f2) {
        this.blankPenalty = f2;
    }

    public final void setDecodingMethod(String str) {
        f.e(str, "<set-?>");
        this.decodingMethod = str;
    }

    public final void setFeatConfig(FeatureConfig featureConfig) {
        f.e(featureConfig, "<set-?>");
        this.featConfig = featureConfig;
    }

    public final void setHotwordsFile(String str) {
        f.e(str, "<set-?>");
        this.hotwordsFile = str;
    }

    public final void setHotwordsScore(float f2) {
        this.hotwordsScore = f2;
    }

    public final void setHr(HomophoneReplacerConfig homophoneReplacerConfig) {
        f.e(homophoneReplacerConfig, "<set-?>");
        this.hr = homophoneReplacerConfig;
    }

    public final void setMaxActivePaths(int i) {
        this.maxActivePaths = i;
    }

    public final void setModelConfig(OfflineModelConfig offlineModelConfig) {
        f.e(offlineModelConfig, "<set-?>");
        this.modelConfig = offlineModelConfig;
    }

    public final void setRuleFars(String str) {
        f.e(str, "<set-?>");
        this.ruleFars = str;
    }

    public final void setRuleFsts(String str) {
        f.e(str, "<set-?>");
        this.ruleFsts = str;
    }

    public String toString() {
        return "OfflineRecognizerConfig(featConfig=" + this.featConfig + ", modelConfig=" + this.modelConfig + ", hr=" + this.hr + ", decodingMethod=" + this.decodingMethod + ", maxActivePaths=" + this.maxActivePaths + ", hotwordsFile=" + this.hotwordsFile + ", hotwordsScore=" + this.hotwordsScore + ", ruleFsts=" + this.ruleFsts + ", ruleFars=" + this.ruleFars + ", blankPenalty=" + this.blankPenalty + ')';
    }

    public /* synthetic */ OfflineRecognizerConfig(FeatureConfig featureConfig, OfflineModelConfig offlineModelConfig, HomophoneReplacerConfig homophoneReplacerConfig, String str, int i, String str2, float f2, String str3, String str4, float f3, int i2, d dVar) {
        this((i2 & 1) != 0 ? new FeatureConfig(0, 0, 0.0f, 7, null) : featureConfig, (i2 & 2) != 0 ? new OfflineModelConfig(null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, null, 262143, null) : offlineModelConfig, (i2 & 4) != 0 ? new HomophoneReplacerConfig(null, null, null, 7, null) : homophoneReplacerConfig, (i2 & 8) != 0 ? "greedy_search" : str, (i2 & 16) != 0 ? 4 : i, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? 1.5f : f2, (i2 & 128) != 0 ? "" : str3, (i2 & 256) == 0 ? str4 : "", (i2 & 512) != 0 ? 0.0f : f3);
    }
}
