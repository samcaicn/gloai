package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.consumer.j;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class z implements Runnable {
    private final j a;

    private z(j jVar) {
        this.a = jVar;
    }

    public static Runnable a(j jVar) {
        return new z(jVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        LiteavLog.i(jVar.a, "resume , current status is " + jVar.p);
        if (jVar.p == j.a.PAUSED) {
            jVar.p = j.a.STARTED;
        }
        jVar.q = false;
    }
}
