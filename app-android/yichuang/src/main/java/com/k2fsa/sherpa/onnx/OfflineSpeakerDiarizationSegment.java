package com.k2fsa.sherpa.onnx;

/* compiled from: OfflineSpeakerDiarization.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineSpeakerDiarizationSegment {
    private final float end;
    private final int speaker;
    private final float start;

    public OfflineSpeakerDiarizationSegment(float f2, float f3, int i) {
        this.start = f2;
        this.end = f3;
        this.speaker = i;
    }

    public static /* synthetic */ OfflineSpeakerDiarizationSegment copy$default(OfflineSpeakerDiarizationSegment offlineSpeakerDiarizationSegment, float f2, float f3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = offlineSpeakerDiarizationSegment.start;
        }
        if ((i2 & 2) != 0) {
            f3 = offlineSpeakerDiarizationSegment.end;
        }
        if ((i2 & 4) != 0) {
            i = offlineSpeakerDiarizationSegment.speaker;
        }
        return offlineSpeakerDiarizationSegment.copy(f2, f3, i);
    }

    public final float component1() {
        return this.start;
    }

    public final float component2() {
        return this.end;
    }

    public final int component3() {
        return this.speaker;
    }

    public final OfflineSpeakerDiarizationSegment copy(float f2, float f3, int i) {
        return new OfflineSpeakerDiarizationSegment(f2, f3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSpeakerDiarizationSegment)) {
            return false;
        }
        OfflineSpeakerDiarizationSegment offlineSpeakerDiarizationSegment = (OfflineSpeakerDiarizationSegment) obj;
        return Float.compare(this.start, offlineSpeakerDiarizationSegment.start) == 0 && Float.compare(this.end, offlineSpeakerDiarizationSegment.end) == 0 && this.speaker == offlineSpeakerDiarizationSegment.speaker;
    }

    public final float getEnd() {
        return this.end;
    }

    public final int getSpeaker() {
        return this.speaker;
    }

    public final float getStart() {
        return this.start;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.start) * 31) + Float.floatToIntBits(this.end)) * 31) + this.speaker;
    }

    public String toString() {
        return "OfflineSpeakerDiarizationSegment(start=" + this.start + ", end=" + this.end + ", speaker=" + this.speaker + ')';
    }
}
