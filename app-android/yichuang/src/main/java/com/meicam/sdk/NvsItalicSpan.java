package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsItalicSpan extends NvsCaptionSpan {
    private boolean isItalic;

    public NvsItalicSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_ITALIC, i, i2);
    }

    public NvsItalicSpan(int i, int i2, boolean z) {
        super(NvsCaptionSpan.SPAN_TYPE_ITALIC, i, i2);
        this.isItalic = z;
    }

    public boolean isItalic() {
        return this.isItalic;
    }

    public void setItalic(boolean z) {
        this.isItalic = z;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        return super.toString() + " NvsItalicSpan{isItalic=" + this.isItalic + '}';
    }
}
