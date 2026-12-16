package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineWhisperModelConfig {
    private String decoder;
    private String encoder;
    private String language;
    private int tailPaddings;
    private String task;

    public OfflineWhisperModelConfig() {
        this(null, null, null, null, 0, 31, null);
    }

    public OfflineWhisperModelConfig(String str, String str2, String str3, String str4, int i) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        f.e(str3, "language");
        f.e(str4, "task");
        this.encoder = str;
        this.decoder = str2;
        this.language = str3;
        this.task = str4;
        this.tailPaddings = i;
    }

    public static /* synthetic */ OfflineWhisperModelConfig copy$default(OfflineWhisperModelConfig offlineWhisperModelConfig, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offlineWhisperModelConfig.encoder;
        }
        if ((i2 & 2) != 0) {
            str2 = offlineWhisperModelConfig.decoder;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = offlineWhisperModelConfig.language;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            str4 = offlineWhisperModelConfig.task;
        }
        String str7 = str4;
        if ((i2 & 16) != 0) {
            i = offlineWhisperModelConfig.tailPaddings;
        }
        return offlineWhisperModelConfig.copy(str, str5, str6, str7, i);
    }

    public final String component1() {
        return this.encoder;
    }

    public final String component2() {
        return this.decoder;
    }

    public final String component3() {
        return this.language;
    }

    public final String component4() {
        return this.task;
    }

    public final int component5() {
        return this.tailPaddings;
    }

    public final OfflineWhisperModelConfig copy(String str, String str2, String str3, String str4, int i) {
        f.e(str, "encoder");
        f.e(str2, "decoder");
        f.e(str3, "language");
        f.e(str4, "task");
        return new OfflineWhisperModelConfig(str, str2, str3, str4, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineWhisperModelConfig)) {
            return false;
        }
        OfflineWhisperModelConfig offlineWhisperModelConfig = (OfflineWhisperModelConfig) obj;
        return f.a(this.encoder, offlineWhisperModelConfig.encoder) && f.a(this.decoder, offlineWhisperModelConfig.decoder) && f.a(this.language, offlineWhisperModelConfig.language) && f.a(this.task, offlineWhisperModelConfig.task) && this.tailPaddings == offlineWhisperModelConfig.tailPaddings;
    }

    public final String getDecoder() {
        return this.decoder;
    }

    public final String getEncoder() {
        return this.encoder;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getTailPaddings() {
        return this.tailPaddings;
    }

    public final String getTask() {
        return this.task;
    }

    public int hashCode() {
        return (((((((this.encoder.hashCode() * 31) + this.decoder.hashCode()) * 31) + this.language.hashCode()) * 31) + this.task.hashCode()) * 31) + this.tailPaddings;
    }

    public final void setDecoder(String str) {
        f.e(str, "<set-?>");
        this.decoder = str;
    }

    public final void setEncoder(String str) {
        f.e(str, "<set-?>");
        this.encoder = str;
    }

    public final void setLanguage(String str) {
        f.e(str, "<set-?>");
        this.language = str;
    }

    public final void setTailPaddings(int i) {
        this.tailPaddings = i;
    }

    public final void setTask(String str) {
        f.e(str, "<set-?>");
        this.task = str;
    }

    public String toString() {
        return "OfflineWhisperModelConfig(encoder=" + this.encoder + ", decoder=" + this.decoder + ", language=" + this.language + ", task=" + this.task + ", tailPaddings=" + this.tailPaddings + ')';
    }

    public /* synthetic */ OfflineWhisperModelConfig(String str, String str2, String str3, String str4, int i, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) == 0 ? str2 : "", (i2 & 4) != 0 ? "en" : str3, (i2 & 8) != 0 ? "transcribe" : str4, (i2 & 16) != 0 ? 1000 : i);
    }
}
