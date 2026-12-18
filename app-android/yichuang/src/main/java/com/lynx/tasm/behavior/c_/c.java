package com.lynx.tasm.behavior.c_;

/* compiled from: FinishLayoutOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c extends h {
    private final long a;
    private final boolean b;
    private final String c;
    private final boolean d;

    public c(long j, boolean z, boolean z2, String str) {
        super(10);
        this.a = j;
        this.b = z;
        this.c = str;
        this.d = z2;
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public void a(com.lynx.tasm.behavior.m mVar) {
        mVar.a(this.a, this.b, this.d, this.c);
    }
}
