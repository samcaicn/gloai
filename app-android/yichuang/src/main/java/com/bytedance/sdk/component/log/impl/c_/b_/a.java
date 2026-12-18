package com.bytedance.sdk.component.log.impl.c_.b_;

/* compiled from: PolicyConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    final int a;
    final int b;

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    a(int i, int i2, long j) {
        if (i2 < i) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.a = i;
        this.b = i2;
    }

    public static a c() {
        return new a(1, 100, 172800000L);
    }
}
