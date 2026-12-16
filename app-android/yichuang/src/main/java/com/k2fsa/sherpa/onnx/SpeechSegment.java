package com.k2fsa.sherpa.onnx;

import l.m.b.f;

/* compiled from: Vad.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpeechSegment {
    private final float[] samples;
    private final int start;

    public SpeechSegment(int i, float[] fArr) {
        f.e(fArr, "samples");
        this.start = i;
        this.samples = fArr;
    }

    public final float[] getSamples() {
        return this.samples;
    }

    public final int getStart() {
        return this.start;
    }
}
