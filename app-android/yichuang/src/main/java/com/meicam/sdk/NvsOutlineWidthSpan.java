package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsOutlineWidthSpan extends NvsCaptionSpan {
    private float outlineWidth;

    public NvsOutlineWidthSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_OUTLINE_WIDTH, i, i2);
    }

    public NvsOutlineWidthSpan(int i, int i2, float f2) {
        super(NvsCaptionSpan.SPAN_TYPE_OUTLINE_WIDTH, i, i2);
        this.outlineWidth = f2;
    }

    public float getOutlineWidth() {
        return this.outlineWidth;
    }

    public void setOutlineWidth(float f2) {
        this.outlineWidth = f2;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        return super.toString() + " NvsOutlineWidthSpan{outlineWidth=" + this.outlineWidth + '}';
    }
}
