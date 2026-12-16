package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineFireRedAsrModelConfig {
    private String decoder;
    private String encoder;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OfflineFireRedAsrModelConfig() {
        /*
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.k2fsa.sherpa.onnx.OfflineFireRedAsrModelConfig.<init>():void");
    }

    public OfflineFireRedAsrModelConfig(String str, String str2) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        this.encoder = str;
        this.decoder = str2;
    }

    public static /* synthetic */ OfflineFireRedAsrModelConfig copy$default(OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineFireRedAsrModelConfig.encoder;
        }
        if ((i & 2) != 0) {
            str2 = offlineFireRedAsrModelConfig.decoder;
        }
        return offlineFireRedAsrModelConfig.copy(str, str2);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final OfflineFireRedAsrModelConfig copy(String str, String str2) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        return new OfflineFireRedAsrModelConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineFireRedAsrModelConfig)) {
            return false;
        }
        OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig = (OfflineFireRedAsrModelConfig) obj;
        return f.a(this.encoder, offlineFireRedAsrModelConfig.encoder) && f.a(this.decoder, offlineFireRedAsrModelConfig.decoder);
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
        f.e(str, "<set-?>");
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        f.e(str, "<set-?>");
        this.encoder = str;
    }

    public String toString() {
        return "OfflineFireRedAsrModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ')';
    }

    public /* synthetic */ OfflineFireRedAsrModelConfig(String str, String str2, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
