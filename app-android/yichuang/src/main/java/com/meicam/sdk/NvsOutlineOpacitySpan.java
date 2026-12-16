package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsOutlineOpacitySpan extends NvsCaptionSpan {
    private float opacity;

    public NvsOutlineOpacitySpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_OUTLINE_OPACITY, i, i2);
    }

    public NvsOutlineOpacitySpan(int i, int i2, float f2) {
        super(NvsCaptionSpan.SPAN_TYPE_OUTLINE_OPACITY, i, i2);
        this.opacity = f2;
    }

    public float getOpacity() {
        return this.opacity;
    }

    public void setOpacity(float f2) {
        this.opacity = f2;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        return super.toString() + " NvsOutlineOpacitySpan{opacity=" + this.opacity + '}';
    }
}
