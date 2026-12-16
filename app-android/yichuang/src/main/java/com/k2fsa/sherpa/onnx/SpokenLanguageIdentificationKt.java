package com.k2fsa.sherpa.onnx;

/* compiled from: SpokenLanguageIdentification.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SpokenLanguageIdentificationKt {
    public static final SpokenLanguageIdentificationConfig getSpokenLanguageIdentificationConfig(int i, int i2) {
        if (i == 0) {
            return new SpokenLanguageIdentificationConfig(new SpokenLanguageIdentificationWhisperConfig("sherpa-onnx-whisper-tiny/tiny-encoder.int8.onnx", "sherpa-onnx-whisper-tiny/tiny-decoder.int8.onnx", 0, 4, null), i2, true, null, 8, null);
        }
        if (i != 1) {
            return null;
        }
        return new SpokenLanguageIdentificationConfig(new SpokenLanguageIdentificationWhisperConfig("sherpa-onnx-whisper-base/tiny-encoder.int8.onnx", "sherpa-onnx-whisper-base/tiny-decoder.int8.onnx", 0, 4, null), 1, true, null, 8, null);
    }

    public static /* synthetic */ SpokenLanguageIdentificationConfig getSpokenLanguageIdentificationConfig$default(int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        return getSpokenLanguageIdentificationConfig(i, i2);
    }
}
