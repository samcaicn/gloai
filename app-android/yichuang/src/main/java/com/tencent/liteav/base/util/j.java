package com.tencent.liteav.base.util;

import android.os.Looper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class j {
    public final ThreadPoolExecutor a;
    public final CustomHandler b;
    public final Map<Runnable, a> c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class a {
        public final Runnable a;
        public final Runnable b = m.a(this);
        public final long c;

        public a(Runnable runnable, long j) {
            this.a = l.a(this, runnable);
            this.c = j;
        }
    }

    public j() {
        this(60);
    }

    public final void a(Runnable runnable) {
        this.a.execute(runnable);
    }

    public final void b(Runnable runnable) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.a.execute(k.a(runnable, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void c(Runnable runnable) {
        a remove;
        if (runnable == null) {
            return;
        }
        this.a.remove(runnable);
        synchronized (this) {
            remove = this.c.remove(runnable);
        }
        if (remove != null) {
            j.this.b.removeCallbacks(remove.b);
            j.this.a.remove(remove.a);
        }
    }

    public j(int i) {
        this.a = new ThreadPoolExecutor(0, 1, i, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.b = new CustomHandler(Looper.getMainLooper());
        this.c = new HashMap();
    }

    public final void a(Runnable runnable, long j) {
        a aVar = new a(runnable, j);
        synchronized (this) {
            this.c.put(runnable, aVar);
        }
        j.this.b.postDelayed(aVar.b, aVar.c);
    }
}
