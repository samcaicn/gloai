package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineSpeechDenoiser.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSpeechDenoiserConfig {
    private OfflineSpeechDenoiserModelConfig model;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OfflineSpeechDenoiserConfig() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.k2fsa.sherpa.onnx.OfflineSpeechDenoiserConfig.<init>():void");
    }

    public OfflineSpeechDenoiserConfig(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig) {
        f.e(offlineSpeechDenoiserModelConfig, "model");
        this.model = offlineSpeechDenoiserModelConfig;
    }

    public static /* synthetic */ OfflineSpeechDenoiserConfig copy$default(OfflineSpeechDenoiserConfig offlineSpeechDenoiserConfig, OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            offlineSpeechDenoiserModelConfig = offlineSpeechDenoiserConfig.model;
        }
        return offlineSpeechDenoiserConfig.copy(offlineSpeechDenoiserModelConfig);
    }

    public final OfflineSpeechDenoiserModelConfig component1() {
        return this.model;
    }

    public final OfflineSpeechDenoiserConfig copy(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig) {
        f.e(offlineSpeechDenoiserModelConfig, "model");
        return new OfflineSpeechDenoiserConfig(offlineSpeechDenoiserModelConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflineSpeechDenoiserConfig) && f.a(this.model, ((OfflineSpeechDenoiserConfig) obj).model);
    }

    public final OfflineSpeechDenoiserModelConfig getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig) {
        f.e(offlineSpeechDenoiserModelConfig, "<set-?>");
        this.model = offlineSpeechDenoiserModelConfig;
    }

    public String toString() {
        return "OfflineSpeechDenoiserConfig(model=" + this.model + ')';
    }

    public /* synthetic */ OfflineSpeechDenoiserConfig(OfflineSpeechDenoiserModelConfig offlineSpeechDenoiserModelConfig, int i, d dVar) {
        this((i & 1) != 0 ? new OfflineSpeechDenoiserModelConfig(null, 0, false, null, 15, null) : offlineSpeechDenoiserModelConfig);
    }
}
