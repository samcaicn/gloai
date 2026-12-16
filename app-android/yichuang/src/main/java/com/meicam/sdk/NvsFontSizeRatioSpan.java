package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsFontSizeRatioSpan extends NvsCaptionSpan {
    private float fontSizeRatio;

    public NvsFontSizeRatioSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_FONT_SIZE_RATIO, i, i2);
    }

    public NvsFontSizeRatioSpan(int i, int i2, float f2) {
        super(NvsCaptionSpan.SPAN_TYPE_FONT_SIZE_RATIO, i, i2);
        this.fontSizeRatio = f2;
    }

    public float getFontSizeRatio() {
        return this.fontSizeRatio;
    }

    public void setFontSizeRatio(float f2) {
        this.fontSizeRatio = f2;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        return super.toString() + " NvsFontSizeRatioSpan{fontSizeRatio=" + this.fontSizeRatio + '}';
    }
}
