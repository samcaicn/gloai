package com.bytedance.apm.common.utility.a;

import android.os.Process;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: TTExecutors.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    private static ExecutorService g;
    private static ExecutorService h;
    private static ExecutorService i;
    private static ScheduledExecutorService j;
    private static ExecutorService k;
    private static ExecutorService l;
    private static final b m;
    private static final b n;
    private static final b o;
    private static final b p;
    private static final b q;
    private static final ThreadFactoryC0036a r;
    private static final BlockingQueue<Runnable> s;
    private static final BlockingQueue<Runnable> t;
    private static final BlockingQueue<Runnable> u;
    private static final RejectedExecutionHandler v;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        a = availableProcessors;
        if (availableProcessors <= 0) {
            availableProcessors = 1;
        }
        b = availableProcessors;
        int max = Math.max(2, Math.min(availableProcessors - 1, 6)) * 2;
        c = max;
        int i2 = (max * 2) + 1;
        d = i2;
        int max2 = Math.max(2, Math.min(availableProcessors - 1, 3));
        e = max2;
        int i3 = (availableProcessors * 2) + 1;
        f = i3;
        b bVar = new b("TTDefaultExecutors");
        m = bVar;
        b bVar2 = new b("TTCpuExecutors");
        n = bVar2;
        b bVar3 = new b("TTScheduledExecutors");
        o = bVar3;
        b bVar4 = new b("TTDownLoadExecutors");
        p = bVar4;
        b bVar5 = new b("TTSerialExecutors");
        q = bVar5;
        ThreadFactoryC0036a threadFactoryC0036a = new ThreadFactoryC0036a("TTBackgroundExecutors");
        r = threadFactoryC0036a;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        s = linkedBlockingQueue;
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        t = linkedBlockingQueue2;
        LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
        u = linkedBlockingQueue3;
        RejectedExecutionHandler rejectedExecutionHandler = new RejectedExecutionHandler() { // from class: com.bytedance.apm.common.utility.a.a.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("TTExecutors$1")).execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        };
        v = rejectedExecutionHandler;
        PThreadPoolExecutor bVar6 = new com.bytedance.apm.common.utility.a.b(max, i2, 30L, TimeUnit.SECONDS, linkedBlockingQueue, bVar, rejectedExecutionHandler);
        g = bVar6;
        ((com.bytedance.apm.common.utility.a.b) ZeusTransformUtils.preCheckCast(bVar6, com.bytedance.apm.common.utility.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).allowCoreThreadTimeOut(true);
        PThreadPoolExecutor bVar7 = new com.bytedance.apm.common.utility.a.b(max2, i3, 30L, TimeUnit.SECONDS, linkedBlockingQueue2, bVar2, rejectedExecutionHandler);
        h = bVar7;
        ((com.bytedance.apm.common.utility.a.b) ZeusTransformUtils.preCheckCast(bVar7, com.bytedance.apm.common.utility.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).allowCoreThreadTimeOut(true);
        j = PThreadExecutorsUtils.newScheduledThreadPool(3, bVar3);
        PThreadPoolExecutor bVar8 = new com.bytedance.apm.common.utility.a.b(2, 2, 30L, TimeUnit.SECONDS, linkedBlockingQueue3, bVar4, rejectedExecutionHandler);
        i = bVar8;
        ((com.bytedance.apm.common.utility.a.b) ZeusTransformUtils.preCheckCast(bVar8, com.bytedance.apm.common.utility.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).allowCoreThreadTimeOut(true);
        PThreadPoolExecutor bVar9 = new com.bytedance.apm.common.utility.a.b(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), bVar5);
        k = bVar9;
        ((com.bytedance.apm.common.utility.a.b) ZeusTransformUtils.preCheckCast(bVar9, com.bytedance.apm.common.utility.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).allowCoreThreadTimeOut(true);
        PThreadPoolExecutor bVar10 = new com.bytedance.apm.common.utility.a.b(0, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactoryC0036a);
        l = bVar10;
        ((com.bytedance.apm.common.utility.a.b) ZeusTransformUtils.preCheckCast(bVar10, com.bytedance.apm.common.utility.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).allowCoreThreadTimeOut(true);
    }

    /* compiled from: TTExecutors.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class b implements ThreadFactory {
        private static final AtomicInteger a = new AtomicInteger(1);
        private final ThreadGroup b;
        private final AtomicInteger c = new AtomicInteger(1);
        private final String d;

        b(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            this.b = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.d = str + Constants.KEY_SEPARATOR + a.getAndIncrement() + "-Thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Thread thread = new Thread(this.b, runnable2, this.d + this.c.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* compiled from: TTExecutors.java */
    /* renamed from: com.bytedance.apm.common.utility.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class ThreadFactoryC0036a implements ThreadFactory {
        private static final AtomicInteger a = new AtomicInteger(1);
        private final ThreadGroup b;
        private final AtomicInteger c = new AtomicInteger(1);
        private final String d;

        ThreadFactoryC0036a(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            this.b = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.d = str + Constants.KEY_SEPARATOR + a.getAndIncrement() + "-Thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Thread thread = new Thread(this, this.b, runnable2, this.d + this.c.getAndIncrement(), 0L) { // from class: com.bytedance.apm.common.utility.a.a.a.1
                final /* synthetic */ ThreadFactoryC0036a a;

                {
                    Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.a = this;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(10);
                    super.run();
                }
            };
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            return thread;
        }
    }

    public static ExecutorService a() {
        return g;
    }
}
