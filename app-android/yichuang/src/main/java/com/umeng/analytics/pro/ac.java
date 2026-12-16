package com.umeng.analytics.pro;

/* compiled from: DelayedStartCondition.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ac implements aa {
    private long a;

    public ac(long j) {
        this.a = 0L;
        this.a = j;
    }

    @Override // com.umeng.analytics.pro.aa
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.aa
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.aa
    public long c() {
        return this.a;
    }
}
