package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.consumer.j;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class y implements Runnable {
    private final j a;

    private y(j jVar) {
        this.a = jVar;
    }

    public static Runnable a(j jVar) {
        return new y(jVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        LiteavLog.i(jVar.a, "pause , current status is " + jVar.p);
        if (jVar.p == j.a.STARTED) {
            jVar.w.a();
            jVar.p = j.a.PAUSED;
        }
        jVar.q = true;
    }
}
