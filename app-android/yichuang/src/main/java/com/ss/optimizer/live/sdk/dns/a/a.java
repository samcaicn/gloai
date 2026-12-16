package com.ss.optimizer.live.sdk.dns.a;

/* compiled from: PingItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    public final int a;
    public final long b;
    public final float c;

    public a(int i, long j, float f2) {
        this.a = i;
        this.b = j;
        this.c = f2;
    }

    public String toString() {
        return "{\"Seq\":" + this.a + ",\"TTL\":" + this.b + ",\"Time\":" + this.c + "}";
    }
}
