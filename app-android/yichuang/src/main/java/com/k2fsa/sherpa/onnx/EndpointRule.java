package com.k2fsa.sherpa.onnx;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class EndpointRule {
    private float minTrailingSilence;
    private float minUtteranceLength;
    private boolean mustContainNonSilence;

    public EndpointRule(boolean z, float f2, float f3) {
        this.mustContainNonSilence = z;
        this.minTrailingSilence = f2;
        this.minUtteranceLength = f3;
    }

    public static /* synthetic */ EndpointRule copy$default(EndpointRule endpointRule, boolean z, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = endpointRule.mustContainNonSilence;
        }
        if ((i2 & 2) != 0) {
            f2 = endpointRule.minTrailingSilence;
        }
        if ((i2 & 4) != 0) {
            f3 = endpointRule.minUtteranceLength;
        }
        return endpointRule.copy(z, f2, f3);
    }

    public final boolean component1() {
        return this.mustContainNonSilence;
    }

    public final float component2() {
        return this.minTrailingSilence;
    }

    public final float component3() {
        return this.minUtteranceLength;
    }

    public final EndpointRule copy(boolean z, float f2, float f3) {
        return new EndpointRule(z, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndpointRule)) {
            return false;
        }
        EndpointRule endpointRule = (EndpointRule) obj;
        return this.mustContainNonSilence == endpointRule.mustContainNonSilence && Float.compare(this.minTrailingSilence, endpointRule.minTrailingSilence) == 0 && Float.compare(this.minUtteranceLength, endpointRule.minUtteranceLength) == 0;
    }

    public final float getMinTrailingSilence() {
        return this.minTrailingSilence;
    }

    public final float getMinUtteranceLength() {
        return this.minUtteranceLength;
    }

    public final boolean getMustContainNonSilence() {
        return this.mustContainNonSilence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.mustContainNonSilence;
        var r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((r0 * 31) + Float.floatToIntBits(this.minTrailingSilence)) * 31) + Float.floatToIntBits(this.minUtteranceLength);
    }

    public final void setMinTrailingSilence(float f2) {
        this.minTrailingSilence = f2;
    }

    public final void setMinUtteranceLength(float f2) {
        this.minUtteranceLength = f2;
    }

    public final void setMustContainNonSilence(boolean z) {
        this.mustContainNonSilence = z;
    }

    public String toString() {
        return "EndpointRule(mustContainNonSilence=" + this.mustContainNonSilence + ", minTrailingSilence=" + this.minTrailingSilence + ", minUtteranceLength=" + this.minUtteranceLength + ')';
    }
}
