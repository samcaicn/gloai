package com.facebook.fresco.animation.frame;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SmoothSlidingFrameScheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements c {
    private final com.facebook.fresco.animation.a.a a;
    private long b;
    private int c;
    private int d;
    private long e;
    private long f;

    public d(com.facebook.fresco.animation.a.a aVar) {
        com.facebook.fresco.animation.a.a aVar2 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = -1L;
        this.c = 0;
        this.d = -1;
        this.e = -1L;
        this.f = -1L;
        this.a = aVar2;
    }

    @Override // com.facebook.fresco.animation.frame.c
    public int a(long j, long j2) {
        long a = a();
        if (a == 0) {
            return -1;
        }
        if (!b() && j / a >= this.a.a()) {
            return -1;
        }
        int b = b(j % a);
        if (this.d == -1 || j2 != this.f) {
            this.e = j;
            this.f = j;
            this.d = b;
            return b;
        }
        this.f = j;
        if (this.e + this.a.c(r1) > j) {
            return this.d;
        }
        this.e = j;
        int i = this.d + 1;
        if (i >= this.a.e()) {
            this.c++;
            i = 0;
        }
        if (this.a.b(i)) {
            this.d = i;
            return i;
        }
        return this.d;
    }

    public long a() {
        long j = this.b;
        if (j != -1) {
            return j;
        }
        this.b = 0L;
        int e = this.a.e();
        for (int i = 0; i < e; i++) {
            this.b += this.a.c(i);
        }
        return this.b;
    }

    @Override // com.facebook.fresco.animation.frame.c
    public long a(long j) {
        if (a() == 0) {
            return -1L;
        }
        if (!b() && this.c >= this.a.a()) {
            return -1L;
        }
        long c = this.a.c(this.d);
        long j2 = this.e + c;
        return j2 >= j ? j2 : j + c;
    }

    public boolean b() {
        return this.a.a() == 0;
    }

    int b(long j) {
        int i = 0;
        long j2 = 0;
        do {
            j2 += this.a.c(i);
            i++;
        } while (j >= j2);
        return i - 1;
    }
}
