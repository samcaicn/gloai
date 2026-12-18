package com.lynx.tasm.behavior.c_;

/* compiled from: SetTimingOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l extends h {
    private final String a;
    private final long b;
    private final String c;

    public l(String str, long j, String str2) {
        super(15);
        this.a = str;
        this.b = j;
        this.c = str2;
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public void a(com.lynx.tasm.behavior.m mVar) {
        mVar.a(this.a, this.b, this.c);
    }
}
