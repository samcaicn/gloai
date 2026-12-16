package com.k2fsa.sherpa.onnx;

/* compiled from: Vad.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class VadKt {
    public static final VadModelConfig getVadModelConfig(int i) {
        if (i == 0) {
            return new VadModelConfig(new SileroVadModelConfig("silero_vad.onnx", 0.5f, 0.25f, 0.25f, 512, 0.0f, 32, null), null, 16000, 1, "cpu", false, 34, null);
        }
        if (i != 1) {
            return null;
        }
        return new VadModelConfig(null, new TenVadModelConfig("ten-vad.onnx", 0.5f, 0.25f, 0.25f, 256, 0.0f, 32, null), 16000, 1, "cpu", false, 33, null);
    }
}
