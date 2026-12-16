package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OfflineSpeakerDiarization.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSpeakerDiarizationConfig {
    private FastClusteringConfig clustering;
    private SpeakerEmbeddingExtractorConfig embedding;
    private float minDurationOff;
    private float minDurationOn;
    private OfflineSpeakerSegmentationModelConfig segmentation;

    public OfflineSpeakerDiarizationConfig() {
        this(null, null, null, 0.0f, 0.0f, 31, null);
    }

    public OfflineSpeakerDiarizationConfig(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, FastClusteringConfig fastClusteringConfig, float f2, float f3) {
        f.e(offlineSpeakerSegmentationModelConfig, "segmentation");
        f.e(speakerEmbeddingExtractorConfig, "embedding");
        f.e(fastClusteringConfig, "clustering");
        this.segmentation = offlineSpeakerSegmentationModelConfig;
        this.embedding = speakerEmbeddingExtractorConfig;
        this.clustering = fastClusteringConfig;
        this.minDurationOn = f2;
        this.minDurationOff = f3;
    }

    public static /* synthetic */ OfflineSpeakerDiarizationConfig copy$default(OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig, OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, FastClusteringConfig fastClusteringConfig, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            offlineSpeakerSegmentationModelConfig = offlineSpeakerDiarizationConfig.segmentation;
        }
        if ((i & 2) != 0) {
            speakerEmbeddingExtractorConfig = offlineSpeakerDiarizationConfig.embedding;
        }
        SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig2 = speakerEmbeddingExtractorConfig;
        if ((i & 4) != 0) {
            fastClusteringConfig = offlineSpeakerDiarizationConfig.clustering;
        }
        FastClusteringConfig fastClusteringConfig2 = fastClusteringConfig;
        if ((i & 8) != 0) {
            f2 = offlineSpeakerDiarizationConfig.minDurationOn;
        }
        float f4 = f2;
        if ((i & 16) != 0) {
            f3 = offlineSpeakerDiarizationConfig.minDurationOff;
        }
        return offlineSpeakerDiarizationConfig.copy(offlineSpeakerSegmentationModelConfig, speakerEmbeddingExtractorConfig2, fastClusteringConfig2, f4, f3);
    }

    public final OfflineSpeakerSegmentationModelConfig component1() {
        return this.segmentation;
    }

    public final SpeakerEmbeddingExtractorConfig component2() {
        return this.embedding;
    }

    public final FastClusteringConfig component3() {
        return this.clustering;
    }

    public final float component4() {
        return this.minDurationOn;
    }

    public final float component5() {
        return this.minDurationOff;
    }

    public final OfflineSpeakerDiarizationConfig copy(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, FastClusteringConfig fastClusteringConfig, float f2, float f3) {
        f.e(offlineSpeakerSegmentationModelConfig, "segmentation");
        f.e(speakerEmbeddingExtractorConfig, "embedding");
        f.e(fastClusteringConfig, "clustering");
        return new OfflineSpeakerDiarizationConfig(offlineSpeakerSegmentationModelConfig, speakerEmbeddingExtractorConfig, fastClusteringConfig, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSpeakerDiarizationConfig)) {
            return false;
        }
        OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig = (OfflineSpeakerDiarizationConfig) obj;
        return f.a(this.segmentation, offlineSpeakerDiarizationConfig.segmentation) && f.a(this.embedding, offlineSpeakerDiarizationConfig.embedding) && f.a(this.clustering, offlineSpeakerDiarizationConfig.clustering) && Float.compare(this.minDurationOn, offlineSpeakerDiarizationConfig.minDurationOn) == 0 && Float.compare(this.minDurationOff, offlineSpeakerDiarizationConfig.minDurationOff) == 0;
    }

    public final FastClusteringConfig getClustering() {
        return this.clustering;
    }

    public final SpeakerEmbeddingExtractorConfig getEmbedding() {
        return this.embedding;
    }

    public final float getMinDurationOff() {
        return this.minDurationOff;
    }

    public final float getMinDurationOn() {
        return this.minDurationOn;
    }

    public final OfflineSpeakerSegmentationModelConfig getSegmentation() {
        return this.segmentation;
    }

    public int hashCode() {
        return (((((((this.segmentation.hashCode() * 31) + this.embedding.hashCode()) * 31) + this.clustering.hashCode()) * 31) + Float.floatToIntBits(this.minDurationOn)) * 31) + Float.floatToIntBits(this.minDurationOff);
    }

    public final void setClustering(FastClusteringConfig fastClusteringConfig) {
        f.e(fastClusteringConfig, "<set-?>");
        this.clustering = fastClusteringConfig;
    }

    public final void setEmbedding(SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig) {
        f.e(speakerEmbeddingExtractorConfig, "<set-?>");
        this.embedding = speakerEmbeddingExtractorConfig;
    }

    public final void setMinDurationOff(float f2) {
        this.minDurationOff = f2;
    }

    public final void setMinDurationOn(float f2) {
        this.minDurationOn = f2;
    }

    public final void setSegmentation(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig) {
        f.e(offlineSpeakerSegmentationModelConfig, "<set-?>");
        this.segmentation = offlineSpeakerSegmentationModelConfig;
    }

    public String toString() {
        return "OfflineSpeakerDiarizationConfig(segmentation=" + this.segmentation + ", embedding=" + this.embedding + ", clustering=" + this.clustering + ", minDurationOn=" + this.minDurationOn + ", minDurationOff=" + this.minDurationOff + ')';
    }

    public /* synthetic */ OfflineSpeakerDiarizationConfig(OfflineSpeakerSegmentationModelConfig offlineSpeakerSegmentationModelConfig, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, FastClusteringConfig fastClusteringConfig, float f2, float f3, int i, d dVar) {
        this((i & 1) != 0 ? new OfflineSpeakerSegmentationModelConfig(null, 0, false, null, 15, null) : offlineSpeakerSegmentationModelConfig, (i & 2) != 0 ? new SpeakerEmbeddingExtractorConfig(null, 0, false, null, 15, null) : speakerEmbeddingExtractorConfig, (i & 4) != 0 ? new FastClusteringConfig(0, 0.0f, 3, null) : fastClusteringConfig, (i & 8) != 0 ? 0.2f : f2, (i & 16) != 0 ? 0.5f : f3);
    }
}
