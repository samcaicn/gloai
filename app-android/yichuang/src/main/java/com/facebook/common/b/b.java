package com.facebook.common.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ConstrainedExecutorService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends AbstractExecutorService {
    private static final Class<?> a = b.class;
    private final String b;
    private final Executor c;
    private volatile int d;
    private final BlockingQueue<Runnable> e;
    private final a f;
    private final AtomicInteger g;
    private final AtomicInteger h;

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    public b(String str, int i, Executor executor, BlockingQueue<Runnable> blockingQueue) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        BlockingQueue<Runnable> blockingQueue2 = (BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i <= 0) {
            throw new IllegalArgumentException("max concurrency must be > 0");
        }
        this.b = str;
        this.c = executor2;
        this.d = i;
        this.e = blockingQueue2;
        this.f = new a();
        this.g = new AtomicInteger(0);
        this.h = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Objects.requireNonNull(runnable2, "runnable parameter is null");
        if (!this.e.offer(runnable2)) {
            throw new RejectedExecutionException(this.b + " queue is full, size=" + this.e.size());
        }
        int size = this.e.size();
        int i = this.h.get();
        if (size > i && this.h.compareAndSet(i, size)) {
            com.facebook.common.d.a.a(a, "%s: max pending work in queue = %d", this.b, Integer.valueOf(size));
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int i = this.g.get();
        while (i < this.d) {
            int i2 = i + 1;
            if (this.g.compareAndSet(i, i2)) {
                com.facebook.common.d.a.a(a, "%s: starting worker %d of %d", this.b, Integer.valueOf(i2), Integer.valueOf(this.d));
                this.c.execute(this.f);
                return;
            } else {
                com.facebook.common.d.a.a(a, "%s: race in startWorkerIfNeeded; retrying", this.b);
                i = this.g.get();
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConstrainedExecutorService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(b.this.e.poll(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (runnable == null) {
                    com.facebook.common.d.a.a((Class<?>) b.a, "%s: Worker has nothing to run", b.this.b);
                } else {
                    runnable.run();
                }
                int decrementAndGet = b.this.g.decrementAndGet();
                if (!b.this.e.isEmpty()) {
                    b.this.b();
                } else {
                    com.facebook.common.d.a.a((Class<?>) b.a, "%s: worker finished; %d workers left", b.this.b, Integer.valueOf(decrementAndGet));
                }
            } catch (Throwable th) {
                int decrementAndGet2 = b.this.g.decrementAndGet();
                if (!b.this.e.isEmpty()) {
                    b.this.b();
                } else {
                    com.facebook.common.d.a.a((Class<?>) b.a, "%s: worker finished; %d workers left", b.this.b, Integer.valueOf(decrementAndGet2));
                }
                throw th;
            }
        }
    }
}
