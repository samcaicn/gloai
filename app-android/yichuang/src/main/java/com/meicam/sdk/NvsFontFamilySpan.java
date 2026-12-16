package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsFontFamilySpan extends NvsCaptionSpan {
    private String fontFamily;

    public NvsFontFamilySpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_FONT_FAMILY, i, i2);
    }

    public NvsFontFamilySpan(int i, int i2, String str) {
        super(NvsCaptionSpan.SPAN_TYPE_FONT_FAMILY, i, i2);
        this.fontFamily = str;
    }

    public String getFontFamily() {
        return this.fontFamily;
    }

    public void setFontFamily(String str) {
        this.fontFamily = str;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        return super.toString() + " NvsFontFamilySpan{fontFamily='" + this.fontFamily + "'}";
    }
}
