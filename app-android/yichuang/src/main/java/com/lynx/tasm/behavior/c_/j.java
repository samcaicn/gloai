package com.lynx.tasm.behavior.c_;

/* compiled from: SetAsyncTimingOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j extends h {
    private final String a;
    private final String b;

    public j(String str, String str2) {
        super(16);
        this.a = str;
        this.b = str2;
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public void a(com.lynx.tasm.behavior.m mVar) {
        mVar.a(this.a, System.currentTimeMillis(), this.b);
    }
}
