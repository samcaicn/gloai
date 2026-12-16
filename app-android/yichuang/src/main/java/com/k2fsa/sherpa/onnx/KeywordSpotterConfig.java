package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: KeywordSpotter.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class KeywordSpotterConfig {
    private FeatureConfig featConfig;
    private String keywordsFile;
    private float keywordsScore;
    private float keywordsThreshold;
    private int maxActivePaths;
    private OnlineModelConfig modelConfig;
    private int numTrailingBlanks;

    public KeywordSpotterConfig() {
        this(null, null, 0, null, 0.0f, 0.0f, 0, 127, null);
    }

    public KeywordSpotterConfig(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, int i, String str, float f2, float f3, int i2) {
        f.e(featureConfig, "featConfig");
        f.e(onlineModelConfig, "modelConfig");
        f.e(str, "keywordsFile");
        this.featConfig = featureConfig;
        this.modelConfig = onlineModelConfig;
        this.maxActivePaths = i;
        this.keywordsFile = str;
        this.keywordsScore = f2;
        this.keywordsThreshold = f3;
        this.numTrailingBlanks = i2;
    }

    public static /* synthetic */ KeywordSpotterConfig copy$default(KeywordSpotterConfig keywordSpotterConfig, FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, int i, String str, float f2, float f3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            featureConfig = keywordSpotterConfig.featConfig;
        }
        if ((i3 & 2) != 0) {
            onlineModelConfig = keywordSpotterConfig.modelConfig;
        }
        OnlineModelConfig onlineModelConfig2 = onlineModelConfig;
        if ((i3 & 4) != 0) {
            i = keywordSpotterConfig.maxActivePaths;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            str = keywordSpotterConfig.keywordsFile;
        }
        String str2 = str;
        if ((i3 & 16) != 0) {
            f2 = keywordSpotterConfig.keywordsScore;
        }
        float f4 = f2;
        if ((i3 & 32) != 0) {
            f3 = keywordSpotterConfig.keywordsThreshold;
        }
        float f5 = f3;
        if ((i3 & 64) != 0) {
            i2 = keywordSpotterConfig.numTrailingBlanks;
        }
        return keywordSpotterConfig.copy(featureConfig, onlineModelConfig2, i4, str2, f4, f5, i2);
    }

    public final FeatureConfig component1() {
        return this.featConfig;
    }

    public final OnlineModelConfig component2() {
        return this.modelConfig;
    }

    public final int component3() {
        return this.maxActivePaths;
    }

    public final String component4() {
        return this.keywordsFile;
    }

    public final float component5() {
        return this.keywordsScore;
    }

    public final float component6() {
        return this.keywordsThreshold;
    }

    public final int component7() {
        return this.numTrailingBlanks;
    }

    public final KeywordSpotterConfig copy(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, int i, String str, float f2, float f3, int i2) {
        f.e(featureConfig, "featConfig");
        f.e(onlineModelConfig, "modelConfig");
        f.e(str, "keywordsFile");
        return new KeywordSpotterConfig(featureConfig, onlineModelConfig, i, str, f2, f3, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeywordSpotterConfig)) {
            return false;
        }
        KeywordSpotterConfig keywordSpotterConfig = (KeywordSpotterConfig) obj;
        return f.a(this.featConfig, keywordSpotterConfig.featConfig) && f.a(this.modelConfig, keywordSpotterConfig.modelConfig) && this.maxActivePaths == keywordSpotterConfig.maxActivePaths && f.a(this.keywordsFile, keywordSpotterConfig.keywordsFile) && Float.compare(this.keywordsScore, keywordSpotterConfig.keywordsScore) == 0 && Float.compare(this.keywordsThreshold, keywordSpotterConfig.keywordsThreshold) == 0 && this.numTrailingBlanks == keywordSpotterConfig.numTrailingBlanks;
    }

    public final FeatureConfig getFeatConfig() {
        return this.featConfig;
    }

    public final String getKeywordsFile() {
        return this.keywordsFile;
    }

    public final float getKeywordsScore() {
        return this.keywordsScore;
    }

    public final float getKeywordsThreshold() {
        return this.keywordsThreshold;
    }

    public final int getMaxActivePaths() {
        return this.maxActivePaths;
    }

    public final OnlineModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public final int getNumTrailingBlanks() {
        return this.numTrailingBlanks;
    }

    public int hashCode() {
        return (((((((((((this.featConfig.hashCode() * 31) + this.modelConfig.hashCode()) * 31) + this.maxActivePaths) * 31) + this.keywordsFile.hashCode()) * 31) + Float.floatToIntBits(this.keywordsScore)) * 31) + Float.floatToIntBits(this.keywordsThreshold)) * 31) + this.numTrailingBlanks;
    }

    public final void setFeatConfig(FeatureConfig featureConfig) {
        f.e(featureConfig, "<set-?>");
        this.featConfig = featureConfig;
    }

    public final void setKeywordsFile(String str) {
        f.e(str, "<set-?>");
        this.keywordsFile = str;
    }

    public final void setKeywordsScore(float f2) {
        this.keywordsScore = f2;
    }

    public final void setKeywordsThreshold(float f2) {
        this.keywordsThreshold = f2;
    }

    public final void setMaxActivePaths(int i) {
        this.maxActivePaths = i;
    }

    public final void setModelConfig(OnlineModelConfig onlineModelConfig) {
        f.e(onlineModelConfig, "<set-?>");
        this.modelConfig = onlineModelConfig;
    }

    public final void setNumTrailingBlanks(int i) {
        this.numTrailingBlanks = i;
    }

    public String toString() {
        return "KeywordSpotterConfig(featConfig=" + this.featConfig + ", modelConfig=" + this.modelConfig + ", maxActivePaths=" + this.maxActivePaths + ", keywordsFile=" + this.keywordsFile + ", keywordsScore=" + this.keywordsScore + ", keywordsThreshold=" + this.keywordsThreshold + ", numTrailingBlanks=" + this.numTrailingBlanks + ')';
    }

    public /* synthetic */ KeywordSpotterConfig(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, int i, String str, float f2, float f3, int i2, int i3, d dVar) {
        this((i3 & 1) != 0 ? new FeatureConfig(0, 0, 0.0f, 7, null) : featureConfig, (i3 & 2) != 0 ? new OnlineModelConfig(null, null, null, null, null, 0, false, null, null, null, null, 2047, null) : onlineModelConfig, (i3 & 4) != 0 ? 4 : i, (i3 & 8) != 0 ? "keywords.txt" : str, (i3 & 16) != 0 ? 1.5f : f2, (i3 & 32) != 0 ? 0.25f : f3, (i3 & 64) != 0 ? 2 : i2);
    }
}
