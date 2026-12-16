package com.k2fsa.sherpa.onnx;

import l.m.b.d;

/* compiled from: OfflineSpeakerDiarization.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class FastClusteringConfig {
    private int numClusters;
    private float threshold;

    public FastClusteringConfig() {
        this(0, 0.0f, 3, null);
    }

    public FastClusteringConfig(int i, float f2) {
        this.numClusters = i;
        this.threshold = f2;
    }

    public static /* synthetic */ FastClusteringConfig copy$default(FastClusteringConfig fastClusteringConfig, int i, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = fastClusteringConfig.numClusters;
        }
        if ((i2 & 2) != 0) {
            f2 = fastClusteringConfig.threshold;
        }
        return fastClusteringConfig.copy(i, f2);
    }

    public final int component1() {
        return this.numClusters;
    }

    public final float component2() {
        return this.threshold;
    }

    public final FastClusteringConfig copy(int i, float f2) {
        return new FastClusteringConfig(i, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FastClusteringConfig)) {
            return false;
        }
        FastClusteringConfig fastClusteringConfig = (FastClusteringConfig) obj;
        return this.numClusters == fastClusteringConfig.numClusters && Float.compare(this.threshold, fastClusteringConfig.threshold) == 0;
    }

    public final int getNumClusters() {
        return this.numClusters;
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public int hashCode() {
        return (this.numClusters * 31) + Float.floatToIntBits(this.threshold);
    }

    public final void setNumClusters(int i) {
        this.numClusters = i;
    }

    public final void setThreshold(float f2) {
        this.threshold = f2;
    }

    public String toString() {
        return "FastClusteringConfig(numClusters=" + this.numClusters + ", threshold=" + this.threshold + ')';
    }

    public /* synthetic */ FastClusteringConfig(int i, float f2, int i2, d dVar) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? 0.5f : f2);
    }
}
