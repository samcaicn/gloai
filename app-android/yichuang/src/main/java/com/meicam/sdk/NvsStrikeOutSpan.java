package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsStrikeOutSpan extends NvsCaptionSpan {
    private boolean isStrikeOut;

    public NvsStrikeOutSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_STRIKEOUT, i, i2);
    }

    public NvsStrikeOutSpan(int i, int i2, boolean z) {
        super(NvsCaptionSpan.SPAN_TYPE_STRIKEOUT, i, i2);
        this.isStrikeOut = z;
    }

    public boolean isStrikeOut() {
        return this.isStrikeOut;
    }

    public void setStrikeOut(boolean z) {
        this.isStrikeOut = z;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        return super.toString() + " NvsStrikeOutSpan{isStrikeOut=" + this.isStrikeOut + '}';
    }
}
