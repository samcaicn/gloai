package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineSpeakerDiarization.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSpeakerSegmentationPyannoteModelConfig {
    private String model;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OfflineSpeakerSegmentationPyannoteModelConfig() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.k2fsa.sherpa.onnx.OfflineSpeakerSegmentationPyannoteModelConfig.<init>():void");
    }

    public OfflineSpeakerSegmentationPyannoteModelConfig(String str) {
        f.e(str, "model");
        this.model = str;
    }

    public static /* synthetic */ OfflineSpeakerSegmentationPyannoteModelConfig copy$default(OfflineSpeakerSegmentationPyannoteModelConfig offlineSpeakerSegmentationPyannoteModelConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineSpeakerSegmentationPyannoteModelConfig.model;
        }
        return offlineSpeakerSegmentationPyannoteModelConfig.copy(str);
    }

    public final String component1() {
        return this.model;
    }

    public final OfflineSpeakerSegmentationPyannoteModelConfig copy(String str) {
        f.e(str, "model");
        return new OfflineSpeakerSegmentationPyannoteModelConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OfflineSpeakerSegmentationPyannoteModelConfig) && f.a(this.model, ((OfflineSpeakerSegmentationPyannoteModelConfig) obj).model);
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
        return "OfflineSpeakerSegmentationPyannoteModelConfig(model=" + this.model + ')';
    }

    public /* synthetic */ OfflineSpeakerSegmentationPyannoteModelConfig(String str, int i, d dVar) {
        this((i & 1) != 0 ? "" : str);
    }
}
