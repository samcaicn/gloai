package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OnlineTransducerModelConfig {
    private String decoder;
    private String encoder;
    private String joiner;

    public OnlineTransducerModelConfig() {
        this(null, null, null, 7, null);
    }

    public OnlineTransducerModelConfig(String str, String str2, String str3) {
        glide.e(str, "encoder");
        glide.e(str2, "decoder");
        glide.e(str3, "joiner");
        this.encoder = str;
        this.decoder = str2;
        this.joiner = str3;
    }

    public /* synthetic */ OnlineTransducerModelConfig(String str, String str2, String str3, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ OnlineTransducerModelConfig copy$default(OnlineTransducerModelConfig onlineTransducerModelConfig, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onlineTransducerModelConfig.encoder;
        }
        if ((i2 & 2) != 0) {
            str2 = onlineTransducerModelConfig.decoder;
        }
        if ((i2 & 4) != 0) {
            str3 = onlineTransducerModelConfig.joiner;
        }
        return onlineTransducerModelConfig.copy(str, str2, str3);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final String component3() {
        return this.joiner;
    }

    public final OnlineTransducerModelConfig copy(String str, String str2, String str3) {
        glide.e(str, "encoder");
        glide.e(str2, "decoder");
        glide.e(str3, "joiner");
        return new OnlineTransducerModelConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineTransducerModelConfig)) {
            return false;
        }
        OnlineTransducerModelConfig onlineTransducerModelConfig = (OnlineTransducerModelConfig) obj;
        return glide.a(this.encoder, onlineTransducerModelConfig.encoder) && glide.a(this.decoder, onlineTransducerModelConfig.decoder) && glide.a(this.joiner, onlineTransducerModelConfig.joiner);
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getJoiner() {
        return this.joiner;
    }

    public int hashCode() {
        return (((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.joiner.hashCode();
    }

    public final void setDecoder(String str) {
        glide.e(str, "<set-?>");
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        glide.e(str, "<set-?>");
        this.encoder = str;
    }

    public final void setJoiner(String str) {
        glide.e(str, "<set-?>");
        this.joiner = str;
    }

    public String toString() {
        return "OnlineTransducerModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", joiner=" + this.joiner + ')';
    }
}
