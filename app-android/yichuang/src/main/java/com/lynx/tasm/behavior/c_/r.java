package com.lynx.tasm.behavior.c_;

/* compiled from: UpdateViewExtraDataOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class r extends f {
    private final Object a;
    private boolean b;

    public r(int i, Object obj) {
        super(i, 7);
        this.b = false;
        this.a = obj;
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public void a(com.lynx.tasm.behavior.m mVar) {
        if (this.b) {
            return;
        }
        mVar.a(b(), this.a);
        this.b = true;
    }
}
