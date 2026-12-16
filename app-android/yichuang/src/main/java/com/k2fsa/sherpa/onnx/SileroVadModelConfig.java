package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: Vad.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SileroVadModelConfig {
    private float maxSpeechDuration;
    private float minSilenceDuration;
    private float minSpeechDuration;
    private String model;
    private float threshold;
    private int windowSize;

    public SileroVadModelConfig() {
        this(null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 63, null);
    }

    public SileroVadModelConfig(String str, float f2, float f3, float f4, int i, float f5) {
        f.e(str, "model");
        this.model = str;
        this.threshold = f2;
        this.minSilenceDuration = f3;
        this.minSpeechDuration = f4;
        this.windowSize = i;
        this.maxSpeechDuration = f5;
    }

    public static /* synthetic */ SileroVadModelConfig copy$default(SileroVadModelConfig sileroVadModelConfig, String str, float f2, float f3, float f4, int i, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sileroVadModelConfig.model;
        }
        if ((i2 & 2) != 0) {
            f2 = sileroVadModelConfig.threshold;
        }
        float f6 = f2;
        if ((i2 & 4) != 0) {
            f3 = sileroVadModelConfig.minSilenceDuration;
        }
        float f7 = f3;
        if ((i2 & 8) != 0) {
            f4 = sileroVadModelConfig.minSpeechDuration;
        }
        float f8 = f4;
        if ((i2 & 16) != 0) {
            i = sileroVadModelConfig.windowSize;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            f5 = sileroVadModelConfig.maxSpeechDuration;
        }
        return sileroVadModelConfig.copy(str, f6, f7, f8, i3, f5);
    }

    public final String component1() {
        return this.model;
    }

    public final float component2() {
        return this.threshold;
    }

    public final float component3() {
        return this.minSilenceDuration;
    }

    public final float component4() {
        return this.minSpeechDuration;
    }

    public final int component5() {
        return this.windowSize;
    }

    public final float component6() {
        return this.maxSpeechDuration;
    }

    public final SileroVadModelConfig copy(String str, float f2, float f3, float f4, int i, float f5) {
        f.e(str, "model");
        return new SileroVadModelConfig(str, f2, f3, f4, i, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SileroVadModelConfig)) {
            return false;
        }
        SileroVadModelConfig sileroVadModelConfig = (SileroVadModelConfig) obj;
        return f.a(this.model, sileroVadModelConfig.model) && Float.compare(this.threshold, sileroVadModelConfig.threshold) == 0 && Float.compare(this.minSilenceDuration, sileroVadModelConfig.minSilenceDuration) == 0 && Float.compare(this.minSpeechDuration, sileroVadModelConfig.minSpeechDuration) == 0 && this.windowSize == sileroVadModelConfig.windowSize && Float.compare(this.maxSpeechDuration, sileroVadModelConfig.maxSpeechDuration) == 0;
    }

    public final float getMaxSpeechDuration() {
        return this.maxSpeechDuration;
    }

    public final float getMinSilenceDuration() {
        return this.minSilenceDuration;
    }

    public final float getMinSpeechDuration() {
        return this.minSpeechDuration;
    }

    public final String getModel() {
        return this.model;
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public final int getWindowSize() {
        return this.windowSize;
    }

    public int hashCode() {
        return (((((((((this.model.hashCode() * 31) + Float.floatToIntBits(this.threshold)) * 31) + Float.floatToIntBits(this.minSilenceDuration)) * 31) + Float.floatToIntBits(this.minSpeechDuration)) * 31) + this.windowSize) * 31) + Float.floatToIntBits(this.maxSpeechDuration);
    }

    public final void setMaxSpeechDuration(float f2) {
        this.maxSpeechDuration = f2;
    }

    public final void setMinSilenceDuration(float f2) {
        this.minSilenceDuration = f2;
    }

    public final void setMinSpeechDuration(float f2) {
        this.minSpeechDuration = f2;
    }

    public final void setModel(String str) {
        f.e(str, "<set-?>");
        this.model = str;
    }

    public final void setThreshold(float f2) {
        this.threshold = f2;
    }

    public final void setWindowSize(int i) {
        this.windowSize = i;
    }

    public String toString() {
        return "SileroVadModelConfig(model=" + this.model + ", threshold=" + this.threshold + ", minSilenceDuration=" + this.minSilenceDuration + ", minSpeechDuration=" + this.minSpeechDuration + ", windowSize=" + this.windowSize + ", maxSpeechDuration=" + this.maxSpeechDuration + ')';
    }

    public /* synthetic */ SileroVadModelConfig(String str, float f2, float f3, float f4, int i, float f5, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0.5f : f2, (i2 & 4) != 0 ? 0.25f : f3, (i2 & 8) == 0 ? f4 : 0.25f, (i2 & 16) != 0 ? 512 : i, (i2 & 32) != 0 ? 5.0f : f5);
    }
}
