package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineModelConfig {
    private String bpeVocab;
    private OfflineCanaryModelConfig canary;
    private boolean debug;
    private OfflineDolphinModelConfig dolphin;
    private OfflineFireRedAsrModelConfig fireRedAsr;
    private String modelType;
    private String modelingUnit;
    private OfflineMoonshineModelConfig moonshine;
    private OfflineNemoEncDecCtcModelConfig nemo;
    private int numThreads;
    private OfflineParaformerModelConfig paraformer;
    private String provider;
    private OfflineSenseVoiceModelConfig senseVoice;
    private String teleSpeech;
    private String tokens;
    private OfflineTransducerModelConfig transducer;
    private OfflineWhisperModelConfig whisper;
    private OfflineZipformerCtcModelConfig zipformerCtc;

    public OfflineModelConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, null, 262143, null);
    }

    public OfflineModelConfig(OfflineTransducerModelConfig offlineTransducerModelConfig, OfflineParaformerModelConfig offlineParaformerModelConfig, OfflineWhisperModelConfig offlineWhisperModelConfig, OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig, OfflineMoonshineModelConfig offlineMoonshineModelConfig, OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig, OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, OfflineDolphinModelConfig offlineDolphinModelConfig, OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig, OfflineCanaryModelConfig offlineCanaryModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, String str6) {
        f.e(offlineTransducerModelConfig, "transducer");
        f.e(offlineParaformerModelConfig, "paraformer");
        f.e(offlineWhisperModelConfig, "whisper");
        f.e(offlineFireRedAsrModelConfig, "fireRedAsr");
        f.e(offlineMoonshineModelConfig, "moonshine");
        f.e(offlineNemoEncDecCtcModelConfig, "nemo");
        f.e(offlineSenseVoiceModelConfig, "senseVoice");
        f.e(offlineDolphinModelConfig, "dolphin");
        f.e(offlineZipformerCtcModelConfig, "zipformerCtc");
        f.e(offlineCanaryModelConfig, "canary");
        f.e(str, "teleSpeech");
        f.e(str2, "provider");
        f.e(str3, "modelType");
        f.e(str4, "tokens");
        f.e(str5, "modelingUnit");
        f.e(str6, "bpeVocab");
        this.transducer = offlineTransducerModelConfig;
        this.paraformer = offlineParaformerModelConfig;
        this.whisper = offlineWhisperModelConfig;
        this.fireRedAsr = offlineFireRedAsrModelConfig;
        this.moonshine = offlineMoonshineModelConfig;
        this.nemo = offlineNemoEncDecCtcModelConfig;
        this.senseVoice = offlineSenseVoiceModelConfig;
        this.dolphin = offlineDolphinModelConfig;
        this.zipformerCtc = offlineZipformerCtcModelConfig;
        this.canary = offlineCanaryModelConfig;
        this.teleSpeech = str;
        this.numThreads = i;
        this.debug = z;
        this.provider = str2;
        this.modelType = str3;
        this.tokens = str4;
        this.modelingUnit = str5;
        this.bpeVocab = str6;
    }

    public final OfflineTransducerModelConfig component1() {
        return this.transducer;
    }

    public final OfflineCanaryModelConfig component10() {
        return this.canary;
    }

    public final String component11() {
        return this.teleSpeech;
    }

    public final int component12() {
        return this.numThreads;
    }

    public final boolean component13() {
        return this.debug;
    }

    public final String component14() {
        return this.provider;
    }

    public final String component15() {
        return this.modelType;
    }

    public final String component16() {
        return this.tokens;
    }

    public final String component17() {
        return this.modelingUnit;
    }

    public final String component18() {
        return this.bpeVocab;
    }

    public final OfflineParaformerModelConfig component2() {
        return this.paraformer;
    }

    public final OfflineWhisperModelConfig component3() {
        return this.whisper;
    }

    public final OfflineFireRedAsrModelConfig component4() {
        return this.fireRedAsr;
    }

    public final OfflineMoonshineModelConfig component5() {
        return this.moonshine;
    }

    public final OfflineNemoEncDecCtcModelConfig component6() {
        return this.nemo;
    }

    public final OfflineSenseVoiceModelConfig component7() {
        return this.senseVoice;
    }

    public final OfflineDolphinModelConfig component8() {
        return this.dolphin;
    }

    public final OfflineZipformerCtcModelConfig component9() {
        return this.zipformerCtc;
    }

    public final OfflineModelConfig copy(OfflineTransducerModelConfig offlineTransducerModelConfig, OfflineParaformerModelConfig offlineParaformerModelConfig, OfflineWhisperModelConfig offlineWhisperModelConfig, OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig, OfflineMoonshineModelConfig offlineMoonshineModelConfig, OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig, OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, OfflineDolphinModelConfig offlineDolphinModelConfig, OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig, OfflineCanaryModelConfig offlineCanaryModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, String str6) {
        f.e(offlineTransducerModelConfig, "transducer");
        f.e(offlineParaformerModelConfig, "paraformer");
        f.e(offlineWhisperModelConfig, "whisper");
        f.e(offlineFireRedAsrModelConfig, "fireRedAsr");
        f.e(offlineMoonshineModelConfig, "moonshine");
        f.e(offlineNemoEncDecCtcModelConfig, "nemo");
        f.e(offlineSenseVoiceModelConfig, "senseVoice");
        f.e(offlineDolphinModelConfig, "dolphin");
        f.e(offlineZipformerCtcModelConfig, "zipformerCtc");
        f.e(offlineCanaryModelConfig, "canary");
        f.e(str, "teleSpeech");
        f.e(str2, "provider");
        f.e(str3, "modelType");
        f.e(str4, "tokens");
        f.e(str5, "modelingUnit");
        f.e(str6, "bpeVocab");
        return new OfflineModelConfig(offlineTransducerModelConfig, offlineParaformerModelConfig, offlineWhisperModelConfig, offlineFireRedAsrModelConfig, offlineMoonshineModelConfig, offlineNemoEncDecCtcModelConfig, offlineSenseVoiceModelConfig, offlineDolphinModelConfig, offlineZipformerCtcModelConfig, offlineCanaryModelConfig, str, i, z, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineModelConfig)) {
            return false;
        }
        OfflineModelConfig offlineModelConfig = (OfflineModelConfig) obj;
        return f.a(this.transducer, offlineModelConfig.transducer) && f.a(this.paraformer, offlineModelConfig.paraformer) && f.a(this.whisper, offlineModelConfig.whisper) && f.a(this.fireRedAsr, offlineModelConfig.fireRedAsr) && f.a(this.moonshine, offlineModelConfig.moonshine) && f.a(this.nemo, offlineModelConfig.nemo) && f.a(this.senseVoice, offlineModelConfig.senseVoice) && f.a(this.dolphin, offlineModelConfig.dolphin) && f.a(this.zipformerCtc, offlineModelConfig.zipformerCtc) && f.a(this.canary, offlineModelConfig.canary) && f.a(this.teleSpeech, offlineModelConfig.teleSpeech) && this.numThreads == offlineModelConfig.numThreads && this.debug == offlineModelConfig.debug && f.a(this.provider, offlineModelConfig.provider) && f.a(this.modelType, offlineModelConfig.modelType) && f.a(this.tokens, offlineModelConfig.tokens) && f.a(this.modelingUnit, offlineModelConfig.modelingUnit) && f.a(this.bpeVocab, offlineModelConfig.bpeVocab);
    }

    public final String getBpeVocab() {
        return this.bpeVocab;
    }

    public final OfflineCanaryModelConfig getCanary() {
        return this.canary;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final OfflineDolphinModelConfig getDolphin() {
        return this.dolphin;
    }

    public final OfflineFireRedAsrModelConfig getFireRedAsr() {
        return this.fireRedAsr;
    }

    public final String getModelType() {
        return this.modelType;
    }

    public final String getModelingUnit() {
        return this.modelingUnit;
    }

    public final OfflineMoonshineModelConfig getMoonshine() {
        return this.moonshine;
    }

    public final OfflineNemoEncDecCtcModelConfig getNemo() {
        return this.nemo;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final OfflineParaformerModelConfig getParaformer() {
        return this.paraformer;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final OfflineSenseVoiceModelConfig getSenseVoice() {
        return this.senseVoice;
    }

    public final String getTeleSpeech() {
        return this.teleSpeech;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final OfflineTransducerModelConfig getTransducer() {
        return this.transducer;
    }

    public final OfflineWhisperModelConfig getWhisper() {
        return this.whisper;
    }

    public final OfflineZipformerCtcModelConfig getZipformerCtc() {
        return this.zipformerCtc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((((((((((((((this.transducer.hashCode() * 31) + this.paraformer.hashCode()) * 31) + this.whisper.hashCode()) * 31) + this.fireRedAsr.hashCode()) * 31) + this.moonshine.hashCode()) * 31) + this.nemo.hashCode()) * 31) + this.senseVoice.hashCode()) * 31) + this.dolphin.hashCode()) * 31) + this.zipformerCtc.hashCode()) * 31) + this.canary.hashCode()) * 31) + this.teleSpeech.hashCode()) * 31) + this.numThreads) * 31;
        boolean z = this.debug;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((((((((hashCode + i) * 31) + this.provider.hashCode()) * 31) + this.modelType.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.modelingUnit.hashCode()) * 31) + this.bpeVocab.hashCode();
    }

    public final void setBpeVocab(String str) {
        f.e(str, "<set-?>");
        this.bpeVocab = str;
    }

    public final void setCanary(OfflineCanaryModelConfig offlineCanaryModelConfig) {
        f.e(offlineCanaryModelConfig, "<set-?>");
        this.canary = offlineCanaryModelConfig;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setDolphin(OfflineDolphinModelConfig offlineDolphinModelConfig) {
        f.e(offlineDolphinModelConfig, "<set-?>");
        this.dolphin = offlineDolphinModelConfig;
    }

    public final void setFireRedAsr(OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig) {
        f.e(offlineFireRedAsrModelConfig, "<set-?>");
        this.fireRedAsr = offlineFireRedAsrModelConfig;
    }

    public final void setModelType(String str) {
        f.e(str, "<set-?>");
        this.modelType = str;
    }

    public final void setModelingUnit(String str) {
        f.e(str, "<set-?>");
        this.modelingUnit = str;
    }

    public final void setMoonshine(OfflineMoonshineModelConfig offlineMoonshineModelConfig) {
        f.e(offlineMoonshineModelConfig, "<set-?>");
        this.moonshine = offlineMoonshineModelConfig;
    }

    public final void setNemo(OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig) {
        f.e(offlineNemoEncDecCtcModelConfig, "<set-?>");
        this.nemo = offlineNemoEncDecCtcModelConfig;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setParaformer(OfflineParaformerModelConfig offlineParaformerModelConfig) {
        f.e(offlineParaformerModelConfig, "<set-?>");
        this.paraformer = offlineParaformerModelConfig;
    }

    public final void setProvider(String str) {
        f.e(str, "<set-?>");
        this.provider = str;
    }

    public final void setSenseVoice(OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig) {
        f.e(offlineSenseVoiceModelConfig, "<set-?>");
        this.senseVoice = offlineSenseVoiceModelConfig;
    }

    public final void setTeleSpeech(String str) {
        f.e(str, "<set-?>");
        this.teleSpeech = str;
    }

    public final void setTokens(String str) {
        f.e(str, "<set-?>");
        this.tokens = str;
    }

    public final void setTransducer(OfflineTransducerModelConfig offlineTransducerModelConfig) {
        f.e(offlineTransducerModelConfig, "<set-?>");
        this.transducer = offlineTransducerModelConfig;
    }

    public final void setWhisper(OfflineWhisperModelConfig offlineWhisperModelConfig) {
        f.e(offlineWhisperModelConfig, "<set-?>");
        this.whisper = offlineWhisperModelConfig;
    }

    public final void setZipformerCtc(OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig) {
        f.e(offlineZipformerCtcModelConfig, "<set-?>");
        this.zipformerCtc = offlineZipformerCtcModelConfig;
    }

    public String toString() {
        return "OfflineModelConfig(transducer=" + this.transducer + ", paraformer=" + this.paraformer + ", whisper=" + this.whisper + ", fireRedAsr=" + this.fireRedAsr + ", moonshine=" + this.moonshine + ", nemo=" + this.nemo + ", senseVoice=" + this.senseVoice + ", dolphin=" + this.dolphin + ", zipformerCtc=" + this.zipformerCtc + ", canary=" + this.canary + ", teleSpeech=" + this.teleSpeech + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ", modelType=" + this.modelType + ", tokens=" + this.tokens + ", modelingUnit=" + this.modelingUnit + ", bpeVocab=" + this.bpeVocab + ')';
    }

    public /* synthetic */ OfflineModelConfig(OfflineTransducerModelConfig offlineTransducerModelConfig, OfflineParaformerModelConfig offlineParaformerModelConfig, OfflineWhisperModelConfig offlineWhisperModelConfig, OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig, OfflineMoonshineModelConfig offlineMoonshineModelConfig, OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig, OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig, OfflineDolphinModelConfig offlineDolphinModelConfig, OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig, OfflineCanaryModelConfig offlineCanaryModelConfig, String str, int i, boolean z, String str2, String str3, String str4, String str5, String str6, int i2, d dVar) {
        this((i2 & 1) != 0 ? new OfflineTransducerModelConfig(null, null, null, 7, null) : offlineTransducerModelConfig, (i2 & 2) != 0 ? new OfflineParaformerModelConfig(null, 1, null) : offlineParaformerModelConfig, (i2 & 4) != 0 ? new OfflineWhisperModelConfig(null, null, null, null, 0, 31, null) : offlineWhisperModelConfig, (i2 & 8) != 0 ? new OfflineFireRedAsrModelConfig(null, null, 3, null) : offlineFireRedAsrModelConfig, (i2 & 16) != 0 ? new OfflineMoonshineModelConfig(null, null, null, null, 15, null) : offlineMoonshineModelConfig, (i2 & 32) != 0 ? new OfflineNemoEncDecCtcModelConfig(null, 1, null) : offlineNemoEncDecCtcModelConfig, (i2 & 64) != 0 ? new OfflineSenseVoiceModelConfig(null, null, false, 7, null) : offlineSenseVoiceModelConfig, (i2 & 128) != 0 ? new OfflineDolphinModelConfig(null, 1, null) : offlineDolphinModelConfig, (i2 & 256) != 0 ? new OfflineZipformerCtcModelConfig(null, 1, null) : offlineZipformerCtcModelConfig, (i2 & 512) != 0 ? new OfflineCanaryModelConfig(null, null, null, null, false, 31, null) : offlineCanaryModelConfig, (i2 & 1024) != 0 ? "" : str, (i2 & 2048) == 0 ? i : 1, (i2 & 4096) != 0 ? false : z, (i2 & 8192) != 0 ? "cpu" : str2, (i2 & 16384) != 0 ? "" : str3, (i2 & 32768) != 0 ? "" : str4, (i2 & 65536) != 0 ? "" : str5, (i2 & 131072) != 0 ? "" : str6);
    }
}
