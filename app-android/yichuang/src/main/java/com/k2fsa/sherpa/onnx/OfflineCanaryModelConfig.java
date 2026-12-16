package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineCanaryModelConfig {
    private String decoder;
    private String encoder;
    private String srcLang;
    private String tgtLang;
    private boolean usePnc;

    public OfflineCanaryModelConfig() {
        this(null, null, null, null, false, 31, null);
    }

    public OfflineCanaryModelConfig(String str, String str2, String str3, String str4, boolean z) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        f.e(str3, "srcLang");
        f.e(str4, "tgtLang");
        this.encoder = str;
        this.decoder = str2;
        this.srcLang = str3;
        this.tgtLang = str4;
        this.usePnc = z;
    }

    public static /* synthetic */ OfflineCanaryModelConfig copy$default(OfflineCanaryModelConfig offlineCanaryModelConfig, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineCanaryModelConfig.encoder;
        }
        if ((i & 2) != 0) {
            str2 = offlineCanaryModelConfig.decoder;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = offlineCanaryModelConfig.srcLang;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = offlineCanaryModelConfig.tgtLang;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            z = offlineCanaryModelConfig.usePnc;
        }
        return offlineCanaryModelConfig.copy(str, str5, str6, str7, z);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final String component3() {
        return this.srcLang;
    }

    public final String component4() {
        return this.tgtLang;
    }

    public final boolean component5() {
        return this.usePnc;
    }

    public final OfflineCanaryModelConfig copy(String str, String str2, String str3, String str4, boolean z) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        f.e(str3, "srcLang");
        f.e(str4, "tgtLang");
        return new OfflineCanaryModelConfig(str, str2, str3, str4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineCanaryModelConfig)) {
            return false;
        }
        OfflineCanaryModelConfig offlineCanaryModelConfig = (OfflineCanaryModelConfig) obj;
        return f.a(this.encoder, offlineCanaryModelConfig.encoder) && f.a(this.decoder, offlineCanaryModelConfig.decoder) && f.a(this.srcLang, offlineCanaryModelConfig.srcLang) && f.a(this.tgtLang, offlineCanaryModelConfig.tgtLang) && this.usePnc == offlineCanaryModelConfig.usePnc;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getSrcLang() {
        return this.srcLang;
    }

    public final String getTgtLang() {
        return this.tgtLang;
    }

    public final boolean getUsePnc() {
        return this.usePnc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.srcLang.hashCode()) * 31) + this.tgtLang.hashCode()) * 31;
        boolean z = this.usePnc;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public final void setDecoder(String str) {
        f.e(str, "<set-?>");
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        f.e(str, "<set-?>");
        this.encoder = str;
    }

    public final void setSrcLang(String str) {
        f.e(str, "<set-?>");
        this.srcLang = str;
    }

    public final void setTgtLang(String str) {
        f.e(str, "<set-?>");
        this.tgtLang = str;
    }

    public final void setUsePnc(boolean z) {
        this.usePnc = z;
    }

    public String toString() {
        return "OfflineCanaryModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", srcLang=" + this.srcLang + ", tgtLang=" + this.tgtLang + ", usePnc=" + this.usePnc + ')';
    }

    public /* synthetic */ OfflineCanaryModelConfig(String str, String str2, String str3, String str4, boolean z, int i, d dVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? "en" : str3, (i & 8) != 0 ? "en" : str4, (i & 16) != 0 ? true : z);
    }
}
