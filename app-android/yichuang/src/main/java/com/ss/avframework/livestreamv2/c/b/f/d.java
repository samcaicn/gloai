package com.ss.avframework.livestreamv2.c.b.f;

/* compiled from: LocalUserInteractConnectionStatisticInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    public long a = 0;
    public long b = 0;
    public long c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f646d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f647e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f648f = 0;

    public void a() {
        if (this.a == 0) {
            this.a = System.currentTimeMillis();
        }
    }

    public void b() {
        if (this.f646d == 0) {
            this.f646d = System.currentTimeMillis();
        }
    }

    public long c() {
        if (this.f647e == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f647e = currentTimeMillis;
            long j = this.f646d;
            if (j != 0) {
                this.f648f = currentTimeMillis - j;
            }
        }
        return this.f648f;
    }
}
