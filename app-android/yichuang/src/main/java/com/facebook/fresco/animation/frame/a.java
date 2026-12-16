package com.facebook.fresco.animation.frame;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DropFramesFrameScheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements c {
    private final com.facebook.fresco.animation.a.d a;
    private long b;

    public a(com.facebook.fresco.animation.a.d dVar) {
        com.facebook.fresco.animation.a.d dVar2 = (com.facebook.fresco.animation.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.fresco.animation.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = -1L;
        this.a = dVar2;
    }

    @Override // com.facebook.fresco.animation.frame.c
    public int a(long j, long j2) {
        if (b() || j / a() < this.a.a()) {
            return b(j % a());
        }
        return -1;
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
        long a = a();
        long j2 = 0;
        if (a == 0) {
            return -1L;
        }
        if (!b() && j / a() >= this.a.a()) {
            return -1L;
        }
        long j3 = j % a;
        int e = this.a.e();
        for (int i = 0; i < e && j2 <= j3; i++) {
            j2 += this.a.c(i);
        }
        return j + (j2 - j3);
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
