package com.ss.android.ugc.bytex.pthread.base.proxy;

import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.BlockingQueueProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadFactoryProxy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB;\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fBE\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fBE\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012BO\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0014J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0006\u0010\u001a\u001a\u00020\u0017J\u0012\u0010\u001b\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u001d"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/proxy/PThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "corePoolSize", "", "maximumPoolSize", "keepAliveTime", "", "unit", "Ljava/util/concurrent/TimeUnit;", "workQueue", "Ljava/util/concurrent/BlockingQueue;", "Ljava/lang/Runnable;", "(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", "(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V", "handler", "Ljava/util/concurrent/RejectedExecutionHandler;", "(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/RejectedExecutionHandler;)V", "(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;Ljava/util/concurrent/RejectedExecutionHandler;)V", "allowCoreThreadTimeOut", "", "value", "", "finalize", "getQueue", "isWorkQueueEmpty", "setThreadFactory", "Companion", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PThreadPoolExecutor extends ThreadPoolExecutor {
    public static final String TAG = "PThreadPoolExecutor";

    public PThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) BlockingQueueProxy.INSTANCE.proxy((BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, "com.byted.broadcast.lite")), ThreadFactoryProxy.INSTANCE.proxy(Executors.defaultThreadFactory(), 2));
        if (allowsCoreThreadTimeOut() || !SuperThreadPool.INSTANCE.getAllowAllCoreThreadTimeOut()) {
            return;
        }
        setKeepAliveTime(RangesKt.coerceAtLeast(Math.max(30L, getKeepAliveTime(TimeUnit.SECONDS)), 1L), TimeUnit.SECONDS);
        try {
            allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PThreadPoolExecutor(int r11, int r12, long r13, java.util.concurrent.TimeUnit r15, java.util.concurrent.BlockingQueue<java.lang.Runnable> r16, java.util.concurrent.RejectedExecutionHandler r17) {
        /*
            r10 = this;
            r9 = r10
            java.lang.Class<java.util.concurrent.BlockingQueue> r0 = java.util.concurrent.BlockingQueue.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r16
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            java.util.concurrent.BlockingQueue r0 = (java.util.concurrent.BlockingQueue) r0
            java.lang.Class<java.util.concurrent.RejectedExecutionHandler> r2 = java.util.concurrent.RejectedExecutionHandler.class
            r3 = r17
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r2, r1)
            r8 = r1
            java.util.concurrent.RejectedExecutionHandler r8 = (java.util.concurrent.RejectedExecutionHandler) r8
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.BlockingQueueProxy$Companion r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.BlockingQueueProxy.INSTANCE
            java.util.concurrent.BlockingQueue r6 = r1.proxy(r0)
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadFactoryProxy$Companion r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadFactoryProxy.INSTANCE
            java.util.concurrent.ThreadFactory r1 = java.util.concurrent.Executors.defaultThreadFactory()
            r2 = 2
            java.util.concurrent.ThreadFactory r7 = r0.proxy(r1, r2)
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r15
            r0.<init>(r1, r2, r3, r5, r6, r7, r8)
            boolean r0 = r10.allowsCoreThreadTimeOut()
            if (r0 != 0) goto L5a
            com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool r0 = com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool.INSTANCE
            boolean r0 = r0.getAllowAllCoreThreadTimeOut()
            if (r0 == 0) goto L5a
            r0 = 30
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            long r2 = r10.getKeepAliveTime(r2)
            long r0 = java.lang.Math.max(r0, r2)
            r2 = 1
            long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            r10.setKeepAliveTime(r0, r2)
            r0 = 1
            r10.allowCoreThreadTimeOut(r0)     // Catch: java.lang.Throwable -> L5a
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor.<init>(int, int, long, java.util.concurrent.TimeUnit, java.util.concurrent.BlockingQueue, java.util.concurrent.RejectedExecutionHandler):void");
    }

    public PThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) BlockingQueueProxy.INSTANCE.proxy((BlockingQueue) ZeusTransformUtils.wrapperContextForParams(blockingQueue, BlockingQueue.class, "com.byted.broadcast.lite")), ThreadFactoryProxy.INSTANCE.proxy((ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, "com.byted.broadcast.lite"), 2));
        if (allowsCoreThreadTimeOut() || !SuperThreadPool.INSTANCE.getAllowAllCoreThreadTimeOut()) {
            return;
        }
        setKeepAliveTime(RangesKt.coerceAtLeast(Math.max(30L, getKeepAliveTime(TimeUnit.SECONDS)), 1L), TimeUnit.SECONDS);
        try {
            allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PThreadPoolExecutor(int r11, int r12, long r13, java.util.concurrent.TimeUnit r15, java.util.concurrent.BlockingQueue<java.lang.Runnable> r16, java.util.concurrent.ThreadFactory r17, java.util.concurrent.RejectedExecutionHandler r18) {
        /*
            r10 = this;
            r9 = r10
            java.lang.Class<java.util.concurrent.BlockingQueue> r0 = java.util.concurrent.BlockingQueue.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r16
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            java.util.concurrent.BlockingQueue r0 = (java.util.concurrent.BlockingQueue) r0
            java.lang.Class<java.util.concurrent.ThreadFactory> r2 = java.util.concurrent.ThreadFactory.class
            r3 = r17
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r2, r1)
            java.util.concurrent.ThreadFactory r2 = (java.util.concurrent.ThreadFactory) r2
            java.lang.Class<java.util.concurrent.RejectedExecutionHandler> r3 = java.util.concurrent.RejectedExecutionHandler.class
            r4 = r18
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r3, r1)
            r8 = r1
            java.util.concurrent.RejectedExecutionHandler r8 = (java.util.concurrent.RejectedExecutionHandler) r8
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.BlockingQueueProxy$Companion r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.BlockingQueueProxy.INSTANCE
            java.util.concurrent.BlockingQueue r6 = r1.proxy(r0)
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadFactoryProxy$Companion r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadFactoryProxy.INSTANCE
            r1 = 2
            java.util.concurrent.ThreadFactory r7 = r0.proxy(r2, r1)
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r15
            r0.<init>(r1, r2, r3, r5, r6, r7, r8)
            boolean r0 = r10.allowsCoreThreadTimeOut()
            if (r0 != 0) goto L60
            com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool r0 = com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool.INSTANCE
            boolean r0 = r0.getAllowAllCoreThreadTimeOut()
            if (r0 == 0) goto L60
            r0 = 30
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            long r2 = r10.getKeepAliveTime(r2)
            long r0 = java.lang.Math.max(r0, r2)
            r2 = 1
            long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            r10.setKeepAliveTime(r0, r2)
            r0 = 1
            r10.allowCoreThreadTimeOut(r0)     // Catch: java.lang.Throwable -> L60
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor.<init>(int, int, long, java.util.concurrent.TimeUnit, java.util.concurrent.BlockingQueue, java.util.concurrent.ThreadFactory, java.util.concurrent.RejectedExecutionHandler):void");
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean value) {
        boolean z;
        try {
            if (SuperThreadPool.INSTANCE.getEnableBlockFetchTask() && !value) {
                z = false;
                super.allowCoreThreadTimeOut(z);
            }
            z = true;
            super.allowCoreThreadTimeOut(z);
        } catch (Throwable unused) {
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void finalize() {
        super.finalize();
        shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public BlockingQueue<Runnable> getQueue() {
        BlockingQueue<Runnable> queue = super.getQueue();
        if (ZeusTransformUtils.instanceOf(queue, BlockingQueueProxy.class)) {
            return ((BlockingQueueProxy) ZeusTransformUtils.preCheckCast(queue, BlockingQueueProxy.class, "com.byted.broadcast.lite")).getDelegate$threadpool_plugin_base_release();
        }
        l.b(queue, "queue");
        return queue;
    }

    public final boolean isWorkQueueEmpty() {
        return getQueue().isEmpty();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(ThreadFactoryProxy.INSTANCE.proxy((ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, "com.byted.broadcast.lite"), 2));
    }
}
