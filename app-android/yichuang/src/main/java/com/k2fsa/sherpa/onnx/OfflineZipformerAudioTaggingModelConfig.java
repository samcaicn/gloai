package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: AudioTagging.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineZipformerAudioTaggingModelConfig {
    private String model;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OfflineZipformerAudioTaggingModelConfig() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.k2fsa.sherpa.onnx.OfflineZipformerAudioTaggingModelConfig.<init>():void");
    }

    public OfflineZipformerAudioTaggingModelConfig(String str) {
        f.e(str, "model");
        this.model = str;
    }

    public static /* synthetic */ OfflineZipformerAudioTaggingModelConfig copy$default(OfflineZipformerAudioTaggingModelConfig offlineZipformerAudioTaggingModelConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineZipformerAudioTaggingModelConfig.model;
        }
        return offlineZipformerAudioTaggingModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OfflineZipformerAudioTaggingModelConfig copy(String str) {
        f.e(str, "model");
        return new OfflineZipformerAudioTaggingModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflineZipformerAudioTaggingModelConfig) && f.a(this.model, ((OfflineZipformerAudioTaggingModelConfig) obj).model);
    }

    public final String getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public final void setModel(String str) {
        f.e(str, "<set-?>");
        this.model = str;
    }

    public String toString() {
        return "OfflineZipformerAudioTaggingModelConfig(model=" + this.model + ')';
    }

    public /* synthetic */ OfflineZipformerAudioTaggingModelConfig(String str, int i, d dVar) {
        this((i & 1) != 0 ? "" : str);
    }
}
