package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineTransducerModelConfig {
    private String decoder;
    private String encoder;
    private String joiner;

    public OfflineTransducerModelConfig() {
        this(null, null, null, 7, null);
    }

    public OfflineTransducerModelConfig(String str, String str2, String str3) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        f.e(str3, "joiner");
        this.encoder = str;
        this.decoder = str2;
        this.joiner = str3;
    }

    public static /* synthetic */ OfflineTransducerModelConfig copy$default(OfflineTransducerModelConfig offlineTransducerModelConfig, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineTransducerModelConfig.encoder;
        }
        if ((i & 2) != 0) {
            str2 = offlineTransducerModelConfig.decoder;
        }
        if ((i & 4) != 0) {
            str3 = offlineTransducerModelConfig.joiner;
        }
        return offlineTransducerModelConfig.copy(str, str2, str3);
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

    public final OfflineTransducerModelConfig copy(String str, String str2, String str3) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        f.e(str3, "joiner");
        return new OfflineTransducerModelConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTransducerModelConfig)) {
            return false;
        }
        OfflineTransducerModelConfig offlineTransducerModelConfig = (OfflineTransducerModelConfig) obj;
        return f.a(this.encoder, offlineTransducerModelConfig.encoder) && f.a(this.decoder, offlineTransducerModelConfig.decoder) && f.a(this.joiner, offlineTransducerModelConfig.joiner);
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
        f.e(str, "<set-?>");
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        f.e(str, "<set-?>");
        this.encoder = str;
    }

    public final void setJoiner(String str) {
        f.e(str, "<set-?>");
        this.joiner = str;
    }

    public String toString() {
        return "OfflineTransducerModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", joiner=" + this.joiner + ')';
    }

    public /* synthetic */ OfflineTransducerModelConfig(String str, String str2, String str3, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
