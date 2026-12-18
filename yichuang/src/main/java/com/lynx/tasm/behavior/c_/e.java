package com.lynx.tasm.behavior.c_;

/* compiled from: InsertOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class e extends n {
    private final int a;
    private final int b;

    public e(int i, int i2, int i3) {
        super(i2, 2);
        this.a = i;
        this.b = i3;
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public void a(com.lynx.tasm.behavior.m mVar) {
        mVar.insert(this.a, b(), this.b);
    }
}
