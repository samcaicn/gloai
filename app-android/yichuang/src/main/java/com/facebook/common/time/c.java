package com.facebook.common.time;

/* compiled from: SystemClock.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements a {
    private static final c a = new c();

    private c() {
    }

    public static c b() {
        return a;
    }

    @Override // com.facebook.common.time.a
    public long a() {
        return System.currentTimeMillis();
    }
}
