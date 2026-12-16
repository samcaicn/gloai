package com.ss.videoarch.a.g;

import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.ss.videoarch.a.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: LiveThreadPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static volatile ThreadPoolExecutor a;
    private static Deque<RunnableC0058a> b = new ArrayDeque();
    private static Deque<RunnableC0058a> c = new ArrayDeque();

    public static ThreadPoolExecutor a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new PThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new DefaultThreadFactory("iveThreadPool"));
                }
            }
        }
        return a;
    }

    public static synchronized Future a(Runnable runnable) {
        synchronized (a.class) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            if (runnable2 == null) {
                return null;
            }
            if (a == null) {
                a();
            }
            d.a("LiveThreadPool", "addExecuteTask,cur thread num:" + b());
            RunnableC0058a runnableC0058a = new RunnableC0058a(runnable2);
            if (c.size() >= 5) {
                b.add(runnableC0058a);
                return null;
            }
            c.add(runnableC0058a);
            return a.submit(runnableC0058a);
        }
    }

    public static int b() {
        if (a == null) {
            a();
        }
        return a.getPoolSize();
    }

    /* compiled from: LiveThreadPool.java */
    /* renamed from: com.ss.videoarch.a.g.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class RunnableC0058a implements Runnable {
        private Runnable a;

        public RunnableC0058a(Runnable runnable) {
            this.a = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
            a.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void b(RunnableC0058a runnableC0058a) {
        synchronized (a.class) {
            c.remove(runnableC0058a);
            c();
        }
    }

    private static void c() {
        if (b.size() > 0) {
            Iterator<RunnableC0058a> it = b.iterator();
            if (it.hasNext()) {
                RunnableC0058a runnableC0058a = (RunnableC0058a) ZeusTransformUtils.preCheckCast(it.next(), RunnableC0058a.class, "com.byted.broadcast.lite");
                it.remove();
                c.add(runnableC0058a);
                a.execute(runnableC0058a);
            }
        }
    }
}
