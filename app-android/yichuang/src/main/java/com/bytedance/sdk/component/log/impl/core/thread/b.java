package com.bytedance.sdk.component.log.impl.core.thread;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.component.log.impl.a.d;
import com.bytedance.sdk.component.log.impl.core.c;
import com.bytedance.sdk.component.log.impl.e;
import com.bytedance.sdk.component.log.impl.f;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdPriorityLogThread.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends HandlerThread implements Handler.Callback {
    protected d a;
    private volatile boolean b;
    private final Object c;
    private c d;
    private PriorityBlockingQueue<com.bytedance.sdk.component.log.impl.c.a> e;
    private int f;
    private volatile long g;
    private volatile long h;
    private AtomicInteger i;
    private final long j;
    private final long k;
    private final AtomicInteger l;
    private Handler m;
    private List<com.bytedance.sdk.component.log.impl.c.a> n;
    private List<com.bytedance.sdk.component.log.impl.c.a> o;
    private AtomicInteger p;
    private AtomicInteger q;
    private final int r;
    private final int s;
    private final int t;

    static /* synthetic */ void a(b bVar, a aVar, List list) {
        bVar.a(aVar, (List<com.bytedance.sdk.component.log.impl.c.a>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void a(b bVar, boolean z, a aVar, List list, int i, long j) {
        bVar.a(z, aVar, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, j);
    }

    public b(PriorityBlockingQueue<com.bytedance.sdk.component.log.impl.c.a> priorityBlockingQueue) {
        super("ad_log");
        this.b = true;
        this.c = new Object();
        this.g = 0L;
        this.h = 0L;
        this.i = new AtomicInteger(0);
        this.j = 5000L;
        this.k = 5000000000L;
        this.l = new AtomicInteger(0);
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new AtomicInteger(0);
        this.q = new AtomicInteger(0);
        this.r = 1;
        this.s = 2;
        this.t = 3;
        this.e = priorityBlockingQueue;
        this.a = new com.bytedance.sdk.component.log.impl.a.b();
    }

    public void a(boolean z) {
        this.b = z;
    }

    public boolean a() {
        return this.b;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            com.bytedance.sdk.component.log.impl.b.c.a("upload opt  HANDLER_MESSAGE_INIT");
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.i(), 1);
            a(true);
            b();
        } else if (i == 2 || i == 3) {
            com.bytedance.sdk.component.log.impl.b.c.a("-----------------  server busy handleMessage---------------- ");
            c();
        } else if (i == 11) {
            com.bytedance.sdk.component.log.impl.b.c.a("upload opt ad Handler 50mills 没有新消息 开始延迟上传: ads :" + this.n.size());
            ArrayList arrayList = new ArrayList(this.n);
            this.n.clear();
            a((List<com.bytedance.sdk.component.log.impl.c.a>) arrayList, this.f, false);
            c(this.f);
        }
        return true;
    }

    private void c() {
        com.bytedance.sdk.component.log.impl.b.c.a("sendServerBusyOrRoutineErrorRetryMessage");
        d();
        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.I(), 1);
        a(1);
    }

    private void d() {
        if (!isAlive()) {
            com.bytedance.sdk.component.log.impl.b.c.a("th dead");
            com.bytedance.sdk.component.log.impl.core.d.a.d();
        } else {
            if (a()) {
                return;
            }
            com.bytedance.sdk.component.log.impl.b.c.a("monitor  mLogThread ");
            a(6);
        }
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.m = new Handler(getLooper(), this);
        com.bytedance.sdk.component.log.impl.core.d.a.a(this.m);
        this.m.sendEmptyMessage(1);
    }

    public boolean a(int i, boolean z) {
        f l = i.d().l();
        if (l == null || !l.isAvailableNet((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            com.bytedance.sdk.component.log.impl.b.c.b("AdThread NET IS NOT AVAILABLE!!!");
            return false;
        }
        return this.a.a(i, z);
    }

    public void a(com.bytedance.sdk.component.log.impl.c.a aVar, boolean z, long j) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return;
        }
        com.bytedance.sdk.component.log.impl.b.c.a("ignore result : " + z + ":" + this.b + " adType: " + ((int) aVar2.d()));
        if (z) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(aVar2);
            a((List<com.bytedance.sdk.component.log.impl.c.a>) arrayList, this.f, true);
        } else {
            this.e.add(aVar2);
            b(2);
        }
    }

    public void a(int i) {
        boolean a = a(i, com.bytedance.sdk.component.log.impl.core.d.a.b);
        if (i == 6 || a) {
            com.bytedance.sdk.component.log.impl.c.b bVar = new com.bytedance.sdk.component.log.impl.c.b();
            bVar.a(i);
            this.e.add(bVar);
            b(3);
        }
    }

    public void b() {
        while (a()) {
            try {
                com.bytedance.sdk.component.log.impl.b.c.a("-------poll wait------");
                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.h(), 1);
                com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(this.e.poll(60000L, TimeUnit.MILLISECONDS), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.sdk.component.log.impl.c.b.class)) {
                    this.i.set(0);
                    com.bytedance.sdk.component.log.impl.b.c.a("-------tm------" + this.e.size());
                    if (this.e.size() == 0) {
                        int j = ((com.bytedance.sdk.component.log.impl.c.b) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.sdk.component.log.impl.c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j();
                        this.f = j;
                        if (j != 6) {
                            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.N(), 1);
                            e();
                        }
                    } else if (((com.bytedance.sdk.component.log.impl.c.b) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.sdk.component.log.impl.c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j() == 1) {
                        this.f = 1;
                        e();
                    }
                } else if (aVar == null) {
                    int incrementAndGet = this.i.incrementAndGet();
                    com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.O(), 1);
                    f l = i.d().l();
                    if ((incrementAndGet >= 4 && this.l.get() == 0 && !com.bytedance.sdk.component.log.impl.core.d.a.b && !com.bytedance.sdk.component.log.impl.core.d.a.c) || (l != null && l.getAdLogEnableType() == 0)) {
                        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.v(), 1);
                        a(false);
                        com.bytedance.sdk.component.log.impl.core.d.a.c();
                        com.bytedance.sdk.component.log.impl.b.c.b("exit log thread");
                        return;
                    }
                    if (incrementAndGet < 4) {
                        com.bytedance.sdk.component.log.impl.b.c.a("------------bm ------------" + incrementAndGet);
                        this.f = 1;
                        e();
                    }
                } else {
                    this.i.set(0);
                    if (com.bytedance.sdk.component.log.impl.core.d.a.b) {
                        this.f = 5;
                    } else if (com.bytedance.sdk.component.log.impl.core.d.a.c) {
                        this.f = 7;
                    } else {
                        this.f = 4;
                    }
                    com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.U(), 1);
                    this.a.a(aVar, this.f);
                    com.bytedance.sdk.component.log.impl.b.a.b(aVar);
                    e();
                }
            } catch (Throwable th) {
                th.printStackTrace();
                com.bytedance.sdk.component.log.impl.b.c.a("AdThread run exception:" + th.getMessage());
                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.K(), 1);
            }
        }
    }

    private void e() {
        List<com.bytedance.sdk.component.log.impl.c.a> a;
        int i;
        if (com.bytedance.sdk.component.log.impl.core.d.a.b && ((i = this.f) == 4 || i == 7 || i == 6 || i == 5 || i == 2)) {
            com.bytedance.sdk.component.log.impl.b.c.b("server busy so cancel upload ：" + this.f);
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.l(), 1);
            if (this.e.size() != 0) {
                return;
            }
            if (!this.m.hasMessages(2)) {
                com.bytedance.sdk.component.log.impl.core.d.a.b = false;
                this.h = 0L;
                this.g = 0L;
                this.p.set(0);
                this.q.set(0);
            } else {
                a(false);
                return;
            }
        }
        boolean a2 = a(this.f, com.bytedance.sdk.component.log.impl.core.d.a.b);
        com.bytedance.sdk.component.log.impl.b.c.a("needUpload: " + a2 + "  message: " + this.f);
        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.m(), 1);
        if (!a2 || (a = this.a.a(this.f, -1)) == null) {
            return;
        }
        a(a, this.f);
    }

    private void a(List<com.bytedance.sdk.component.log.impl.c.a> list, int i) {
        List<com.bytedance.sdk.component.log.impl.c.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.b.a(list2, this.e.size());
            if (list2.size() > 1) {
                f();
                a(list2, i, false);
                c(i);
                return;
            }
            com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar != null) {
                if (aVar.e() == 1) {
                    f();
                    a(list2, i, false);
                    c(i);
                    return;
                }
                if (aVar.d() == 0 && aVar.e() == 2) {
                    synchronized (this) {
                        this.n.addAll(list2);
                        if (aVar.g() != null) {
                            com.bytedance.sdk.component.log.impl.b.c.a("log_thread add :" + aVar.g().optString(Api.COL_LABEL) + " " + ((int) aVar.e()));
                        }
                        if (this.n.size() >= 10) {
                            com.bytedance.sdk.component.log.impl.b.c.a("upload opt ad " + this.n.size());
                            if (this.m.hasMessages(11)) {
                                this.m.removeMessages(11);
                            }
                            ArrayList arrayList = new ArrayList(this.n);
                            this.n.clear();
                            a((List<com.bytedance.sdk.component.log.impl.c.a>) arrayList, i, false);
                            c(i);
                        } else {
                            com.bytedance.sdk.component.log.impl.b.c.a("upload opt ad 1  " + this.n.size());
                            if (this.e.size() == 0) {
                                a(false);
                                if (this.m.hasMessages(11)) {
                                    this.m.removeMessages(11);
                                }
                                if (this.m.hasMessages(1)) {
                                    this.m.removeMessages(1);
                                }
                                com.bytedance.sdk.component.log.impl.b.c.b("upload opt ad 开始发送延迟消息");
                                this.m.sendEmptyMessageDelayed(11, 200L);
                            } else {
                                com.bytedance.sdk.component.log.impl.b.c.a("upload opt ad 什么都不做 ：" + this.e.size() + "  " + this.b);
                            }
                        }
                    }
                    return;
                }
                if (aVar.d() == 1) {
                    f();
                    a(list2, i, false);
                    c(i);
                    return;
                } else if (aVar.d() == 3) {
                    f();
                    a(list2, i, false);
                    c(i);
                    return;
                } else {
                    if (aVar.d() == 2) {
                        f();
                        a(list2, i, false);
                        c(i);
                        return;
                    }
                    com.bytedance.sdk.component.log.impl.b.c.a("upload adLogEvent adtype error");
                    return;
                }
            }
            com.bytedance.sdk.component.log.impl.b.c.a("upload adLogEvent is null");
            return;
        }
        com.bytedance.sdk.component.log.impl.b.c.a("upload list is empty");
    }

    private void f() {
        if (this.m.hasMessages(11)) {
            this.m.removeMessages(11);
        }
        if (this.n.size() != 0) {
            ArrayList arrayList = new ArrayList(this.n);
            this.n.clear();
            a((List<com.bytedance.sdk.component.log.impl.c.a>) arrayList, this.f, false);
            c(this.f);
        }
    }

    private void a(List<com.bytedance.sdk.component.log.impl.c.a> list, final int i, final boolean z) {
        List<com.bytedance.sdk.component.log.impl.c.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final long currentTimeMillis = System.currentTimeMillis();
        c e = i.d().e();
        this.d = e;
        if (e != null) {
            this.l.incrementAndGet();
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.ad(), 1);
            try {
                this.d.a(list2, new com.bytedance.sdk.component.log.impl.core.b() { // from class: com.bytedance.sdk.component.log.impl.core.thread.b.1
                });
                return;
            } catch (Exception e2) {
                com.bytedance.sdk.component.log.impl.b.c.b("log thread:" + e2.getMessage());
                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.K(), 1);
                this.l.decrementAndGet();
                return;
            }
        }
        f l = i.d().l();
        if (l != null) {
            this.l.incrementAndGet();
            Executor providerIOExecutor = l.providerIOExecutor();
            if (((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e() == 1) {
                providerIOExecutor = l.providerLogExecutor();
            }
            Executor executor = providerIOExecutor;
            if (executor == null) {
                return;
            }
            executor.execute(new com.bytedance.sdk.component.log.impl.d.i(this, "ad_log_upload", list2, z, i, currentTimeMillis) { // from class: com.bytedance.sdk.component.log.impl.core.thread.b.2
                final /* synthetic */ List a;
                final /* synthetic */ boolean b;
                final /* synthetic */ int c;
                final /* synthetic */ long d;
                final /* synthetic */ b e;

                {
                    List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.e = this;
                    this.a = list3;
                    this.b = z;
                    this.c = i;
                    this.d = currentTimeMillis;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a a;
                    try {
                        com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(this.a.get(0), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.ad(), 1);
                        if (aVar.d() == 0) {
                            a = i.c().a(this.a);
                            b.a(this.e, a, this.a);
                            if (a != null) {
                                com.bytedance.sdk.component.log.impl.b.b.a((List<com.bytedance.sdk.component.log.impl.c.a>) this.a, a.d);
                            }
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                JSONArray jSONArray = new JSONArray();
                                Iterator it = this.a.iterator();
                                while (it.hasNext()) {
                                    jSONArray.put(((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g());
                                }
                                jSONObject.put("stats_list", jSONArray);
                            } catch (Exception e3) {
                                com.bytedance.sdk.component.log.impl.b.c.b("exception:" + e3.getMessage());
                            }
                            a = i.c().a(jSONObject);
                        }
                        b.a(this.e, this.b, a, this.a, this.c, this.d);
                    } catch (Exception e4) {
                        com.bytedance.sdk.component.log.impl.b.c.b("log thread:" + e4.getMessage());
                        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.K(), 1);
                        this.e.l.decrementAndGet();
                    }
                }
            });
        }
    }

    private void b(int i) {
        if (!a()) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.c(), 1);
            if (this.m.hasMessages(1)) {
                return;
            }
            if (i == 1) {
                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.f(), 1);
            } else if (i == 2) {
                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.d(), 1);
            } else if (i == 3) {
                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.e(), 1);
            }
            this.m.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.a(), 1);
    }

    private void a(a aVar, List<com.bytedance.sdk.component.log.impl.c.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null || !aVar.a) {
            return;
        }
        List<e> a = com.bytedance.sdk.component.log.impl.b.a();
        if (list2 == null || a == null || a.size() == 0) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar2.e() == 1) {
                String a2 = com.bytedance.sdk.component.log.impl.b.a.a(aVar2.g());
                String b = com.bytedance.sdk.component.log.impl.b.a.b(aVar2.g());
                Iterator<e> it2 = a.iterator();
                while (it2.hasNext()) {
                    e eVar = (e) ZeusTransformUtils.preCheckCast(it2.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (eVar != null) {
                        eVar.a(a2, b);
                    }
                }
            }
        }
    }

    private void c(int i) {
        long nanoTime;
        StringBuilder sb;
        boolean z;
        if (!this.m.hasMessages(11)) {
            b(1);
        }
        com.bytedance.sdk.component.log.impl.b.c.a("afterUpload message:" + i);
        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.b(), 1);
        if (i == 2) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.g(), 1);
            synchronized (this.c) {
                try {
                    try {
                        long nanoTime2 = System.nanoTime();
                        this.c.wait(5000L);
                        nanoTime = System.nanoTime() - nanoTime2;
                        sb = new StringBuilder();
                        sb.append("afterUpload delta:");
                        sb.append(nanoTime);
                        sb.append(" start:");
                        sb.append(nanoTime2);
                        sb.append(" ");
                    } catch (InterruptedException e) {
                        com.bytedance.sdk.component.log.impl.b.c.b("AdThread exception:" + e.getMessage());
                        e.printStackTrace();
                    }
                    if (!com.bytedance.sdk.component.log.impl.core.d.a.b && !com.bytedance.sdk.component.log.impl.core.d.a.c) {
                        z = false;
                        sb.append(z);
                        com.bytedance.sdk.component.log.impl.b.c.a(sb.toString());
                        if (nanoTime < 5000000000L && 5000000000L - nanoTime >= 50000000) {
                            if (!com.bytedance.sdk.component.log.impl.core.d.a.b && !com.bytedance.sdk.component.log.impl.core.d.a.c) {
                                com.bytedance.sdk.component.log.impl.b.c.a("afterUpload flush db " + nanoTime + "  5000000000");
                                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.J(), 1);
                                a(2);
                                return;
                            }
                            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.k(), 1);
                            return;
                        }
                        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.j(), 1);
                    }
                    z = true;
                    sb.append(z);
                    com.bytedance.sdk.component.log.impl.b.c.a(sb.toString());
                    if (nanoTime < 5000000000L) {
                        if (!com.bytedance.sdk.component.log.impl.core.d.a.b) {
                            com.bytedance.sdk.component.log.impl.b.c.a("afterUpload flush db " + nanoTime + "  5000000000");
                            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.J(), 1);
                            a(2);
                            return;
                        }
                        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.k(), 1);
                        return;
                    }
                    com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.j(), 1);
                } finally {
                }
            }
        }
    }

    private void a(boolean z, a aVar, List<com.bytedance.sdk.component.log.impl.c.a> list, int i, long j) {
        List<com.bytedance.sdk.component.log.impl.c.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.l.decrementAndGet();
        if (z || aVar == null) {
            return;
        }
        int i2 = aVar.e ? -1 : aVar.b;
        if (list2 != null) {
            com.bytedance.sdk.component.log.impl.b.c.a("AdThread code is " + i2 + " sz:" + list2.size() + "  count:" + this.l.get());
        }
        a(i2, list2, i, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0122 A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:5:0x000f, B:8:0x0011, B:10:0x0023, B:12:0x0029, B:24:0x0122, B:25:0x012c, B:28:0x0042, B:30:0x0057, B:31:0x005c, B:33:0x005e, B:35:0x006b, B:36:0x0070, B:38:0x0072, B:40:0x0085, B:41:0x008a, B:42:0x008f, B:44:0x0095, B:46:0x009b, B:48:0x00ab, B:49:0x00b0, B:51:0x00b8, B:52:0x00bd, B:53:0x00df, B:55:0x00ef, B:56:0x00f4, B:58:0x00f6, B:60:0x0103, B:61:0x0108, B:63:0x010a, B:65:0x0118, B:66:0x011d), top: B:3:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(int r6, java.util.List<com.bytedance.sdk.component.log.impl.c.a> r7, int r8, long r9) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.log.impl.core.thread.b.a(int, java.util.List, int, long):void");
    }

    public void a(int i, long j) {
        Message obtain = Message.obtain();
        obtain.what = i;
        if (this.m == null) {
            com.bytedance.sdk.component.log.impl.b.c.b("mHandler == null");
        }
        if (i == 2) {
            long j2 = (((r1 - 1) % 4) + 1) * j;
            com.bytedance.sdk.component.log.impl.b.c.a("sendMonitorMessage:" + i + "  busy:" + this.p.incrementAndGet() + "  l:" + j2);
            this.m.sendMessageDelayed(obtain, j2);
            return;
        }
        if (i == 3) {
            int incrementAndGet = this.q.incrementAndGet();
            com.bytedance.sdk.component.log.impl.b.c.a("sendMonitorMessage:" + i + "  error:" + incrementAndGet);
            this.m.sendMessageDelayed(obtain, ((long) (((incrementAndGet + (-1)) % 4) + 1)) * j);
            return;
        }
        com.bytedance.sdk.component.log.impl.b.c.b("sendMonitorMessage error state");
    }
}
