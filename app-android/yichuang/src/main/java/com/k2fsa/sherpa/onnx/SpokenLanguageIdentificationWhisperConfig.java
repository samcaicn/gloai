package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: SpokenLanguageIdentification.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpokenLanguageIdentificationWhisperConfig {
    private String decoder;
    private String encoder;
    private int tailPaddings;

    public SpokenLanguageIdentificationWhisperConfig() {
        this(null, null, 0, 7, null);
    }

    public SpokenLanguageIdentificationWhisperConfig(String str, String str2, int i) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        this.encoder = str;
        this.decoder = str2;
        this.tailPaddings = i;
    }

    public static /* synthetic */ SpokenLanguageIdentificationWhisperConfig copy$default(SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = spokenLanguageIdentificationWhisperConfig.encoder;
        }
        if ((i2 & 2) != 0) {
            str2 = spokenLanguageIdentificationWhisperConfig.decoder;
        }
        if ((i2 & 4) != 0) {
            i = spokenLanguageIdentificationWhisperConfig.tailPaddings;
        }
        return spokenLanguageIdentificationWhisperConfig.copy(str, str2, i);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final int component3() {
        return this.tailPaddings;
    }

    public final SpokenLanguageIdentificationWhisperConfig copy(String str, String str2, int i) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        return new SpokenLanguageIdentificationWhisperConfig(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpokenLanguageIdentificationWhisperConfig)) {
            return false;
        }
        SpokenLanguageIdentificationWhisperConfig spokenLanguageIdentificationWhisperConfig = (SpokenLanguageIdentificationWhisperConfig) obj;
        return f.a(this.encoder, spokenLanguageIdentificationWhisperConfig.encoder) && f.a(this.decoder, spokenLanguageIdentificationWhisperConfig.decoder) && this.tailPaddings == spokenLanguageIdentificationWhisperConfig.tailPaddings;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final int getTailPaddings() {
        return this.tailPaddings;
    }

    public int hashCode() {
        return (((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.tailPaddings;
    }

    public final void setDecoder(String str) {
        f.e(str, "<set-?>");
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        f.e(str, "<set-?>");
        this.encoder = str;
    }

    public final void setTailPaddings(int i) {
        this.tailPaddings = i;
    }

    public String toString() {
        return "SpokenLanguageIdentificationWhisperConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", tailPaddings=" + this.tailPaddings + ')';
    }

    public /* synthetic */ SpokenLanguageIdentificationWhisperConfig(String str, String str2, int i, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? -1 : i);
    }
}
