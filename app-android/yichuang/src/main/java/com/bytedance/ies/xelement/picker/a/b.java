package com.bytedance.ies.xelement.picker.a;

/* compiled from: NumericWheelAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements d<Integer> {
    private int a;
    private int b;

    public b(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // com.bytedance.ies.xelement.picker.a.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer b(int i) {
        if (i >= 0 && i < a()) {
            return Integer.valueOf(this.a + i);
        }
        return 0;
    }

    @Override // com.bytedance.ies.xelement.picker.a.d
    public int a() {
        return (this.b - this.a) + 1;
    }
}
