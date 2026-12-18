package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineRecognizerConfig {
    private float blankPenalty;
    private OnlineCtcFstDecoderConfig ctcFstDecoderConfig;
    private String decodingMethod;
    private boolean enableEndpoint;
    private EndpointConfig endpointConfig;
    private FeatureConfig featConfig;
    private String hotwordsFile;
    private float hotwordsScore;
    private HomophoneReplacerConfig hr;
    private OnlineLMConfig lmConfig;
    private int maxActivePaths;
    private OnlineModelConfig modelConfig;
    private String ruleFars;
    private String ruleFsts;

    public OnlineRecognizerConfig() {
        this(null, null, null, null, null, null, false, null, 0, null, 0.0f, null, null, 0.0f, 16383, null);
    }

    public OnlineRecognizerConfig(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, OnlineLMConfig onlineLMConfig, OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, HomophoneReplacerConfig homophoneReplacerConfig, EndpointConfig endpointConfig, boolean z, String str, int i, String str2, float f2, String str3, String str4, float f3) {
        glide.e(featureConfig, "featConfig");
        glide.e(onlineModelConfig, "modelConfig");
        glide.e(onlineLMConfig, "lmConfig");
        glide.e(onlineCtcFstDecoderConfig, "ctcFstDecoderConfig");
        glide.e(homophoneReplacerConfig, "hr");
        glide.e(endpointConfig, "endpointConfig");
        glide.e(str, "decodingMethod");
        glide.e(str2, "hotwordsFile");
        glide.e(str3, "ruleFsts");
        glide.e(str4, "ruleFars");
        this.featConfig = featureConfig;
        this.modelConfig = onlineModelConfig;
        this.lmConfig = onlineLMConfig;
        this.ctcFstDecoderConfig = onlineCtcFstDecoderConfig;
        this.hr = homophoneReplacerConfig;
        this.endpointConfig = endpointConfig;
        this.enableEndpoint = z;
        this.decodingMethod = str;
        this.maxActivePaths = i;
        this.hotwordsFile = str2;
        this.hotwordsScore = f2;
        this.ruleFsts = str3;
        this.ruleFars = str4;
        this.blankPenalty = f3;
    }

    public /* synthetic */ OnlineRecognizerConfig(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, OnlineLMConfig onlineLMConfig, OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, HomophoneReplacerConfig homophoneReplacerConfig, EndpointConfig endpointConfig, boolean z, String str, int i, String str2, float f2, String str3, String str4, float f3, int i2, d dVar) {
        this((i2 & 1) != 0 ? new FeatureConfig(0, 0, 0.0f, 7, null) : featureConfig, (i2 & 2) != 0 ? new OnlineModelConfig(null, null, null, null, null, 0, false, null, null, null, null, 2047, null) : onlineModelConfig, (i2 & 4) != 0 ? new OnlineLMConfig(null, 0.0f, 3, null) : onlineLMConfig, (i2 & 8) != 0 ? new OnlineCtcFstDecoderConfig(null, 0, 3, null) : onlineCtcFstDecoderConfig, (i2 & 16) != 0 ? new HomophoneReplacerConfig(null, null, null, 7, null) : homophoneReplacerConfig, (i2 & 32) != 0 ? new EndpointConfig(null, null, null, 7, null) : endpointConfig, (i2 & 64) != 0 ? true : z, (i2 & 128) != 0 ? "greedy_search" : str, (i2 & 256) != 0 ? 4 : i, (i2 & 512) != 0 ? "" : str2, (i2 & 1024) != 0 ? 1.5f : f2, (i2 & 2048) != 0 ? "" : str3, (i2 & 4096) == 0 ? str4 : "", (i2 & 8192) == 0 ? f3 : 0.0f);
    }

    public final FeatureConfig component1() {
        return this.featConfig;
    }

    public final String component10() {
        return this.hotwordsFile;
    }

    public final float component11() {
        return this.hotwordsScore;
    }

    public final String component12() {
        return this.ruleFsts;
    }

    public final String component13() {
        return this.ruleFars;
    }

    public final float component14() {
        return this.blankPenalty;
    }

    public final OnlineModelConfig component2() {
        return this.modelConfig;
    }

    public final OnlineLMConfig component3() {
        return this.lmConfig;
    }

    public final OnlineCtcFstDecoderConfig component4() {
        return this.ctcFstDecoderConfig;
    }

    public final HomophoneReplacerConfig component5() {
        return this.hr;
    }

    public final EndpointConfig component6() {
        return this.endpointConfig;
    }

    public final boolean component7() {
        return this.enableEndpoint;
    }

    public final String component8() {
        return this.decodingMethod;
    }

    public final int component9() {
        return this.maxActivePaths;
    }

    public final OnlineRecognizerConfig copy(FeatureConfig featureConfig, OnlineModelConfig onlineModelConfig, OnlineLMConfig onlineLMConfig, OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig, HomophoneReplacerConfig homophoneReplacerConfig, EndpointConfig endpointConfig, boolean z, String str, int i, String str2, float f2, String str3, String str4, float f3) {
        glide.e(featureConfig, "featConfig");
        glide.e(onlineModelConfig, "modelConfig");
        glide.e(onlineLMConfig, "lmConfig");
        glide.e(onlineCtcFstDecoderConfig, "ctcFstDecoderConfig");
        glide.e(homophoneReplacerConfig, "hr");
        glide.e(endpointConfig, "endpointConfig");
        glide.e(str, "decodingMethod");
        glide.e(str2, "hotwordsFile");
        glide.e(str3, "ruleFsts");
        glide.e(str4, "ruleFars");
        return new OnlineRecognizerConfig(featureConfig, onlineModelConfig, onlineLMConfig, onlineCtcFstDecoderConfig, homophoneReplacerConfig, endpointConfig, z, str, i, str2, f2, str3, str4, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineRecognizerConfig)) {
            return false;
        }
        OnlineRecognizerConfig onlineRecognizerConfig = (OnlineRecognizerConfig) obj;
        return glide.a(this.featConfig, onlineRecognizerConfig.featConfig) && glide.a(this.modelConfig, onlineRecognizerConfig.modelConfig) && glide.a(this.lmConfig, onlineRecognizerConfig.lmConfig) && glide.a(this.ctcFstDecoderConfig, onlineRecognizerConfig.ctcFstDecoderConfig) && glide.a(this.hr, onlineRecognizerConfig.hr) && glide.a(this.endpointConfig, onlineRecognizerConfig.endpointConfig) && this.enableEndpoint == onlineRecognizerConfig.enableEndpoint && glide.a(this.decodingMethod, onlineRecognizerConfig.decodingMethod) && this.maxActivePaths == onlineRecognizerConfig.maxActivePaths && glide.a(this.hotwordsFile, onlineRecognizerConfig.hotwordsFile) && Float.compare(this.hotwordsScore, onlineRecognizerConfig.hotwordsScore) == 0 && glide.a(this.ruleFsts, onlineRecognizerConfig.ruleFsts) && glide.a(this.ruleFars, onlineRecognizerConfig.ruleFars) && Float.compare(this.blankPenalty, onlineRecognizerConfig.blankPenalty) == 0;
    }

    public final float getBlankPenalty() {
        return this.blankPenalty;
    }

    public final OnlineCtcFstDecoderConfig getCtcFstDecoderConfig() {
        return this.ctcFstDecoderConfig;
    }

    public final String getDecodingMethod() {
        return this.decodingMethod;
    }

    public final boolean getEnableEndpoint() {
        return this.enableEndpoint;
    }

    public final EndpointConfig getEndpointConfig() {
        return this.endpointConfig;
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

    public final OnlineLMConfig getLmConfig() {
        return this.lmConfig;
    }

    public final int getMaxActivePaths() {
        return this.maxActivePaths;
    }

    public final OnlineModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public final String getRuleFars() {
        return this.ruleFars;
    }

    public final String getRuleFsts() {
        return this.ruleFsts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((this.featConfig.hashCode() * 31) + this.modelConfig.hashCode()) * 31) + this.lmConfig.hashCode()) * 31) + this.ctcFstDecoderConfig.hashCode()) * 31) + this.hr.hashCode()) * 31) + this.endpointConfig.hashCode()) * 31;
        boolean z = this.enableEndpoint;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((((((((((((hashCode + i) * 31) + this.decodingMethod.hashCode()) * 31) + this.maxActivePaths) * 31) + this.hotwordsFile.hashCode()) * 31) + Float.floatToIntBits(this.hotwordsScore)) * 31) + this.ruleFsts.hashCode()) * 31) + this.ruleFars.hashCode()) * 31) + Float.floatToIntBits(this.blankPenalty);
    }

    public final void setBlankPenalty(float f2) {
        this.blankPenalty = f2;
    }

    public final void setCtcFstDecoderConfig(OnlineCtcFstDecoderConfig onlineCtcFstDecoderConfig) {
        glide.e(onlineCtcFstDecoderConfig, "<set-?>");
        this.ctcFstDecoderConfig = onlineCtcFstDecoderConfig;
    }

    public final void setDecodingMethod(String str) {
        glide.e(str, "<set-?>");
        this.decodingMethod = str;
    }

    public final void setEnableEndpoint(boolean z) {
        this.enableEndpoint = z;
    }

    public final void setEndpointConfig(EndpointConfig endpointConfig) {
        glide.e(endpointConfig, "<set-?>");
        this.endpointConfig = endpointConfig;
    }

    public final void setFeatConfig(FeatureConfig featureConfig) {
        glide.e(featureConfig, "<set-?>");
        this.featConfig = featureConfig;
    }

    public final void setHotwordsFile(String str) {
        glide.e(str, "<set-?>");
        this.hotwordsFile = str;
    }

    public final void setHotwordsScore(float f2) {
        this.hotwordsScore = f2;
    }

    public final void setHr(HomophoneReplacerConfig homophoneReplacerConfig) {
        glide.e(homophoneReplacerConfig, "<set-?>");
        this.hr = homophoneReplacerConfig;
    }

    public final void setLmConfig(OnlineLMConfig onlineLMConfig) {
        glide.e(onlineLMConfig, "<set-?>");
        this.lmConfig = onlineLMConfig;
    }

    public final void setMaxActivePaths(int i) {
        this.maxActivePaths = i;
    }

    public final void setModelConfig(OnlineModelConfig onlineModelConfig) {
        glide.e(onlineModelConfig, "<set-?>");
        this.modelConfig = onlineModelConfig;
    }

    public final void setRuleFars(String str) {
        glide.e(str, "<set-?>");
        this.ruleFars = str;
    }

    public final void setRuleFsts(String str) {
        glide.e(str, "<set-?>");
        this.ruleFsts = str;
    }

    public String toString() {
        return "OnlineRecognizerConfig(featConfig=" + this.featConfig + ", modelConfig=" + this.modelConfig + ", lmConfig=" + this.lmConfig + ", ctcFstDecoderConfig=" + this.ctcFstDecoderConfig + ", hr=" + this.hr + ", endpointConfig=" + this.endpointConfig + ", enableEndpoint=" + this.enableEndpoint + ", decodingMethod=" + this.decodingMethod + ", maxActivePaths=" + this.maxActivePaths + ", hotwordsFile=" + this.hotwordsFile + ", hotwordsScore=" + this.hotwordsScore + ", ruleFsts=" + this.ruleFsts + ", ruleFars=" + this.ruleFars + ", blankPenalty=" + this.blankPenalty + ')';
    }
}
