package com.bytedance.lighten.loader;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CustomFrameScheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class f implements com.facebook.fresco.animation.frame.c {
    private final com.facebook.fresco.animation.a.a a;
    private long b;
    private int c;
    private int d;
    private long e;
    private long f;
    private int[] g;

    public f(com.facebook.fresco.animation.a.a aVar, int[] iArr) {
        com.facebook.fresco.animation.a.a aVar2 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = -1L;
        this.c = 0;
        this.d = -1;
        this.e = -1L;
        this.f = -1L;
        this.a = aVar2;
        this.g = iArr;
    }

    @Override // com.facebook.fresco.animation.frame.c
    public int a(long j, long j2) {
        if (!b() && j / a() >= this.a.a()) {
            return -1;
        }
        int b = b(j % a());
        if (this.d == -1 || j2 != this.f) {
            this.e = j;
            this.f = j;
            this.d = b;
            return this.g[b];
        }
        this.f = j;
        if (this.e + a(this.g[r2]) > j) {
            return this.g[this.d];
        }
        this.e = j;
        int i = this.d + 1;
        int[] iArr = this.g;
        if (i >= iArr.length) {
            this.c++;
            i = 0;
        }
        if (this.a.b(iArr[i])) {
            this.d = i;
            return this.g[i];
        }
        return this.g[this.d];
    }

    public long a() {
        long j = this.b;
        if (j != -1) {
            return j;
        }
        this.b = 0L;
        int length = this.g.length;
        for (int i = 0; i < length; i++) {
            this.b += a(this.g[i]);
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
        long a = a(this.g[this.d]);
        long j2 = this.e + a;
        return j2 >= j ? j2 : j + a;
    }

    public boolean b() {
        return this.a.a() == 0;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.a.e();
    }

    int b(long j) {
        int i = 0;
        long j2 = 0;
        do {
            j2 += a(this.g[i]);
            i++;
        } while (j >= j2);
        return i - 1;
    }

    private int a(int i) {
        if (i >= this.a.e()) {
            return this.a.c(0);
        }
        return this.a.c(i);
    }
}
