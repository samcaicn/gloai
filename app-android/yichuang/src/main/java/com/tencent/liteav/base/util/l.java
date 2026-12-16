package com.tencent.liteav.base.util;

import com.tencent.liteav.base.util.j;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class l implements Runnable {
    private final j.a a;
    private final Runnable b;

    private l(j.a aVar, Runnable runnable) {
        this.a = aVar;
        this.b = runnable;
    }

    public static Runnable a(j.a aVar, Runnable runnable) {
        return new l(aVar, runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.a aVar = this.a;
        Runnable runnable = this.b;
        runnable.run();
        synchronized (j.this) {
            j.this.c.remove(runnable);
        }
    }
}
