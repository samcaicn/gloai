package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsColorSpan extends NvsCaptionSpan {
    private float b;
    private float g;
    private float r;

    public NvsColorSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_COLOR, i, i2);
        this.r = 1.0f;
        this.g = 1.0f;
        this.b = 1.0f;
    }

    public NvsColorSpan(int i, int i2, float f2, float f3, float f4) {
        super(NvsCaptionSpan.SPAN_TYPE_COLOR, i, i2);
        this.r = 1.0f;
        this.g = 1.0f;
        this.b = 1.0f;
        this.r = f2;
        this.g = f3;
        this.b = f4;
    }

    public float getB() {
        return this.b;
    }

    public float getG() {
        return this.g;
    }

    public float getR() {
        return this.r;
    }

    public void setB(float f2) {
        this.b = f2;
    }

    public void setG(float f2) {
        this.g = f2;
    }

    public void setR(float f2) {
        this.r = f2;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        return super.toString() + " NvsColorSpan{r=" + this.r + ", g=" + this.g + ", b=" + this.b + '}';
    }
}
