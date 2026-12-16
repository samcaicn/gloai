package com.ss.android.ugc.aweme.a;

import android.os.Build;
import android.os.Looper;
import android.util.Log;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BaseThreadPoolExecutor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends PThreadPoolExecutor {
    private static volatile Field b;
    private k a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(k kVar, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, "com.byted.broadcast.lite"), (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, "com.byted.broadcast.lite"));
        this.a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(k kVar, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, (BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, "com.byted.broadcast.lite"), (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, "com.byted.broadcast.lite"), (RejectedExecutionHandler) ZeusTransformUtils.wrapperContextForParams(rejectedExecutionHandler, RejectedExecutionHandler.class, "com.byted.broadcast.lite"));
        this.a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k a() {
        return this.a;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (b()) {
            super.execute(new b(runnable2, this));
        } else {
            super.execute(runnable2);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (f.a(this)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if (f.a(this)) {
            return Collections.emptyList();
        }
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), th);
        try {
            if (Looper.myLooper() != null) {
                c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean b() {
        return f.a().b().contains(this.a);
    }

    private void c() {
        try {
            if (b == null) {
                synchronized (a.class) {
                    if (b == null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            b = Thread.class.getDeclaredField("threadLocals");
                        } else {
                            b = Thread.class.getDeclaredField("localValues");
                        }
                        b.setAccessible(true);
                    }
                }
            }
            b.set(Thread.currentThread(), null);
            Log.d("ThreadPool-Executor", "cleanThreadLocals: ");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
