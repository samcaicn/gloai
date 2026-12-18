package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineParaformerModelConfig {
    private String decoder;
    private String encoder;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineParaformerModelConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public OnlineParaformerModelConfig(String str, String str2) {
        glide.e(str, "encoder");
        glide.e(str2, "decoder");
        this.encoder = str;
        this.decoder = str2;
    }

    public /* synthetic */ OnlineParaformerModelConfig(String str, String str2, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ OnlineParaformerModelConfig copy$default(OnlineParaformerModelConfig onlineParaformerModelConfig, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onlineParaformerModelConfig.encoder;
        }
        if ((i2 & 2) != 0) {
            str2 = onlineParaformerModelConfig.decoder;
        }
        return onlineParaformerModelConfig.copy(str, str2);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final OnlineParaformerModelConfig copy(String str, String str2) {
        glide.e(str, "encoder");
        glide.e(str2, "decoder");
        return new OnlineParaformerModelConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineParaformerModelConfig)) {
            return false;
        }
        OnlineParaformerModelConfig onlineParaformerModelConfig = (OnlineParaformerModelConfig) obj;
        return glide.a(this.encoder, onlineParaformerModelConfig.encoder) && glide.a(this.decoder, onlineParaformerModelConfig.decoder);
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public int hashCode() {
        return (this.encoder.hashCode() * 31) + this.decoder.hashCode();
    }

    public final void setDecoder(String str) {
        glide.e(str, "<set-?>");
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        glide.e(str, "<set-?>");
        this.encoder = str;
    }

    public String toString() {
        return "OnlineParaformerModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ')';
    }
}
