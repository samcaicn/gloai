package com.k2fsa.sherpa.onnx;

import l.m.b.f;

/* compiled from: OfflineSpeechDenoiser.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class DenoisedAudio {
    private final int sampleRate;
    private final float[] samples;

    public DenoisedAudio(float[] fArr, int i) {
        f.e(fArr, "samples");
        this.samples = fArr;
        this.sampleRate = i;
    }

    private final native boolean saveImpl(String str, float[] fArr, int i);

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final float[] getSamples() {
        return this.samples;
    }

    public final boolean save(String str) {
        f.e(str, "filename");
        return saveImpl(str, this.samples, this.sampleRate);
    }
}
