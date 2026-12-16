package com.k2fsa.sherpa.onnx;

import l.m.b.d;

/* compiled from: FeatureConfig.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class FeatureConfig {
    private float dither;
    private int featureDim;
    private int sampleRate;

    public FeatureConfig() {
        this(0, 0, 0.0f, 7, null);
    }

    public FeatureConfig(int i2, int i3, float f2) {
        this.sampleRate = i2;
        this.featureDim = i3;
        this.dither = f2;
    }

    public /* synthetic */ FeatureConfig(int i2, int i3, float f2, int i4, d dVar) {
        this((i4 & 1) != 0 ? 16000 : i2, (i4 & 2) != 0 ? 80 : i3, (i4 & 4) != 0 ? 0.0f : f2);
    }

    public static /* synthetic */ FeatureConfig copy$default(FeatureConfig featureConfig, int i2, int i3, float f2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = featureConfig.sampleRate;
        }
        if ((i4 & 2) != 0) {
            i3 = featureConfig.featureDim;
        }
        if ((i4 & 4) != 0) {
            f2 = featureConfig.dither;
        }
        return featureConfig.copy(i2, i3, f2);
    }

    public final int component1() {
        return this.sampleRate;
    }

    public final int component2() {
        return this.featureDim;
    }

    public final float component3() {
        return this.dither;
    }

    public final FeatureConfig copy(int i2, int i3, float f2) {
        return new FeatureConfig(i2, i3, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureConfig)) {
            return false;
        }
        FeatureConfig featureConfig = (FeatureConfig) obj;
        return this.sampleRate == featureConfig.sampleRate && this.featureDim == featureConfig.featureDim && Float.compare(this.dither, featureConfig.dither) == 0;
    }

    public final float getDither() {
        return this.dither;
    }

    public final int getFeatureDim() {
        return this.featureDim;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        return (((this.sampleRate * 31) + this.featureDim) * 31) + Float.floatToIntBits(this.dither);
    }

    public final void setDither(float f2) {
        this.dither = f2;
    }

    public final void setFeatureDim(int i2) {
        this.featureDim = i2;
    }

    public final void setSampleRate(int i2) {
        this.sampleRate = i2;
    }

    public String toString() {
        return "FeatureConfig(sampleRate=" + this.sampleRate + ", featureDim=" + this.featureDim + ", dither=" + this.dither + ')';
    }
}
