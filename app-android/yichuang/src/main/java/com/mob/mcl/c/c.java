package com.mob.mcl.c;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c implements Future<e> {
    public final CountDownLatch a = new CountDownLatch(1);
    public final AtomicReference<e> b = new AtomicReference<>();

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e get() {
        this.a.await();
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e get(long j, TimeUnit timeUnit) {
        if (this.a.await(j, timeUnit)) {
            return this.b.get();
        }
        throw new TimeoutException("tcp get msg timeout");
    }

    public void a(e eVar) {
        synchronized (this.a) {
            this.b.set(eVar);
            this.a.countDown();
        }
    }
}
