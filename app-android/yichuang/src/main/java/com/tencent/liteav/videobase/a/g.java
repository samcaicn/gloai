package com.tencent.liteav.videobase.a;

import java.util.concurrent.CountDownLatch;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class g implements Runnable {
    private final Runnable a;
    private final CountDownLatch b;

    private g(Runnable runnable, CountDownLatch countDownLatch) {
        this.a = runnable;
        this.b = countDownLatch;
    }

    public static Runnable a(Runnable runnable, CountDownLatch countDownLatch) {
        return new g(runnable, countDownLatch);
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.lambda$runOnDrawAndWaitDone$4(this.a, this.b);
    }
}
