package com.bytedance.android.livesdk.player;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PlayerSingleExecutor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ae implements Executor {
    private static final String a = "ae";
    private ArrayBlockingQueue<Runnable> b;
    private c c;
    private b d;

    /* compiled from: PlayerSingleExecutor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        void a();
    }

    private ae(int i, ThreadFactory threadFactory, c cVar) {
        ThreadFactory threadFactory2 = (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayBlockingQueue<Runnable> arrayBlockingQueue = new ArrayBlockingQueue<>(i);
        this.b = arrayBlockingQueue;
        b bVar = new b(arrayBlockingQueue);
        this.d = bVar;
        threadFactory2.newThread(bVar).start();
        this.c = cVar2;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        if (this.b.offer((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || (cVar = this.c) == null) {
            return;
        }
        cVar.a();
    }

    /* compiled from: PlayerSingleExecutor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b implements Runnable {
        private boolean a;
        private ArrayBlockingQueue<Runnable> b;

        private b(ArrayBlockingQueue<Runnable> arrayBlockingQueue) {
            this.b = arrayBlockingQueue;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.a) {
                try {
                    ((Runnable) ZeusTransformUtils.preCheckCast(this.b.take(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).run();
                } catch (InterruptedException e) {
                    Logger.e(ae.a, e.getMessage());
                }
            }
        }
    }

    /* compiled from: PlayerSingleExecutor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class d implements ThreadFactory {
        private String a;
        private AtomicInteger b;

        private d(String str) {
            this.b = new AtomicInteger();
            this.a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a + Constants.KEY_SEPARATOR + this.b.incrementAndGet());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 1) {
                thread.setPriority(1);
            }
            return thread;
        }
    }

    /* compiled from: PlayerSingleExecutor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private int a;
        private c b;
        private String c;

        public a a(int i) {
            this.a = i;
            return this;
        }

        public a a(c cVar) {
            this.b = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(String str) {
            this.c = str;
            return this;
        }

        public ae a() {
            return new ae(this.a, new d(this.c), this.b);
        }
    }
}
