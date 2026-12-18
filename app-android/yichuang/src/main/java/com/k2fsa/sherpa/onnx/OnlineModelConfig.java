package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bi;
import com.umeng.analytics.pro.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineModelConfig {
    private String bpeVocab;
    private boolean debug;
    private String modelType;
    private String modelingUnit;
    private OnlineNeMoCtcModelConfig neMoCtc;
    private int numThreads;
    private OnlineParaformerModelConfig paraformer;
    private String provider;
    private String tokens;
    private OnlineTransducerModelConfig transducer;
    private OnlineZipformer2CtcModelConfig zipformer2Ctc;

    public OnlineModelConfig() {
        this(null, null, null, null, null, 0, false, null, null, null, null, 2047, null);
    }

    public OnlineModelConfig(OnlineTransducerModelConfig onlineTransducerModelConfig, OnlineParaformerModelConfig onlineParaformerModelConfig, OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, String str, int i2, boolean z, String str2, String str3, String str4, String str5) {
        glide.e(onlineTransducerModelConfig, "transducer");
        glide.e(onlineParaformerModelConfig, "paraformer");
        glide.e(onlineZipformer2CtcModelConfig, "zipformer2Ctc");
        glide.e(onlineNeMoCtcModelConfig, "neMoCtc");
        glide.e(str, "tokens");
        glide.e(str2, d.M);
        glide.e(str3, "modelType");
        glide.e(str4, "modelingUnit");
        glide.e(str5, "bpeVocab");
        this.transducer = onlineTransducerModelConfig;
        this.paraformer = onlineParaformerModelConfig;
        this.zipformer2Ctc = onlineZipformer2CtcModelConfig;
        this.neMoCtc = onlineNeMoCtcModelConfig;
        this.tokens = str;
        this.numThreads = i2;
        this.debug = z;
        this.provider = str2;
        this.modelType = str3;
        this.modelingUnit = str4;
        this.bpeVocab = str5;
    }

    public /* synthetic */ OnlineModelConfig(OnlineTransducerModelConfig onlineTransducerModelConfig, OnlineParaformerModelConfig onlineParaformerModelConfig, OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, String str, int i2, boolean z, String str2, String str3, String str4, String str5, int i3, l.m.b.d dVar) {
        this((i3 & 1) != 0 ? new OnlineTransducerModelConfig(null, null, null, 7, null) : onlineTransducerModelConfig, (i3 & 2) != 0 ? new OnlineParaformerModelConfig(null, null, 3, null) : onlineParaformerModelConfig, (i3 & 4) != 0 ? new OnlineZipformer2CtcModelConfig(null, 1, null) : onlineZipformer2CtcModelConfig, (i3 & 8) != 0 ? new OnlineNeMoCtcModelConfig(null, 1, null) : onlineNeMoCtcModelConfig, (i3 & 16) != 0 ? "" : str, (i3 & 32) == 0 ? i2 : 1, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? bi.w : str2, (i3 & 256) != 0 ? "" : str3, (i3 & 512) != 0 ? "" : str4, (i3 & 1024) == 0 ? str5 : "");
    }

    public final OnlineTransducerModelConfig component1() {
        return this.transducer;
    }

    public final String component10() {
        return this.modelingUnit;
    }

    public final String component11() {
        return this.bpeVocab;
    }

    public final OnlineParaformerModelConfig component2() {
        return this.paraformer;
    }

    public final OnlineZipformer2CtcModelConfig component3() {
        return this.zipformer2Ctc;
    }

    public final OnlineNeMoCtcModelConfig component4() {
        return this.neMoCtc;
    }

    public final String component5() {
        return this.tokens;
    }

    public final int component6() {
        return this.numThreads;
    }

    public final boolean component7() {
        return this.debug;
    }

    public final String component8() {
        return this.provider;
    }

    public final String component9() {
        return this.modelType;
    }

    public final OnlineModelConfig copy(OnlineTransducerModelConfig onlineTransducerModelConfig, OnlineParaformerModelConfig onlineParaformerModelConfig, OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig, OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig, String str, int i2, boolean z, String str2, String str3, String str4, String str5) {
        glide.e(onlineTransducerModelConfig, "transducer");
        glide.e(onlineParaformerModelConfig, "paraformer");
        glide.e(onlineZipformer2CtcModelConfig, "zipformer2Ctc");
        glide.e(onlineNeMoCtcModelConfig, "neMoCtc");
        glide.e(str, "tokens");
        glide.e(str2, d.M);
        glide.e(str3, "modelType");
        glide.e(str4, "modelingUnit");
        glide.e(str5, "bpeVocab");
        return new OnlineModelConfig(onlineTransducerModelConfig, onlineParaformerModelConfig, onlineZipformer2CtcModelConfig, onlineNeMoCtcModelConfig, str, i2, z, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineModelConfig)) {
            return false;
        }
        OnlineModelConfig onlineModelConfig = (OnlineModelConfig) obj;
        return glide.a(this.transducer, onlineModelConfig.transducer) && glide.a(this.paraformer, onlineModelConfig.paraformer) && glide.a(this.zipformer2Ctc, onlineModelConfig.zipformer2Ctc) && glide.a(this.neMoCtc, onlineModelConfig.neMoCtc) && glide.a(this.tokens, onlineModelConfig.tokens) && this.numThreads == onlineModelConfig.numThreads && this.debug == onlineModelConfig.debug && glide.a(this.provider, onlineModelConfig.provider) && glide.a(this.modelType, onlineModelConfig.modelType) && glide.a(this.modelingUnit, onlineModelConfig.modelingUnit) && glide.a(this.bpeVocab, onlineModelConfig.bpeVocab);
    }

    public final String getBpeVocab() {
        return this.bpeVocab;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final String getModelType() {
        return this.modelType;
    }

    public final String getModelingUnit() {
        return this.modelingUnit;
    }

    public final OnlineNeMoCtcModelConfig getNeMoCtc() {
        return this.neMoCtc;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final OnlineParaformerModelConfig getParaformer() {
        return this.paraformer;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getTokens() {
        return this.tokens;
    }

    public final OnlineTransducerModelConfig getTransducer() {
        return this.transducer;
    }

    public final OnlineZipformer2CtcModelConfig getZipformer2Ctc() {
        return this.zipformer2Ctc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((this.transducer.hashCode() * 31) + this.paraformer.hashCode()) * 31) + this.zipformer2Ctc.hashCode()) * 31) + this.neMoCtc.hashCode()) * 31) + this.tokens.hashCode()) * 31) + this.numThreads) * 31;
        boolean z = this.debug;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return ((((((((hashCode + i2) * 31) + this.provider.hashCode()) * 31) + this.modelType.hashCode()) * 31) + this.modelingUnit.hashCode()) * 31) + this.bpeVocab.hashCode();
    }

    public final void setBpeVocab(String str) {
        glide.e(str, "<set-?>");
        this.bpeVocab = str;
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setModelType(String str) {
        glide.e(str, "<set-?>");
        this.modelType = str;
    }

    public final void setModelingUnit(String str) {
        glide.e(str, "<set-?>");
        this.modelingUnit = str;
    }

    public final void setNeMoCtc(OnlineNeMoCtcModelConfig onlineNeMoCtcModelConfig) {
        glide.e(onlineNeMoCtcModelConfig, "<set-?>");
        this.neMoCtc = onlineNeMoCtcModelConfig;
    }

    public final void setNumThreads(int i2) {
        this.numThreads = i2;
    }

    public final void setParaformer(OnlineParaformerModelConfig onlineParaformerModelConfig) {
        glide.e(onlineParaformerModelConfig, "<set-?>");
        this.paraformer = onlineParaformerModelConfig;
    }

    public final void setProvider(String str) {
        glide.e(str, "<set-?>");
        this.provider = str;
    }

    public final void setTokens(String str) {
        glide.e(str, "<set-?>");
        this.tokens = str;
    }

    public final void setTransducer(OnlineTransducerModelConfig onlineTransducerModelConfig) {
        glide.e(onlineTransducerModelConfig, "<set-?>");
        this.transducer = onlineTransducerModelConfig;
    }

    public final void setZipformer2Ctc(OnlineZipformer2CtcModelConfig onlineZipformer2CtcModelConfig) {
        glide.e(onlineZipformer2CtcModelConfig, "<set-?>");
        this.zipformer2Ctc = onlineZipformer2CtcModelConfig;
    }

    public String toString() {
        return "OnlineModelConfig(transducer=" + ((Object) this.transducer) + ", paraformer=" + ((Object) this.paraformer) + ", zipformer2Ctc=" + ((Object) this.zipformer2Ctc) + ", neMoCtc=" + ((Object) this.neMoCtc) + ", tokens=" + this.tokens + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ", modelType=" + this.modelType + ", modelingUnit=" + this.modelingUnit + ", bpeVocab=" + this.bpeVocab + ')';
    }
}
