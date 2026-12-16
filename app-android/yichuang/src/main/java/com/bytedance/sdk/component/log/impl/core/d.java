package com.bytedance.sdk.component.log.impl.core;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.f;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: LogThreadCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public static final d a = new d();
    public static final com.bytedance.sdk.component.log.impl.core.a.a d = new com.bytedance.sdk.component.log.impl.core.a.a();
    public static final AtomicInteger e = new AtomicInteger(0);
    public static final long f = System.currentTimeMillis();
    public static long g = 0;
    public volatile boolean b;
    public volatile boolean c;
    private com.bytedance.sdk.component.log.impl.core.thread.b h;
    private final Comparator<com.bytedance.sdk.component.log.impl.c.a> i;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.log.impl.c.a> j;
    private final String k;
    private Handler l;

    public PriorityBlockingQueue<com.bytedance.sdk.component.log.impl.c.a> a() {
        return this.j;
    }

    private d() {
        Comparator<com.bytedance.sdk.component.log.impl.c.a> comparator = new Comparator<com.bytedance.sdk.component.log.impl.c.a>() { // from class: com.bytedance.sdk.component.log.impl.core.d.1
            @Override // java.util.Comparator
            public /* synthetic */ int compare(com.bytedance.sdk.component.log.impl.c.a aVar, com.bytedance.sdk.component.log.impl.c.a aVar2) {
                return a((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(aVar2, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public int a(com.bytedance.sdk.component.log.impl.c.a aVar, com.bytedance.sdk.component.log.impl.c.a aVar2) {
                long j;
                long j2;
                long j3;
                long j4;
                com.bytedance.sdk.component.log.impl.c.a aVar3 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.bytedance.sdk.component.log.impl.c.a aVar4 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar3.e() == aVar4.e()) {
                    if (aVar3.a() != null) {
                        j = aVar3.a().a();
                        j2 = aVar3.a().b();
                    } else {
                        j = 0;
                        j2 = 0;
                    }
                    if (aVar4.a() != null) {
                        j4 = aVar4.a().a();
                        j3 = aVar4.a().b();
                    } else {
                        j3 = 0;
                        j4 = 0;
                    }
                    if (j == 0 || j4 == 0) {
                        return 0;
                    }
                    long j5 = j - j4;
                    if (Math.abs(j5) > 2147483647L) {
                        return 0;
                    }
                    if (j5 != 0) {
                        return (int) j5;
                    }
                    if (j2 == 0 || j3 == 0) {
                        return 0;
                    }
                    return (int) (j2 - j3);
                }
                return aVar3.e() - aVar4.e();
            }
        };
        this.i = comparator;
        this.j = new PriorityBlockingQueue<>(8, comparator);
        this.b = false;
        this.c = false;
        this.k = "ad_log_monitor";
    }

    public void b() {
        d();
        e();
    }

    public void a(Handler handler) {
        this.l = handler;
    }

    public void c() {
        com.bytedance.sdk.component.log.impl.core.thread.b bVar = this.h;
        if (bVar == null || !bVar.isAlive()) {
            return;
        }
        Handler handler = this.l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.h.a(false);
        if (Build.VERSION.SDK_INT >= 18) {
            this.h.quitSafely();
        } else {
            this.h.quit();
        }
        this.h = null;
    }

    public synchronized void d() {
        try {
            com.bytedance.sdk.component.log.impl.core.thread.b bVar = this.h;
            if (bVar == null || !bVar.isAlive()) {
                com.bytedance.sdk.component.log.impl.b.c.b("restart Log");
                com.bytedance.sdk.component.log.impl.core.thread.b bVar2 = new com.bytedance.sdk.component.log.impl.core.thread.b(this.j);
                this.h = bVar2;
                bVar2.start();
            }
        } finally {
        }
    }

    public synchronized void a(com.bytedance.sdk.component.log.impl.c.a aVar, int i) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d();
        f l = i.d().l();
        if (this.h != null) {
            a(l);
            this.h.a(aVar2, aVar2.e() == 4, -1L);
        }
    }

    private void a(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (fVar2.isOpenMonitor()) {
            int incrementAndGet = e.incrementAndGet();
            if (incrementAndGet == 1) {
                g = System.currentTimeMillis();
            }
            com.bytedance.sdk.component.log.impl.core.a.a aVar = d;
            if (aVar.aa().incrementAndGet() == 100) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    Executor providerLogExecutor = fVar2.providerLogExecutor();
                    if (providerLogExecutor == null) {
                        providerLogExecutor = fVar2.providerIOExecutor();
                    }
                    if (providerLogExecutor != null) {
                        providerLogExecutor.execute(new com.bytedance.sdk.component.log.impl.d.i(this, "report", incrementAndGet, fVar2) { // from class: com.bytedance.sdk.component.log.impl.core.d.2
                            final /* synthetic */ int a;
                            final /* synthetic */ f b;
                            final /* synthetic */ d c;

                            {
                                f fVar3 = (f) ZeusTransformUtils.wrapperContextForParams(fVar2, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                this.c = this;
                                this.b = fVar3;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                com.bytedance.sdk.component.log.impl.b.c.a("==> monitor upload index2:" + this.a);
                                this.c.h.a(this.b.compositeMonitorStates(d.d.a(this.a)), true, (long) this.a);
                                d.d.P();
                            }
                        });
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.component.log.impl.b.c.a("==> monitor upload index1:" + incrementAndGet);
                this.h.a(fVar2.compositeMonitorStates(aVar.a(incrementAndGet)), true, (long) incrementAndGet);
                aVar.P();
            }
        }
    }

    public void e() {
        com.bytedance.sdk.component.log.impl.b.b.a(d.H(), 1);
        this.h.a(2);
    }
}
