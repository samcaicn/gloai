package com.ss.optimizer.live.sdk.dns;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.optimizer.live.sdk.a.e;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: DnsOptimizer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements e {

    /* renamed from: g, reason: collision with root package name */
    private static final Map<String, h> f1055g;
    private d a;
    private final ThreadPoolExecutor b;
    private final Handler c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f1056d;

    /* renamed from: e, reason: collision with root package name */
    private final PluginBroadcastReceiver f1057e;

    /* renamed from: f, reason: collision with root package name */
    private final Map<String, h> f1058f;
    private final List<Callable<?>> h;
    private final List<String> i;
    private boolean j;
    private Set<String> k;
    private long l;
    private boolean m;
    private boolean n;
    private boolean o;
    private int p;
    private boolean q;
    private int r;
    private e.a s;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DnsOptimizer.java */
    /* renamed from: com.ss.optimizer.live.sdk.dns.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0050a<T> {
        void call(T t);
    }

    static /* synthetic */ void a(a aVar, Callable callable, InterfaceC0050a interfaceC0050a) {
        aVar.a((Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite"), (InterfaceC0050a) ZeusTransformUtils.wrapperContextForParams(interfaceC0050a, InterfaceC0050a.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ boolean a(Context context) {
        return b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ int f(a aVar) {
        int i = aVar.p;
        aVar.p = i + 1;
        return i;
    }

    static {
        g.a(false);
        f1055g = new ArrayMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Set<String> set = this.k;
        if (set == null || set.size() == 0) {
            f1055g.clear();
            return;
        }
        Iterator<String> it = this.k.iterator();
        while (it.hasNext()) {
            h hVar = (h) ZeusTransformUtils.preCheckCast(f1055g.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), h.class, "com.byted.broadcast.lite");
            if (hVar != null) {
                hVar.b((k) null);
                hVar.a((k) null);
            }
        }
    }

    public a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.c = new Handler(Looper.getMainLooper()) { // from class: com.ss.optimizer.live.sdk.dns.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message == null || message.what != 1024) {
                    return;
                }
                if (a.this.o) {
                    a.this.e();
                } else {
                    com.ss.optimizer.live.sdk.a.d.a().c().a();
                }
            }
        };
        this.f1057e = new PluginBroadcastReceiver() { // from class: com.ss.optimizer.live.sdk.dns.a.2
            public void onReceive(Context context3, Intent intent) {
                Context context4 = (Context) ZeusTransformUtils.wrapperContextForParams(context3, Context.class, "com.byted.broadcast.lite");
                if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    if (!a.a(context4)) {
                        a.this.c.removeMessages(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
                        a.this.d();
                    } else {
                        a.this.c.removeMessages(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
                        a.this.d();
                        a.this.e();
                    }
                }
            }
        };
        this.f1058f = new ArrayMap();
        this.h = new LinkedList();
        this.i = new ArrayList();
        this.j = false;
        this.l = 300000L;
        this.m = true;
        this.n = false;
        this.o = true;
        this.p = 0;
        this.q = false;
        this.r = -1;
        this.s = null;
        this.f1056d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        if (this.s == null) {
            this.s = new e.a() { // from class: com.ss.optimizer.live.sdk.dns.a.3
                @Override // com.ss.optimizer.live.sdk.a.e.a
                public void a(com.ss.optimizer.live.sdk.a.a.a aVar) {
                    a.this.a(aVar);
                }
            };
            com.ss.optimizer.live.sdk.a.d.a().c().a(this.s);
        }
        ThreadPoolExecutor d2 = com.ss.optimizer.live.sdk.a.d.a().d();
        if (d2 == null) {
            PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(1, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());
            this.b = pThreadPoolExecutor;
            pThreadPoolExecutor.allowCoreThreadTimeOut(true);
        } else {
            this.b = d2;
        }
        boolean e2 = com.ss.optimizer.live.sdk.a.d.a().e();
        this.q = e2;
        if (e2) {
            System.loadLibrary("vctfo");
        }
    }

    public void a(d dVar) {
        this.a = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        com.ss.optimizer.live.sdk.dns.b.b.a().a(this.a);
        com.ss.optimizer.live.sdk.dns.b.b.a().b();
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public <T> T a(String str, T t) {
        if (this.a == null) {
            return t;
        }
        str.hashCode();
        return !str.equals("TTNet_NQE_INFO") ? t : (T) this.a.a(str, t);
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public void a(String str, int i, int i2) {
        com.ss.optimizer.live.sdk.dns.b.b.a().a(str, i, i2);
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public <T> T a(String str, T t, int i, int i2) {
        return (T) com.ss.optimizer.live.sdk.dns.b.b.a().a(str, t, i, i2);
    }

    public void a() {
        this.j = true;
        ZeusTransformUtils.registerReceiver(this.f1056d, this.f1057e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), "com.byted.broadcast.lite");
        com.ss.optimizer.live.sdk.a.d.a().c().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.optimizer.live.sdk.a.a.a aVar) {
        if (aVar == null || !this.j) {
            return;
        }
        b(aVar);
        if (this.m) {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        Map<String, h> map;
        if (!this.o || (map = f1055g) == null) {
            return;
        }
        if (map.size() == 0) {
            a(new c(), new InterfaceC0050a<com.ss.optimizer.live.sdk.a.a.a>() { // from class: com.ss.optimizer.live.sdk.dns.a.4
                @Override // com.ss.optimizer.live.sdk.dns.a.InterfaceC0050a
                public /* synthetic */ void call(com.ss.optimizer.live.sdk.a.a.a aVar) {
                    call2((com.ss.optimizer.live.sdk.a.a.a) ZeusTransformUtils.preCheckCast(aVar, com.ss.optimizer.live.sdk.a.a.a.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: call, reason: avoid collision after fix types in other method */
                public void call2(com.ss.optimizer.live.sdk.a.a.a aVar) {
                    a.this.b(aVar);
                    a.this.c.removeMessages(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
                    a.this.c.sendEmptyMessageDelayed(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION, a.this.l);
                }
            });
            return;
        }
        this.p = 0;
        Iterator<h> it = map.values().iterator();
        while (it.hasNext()) {
            a((h) ZeusTransformUtils.preCheckCast(it.next(), h.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public String a(String str) {
        h hVar;
        String str2 = null;
        if (this.j && this.m) {
            h hVar2 = (h) ZeusTransformUtils.preCheckCast(f1055g.get(str), h.class, "com.byted.broadcast.lite");
            if ((hVar2 == null || (str2 = hVar2.a()) == null) && (hVar = (h) ZeusTransformUtils.preCheckCast(this.f1058f.get(str), h.class, "com.byted.broadcast.lite")) != null) {
                str2 = hVar.a();
            }
            if (this.q) {
                if (!this.i.isEmpty() && !TextUtils.isEmpty(str2) && this.i.contains(str2)) {
                    this.r = 1;
                } else {
                    this.r = 0;
                }
            }
        }
        return str2;
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public String a(String str, String str2) {
        if (!this.j) {
            return null;
        }
        h hVar = (h) ZeusTransformUtils.preCheckCast(f1055g.get(str), h.class, "com.byted.broadcast.lite");
        if (hVar != null) {
            return hVar.a(str2);
        }
        h hVar2 = (h) ZeusTransformUtils.preCheckCast(this.f1058f.get(str), h.class, "com.byted.broadcast.lite");
        if (hVar2 != null) {
            return hVar2.a(str2);
        }
        return null;
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public boolean b(String str) {
        if (this.j) {
            return this.m;
        }
        return false;
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public int b() {
        return this.r;
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public List<String> c(String str) {
        if (!this.j) {
            return null;
        }
        h hVar = (h) ZeusTransformUtils.preCheckCast(f1055g.get(str), h.class, "com.byted.broadcast.lite");
        if (hVar != null) {
            return hVar.b();
        }
        h hVar2 = (h) ZeusTransformUtils.preCheckCast(this.f1058f.get(str), h.class, "com.byted.broadcast.lite");
        if (hVar2 != null) {
            return hVar2.b();
        }
        return null;
    }

    @Override // com.ss.optimizer.live.sdk.dns.e
    public List<String> d(String str) {
        if (!this.j) {
            return null;
        }
        h hVar = (h) ZeusTransformUtils.preCheckCast(f1055g.get(str), h.class, "com.byted.broadcast.lite");
        if (hVar != null) {
            return hVar.c();
        }
        h hVar2 = (h) ZeusTransformUtils.preCheckCast(this.f1058f.get(str), h.class, "com.byted.broadcast.lite");
        if (hVar2 != null) {
            return hVar2.c();
        }
        return null;
    }

    private void a(final h hVar) {
        a(new f(hVar.a), new InterfaceC0050a<k>() { // from class: com.ss.optimizer.live.sdk.dns.a.5
            @Override // com.ss.optimizer.live.sdk.dns.a.InterfaceC0050a
            public /* synthetic */ void call(k kVar) {
                call2((k) ZeusTransformUtils.preCheckCast(kVar, k.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: call, reason: avoid collision after fix types in other method */
            public void call2(k kVar) {
                if (kVar == null) {
                    kVar = new k(hVar.a, null, 0L);
                }
                hVar.b(kVar);
                a.f(a.this);
                if (a.this.k != null && a.this.p == a.this.k.size()) {
                    a.a(a.this, new c(), new InterfaceC0050a<com.ss.optimizer.live.sdk.a.a.a>() { // from class: com.ss.optimizer.live.sdk.dns.a.5.1
                        @Override // com.ss.optimizer.live.sdk.dns.a.InterfaceC0050a
                        public /* synthetic */ void call(com.ss.optimizer.live.sdk.a.a.a aVar) {
                            call2((com.ss.optimizer.live.sdk.a.a.a) ZeusTransformUtils.preCheckCast(aVar, com.ss.optimizer.live.sdk.a.a.a.class, "com.byted.broadcast.lite"));
                        }

                        /* renamed from: call, reason: avoid collision after fix types in other method */
                        public void call2(com.ss.optimizer.live.sdk.a.a.a aVar) {
                            a.this.b(aVar);
                            a.this.c.removeMessages(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
                            a.this.c.sendEmptyMessageDelayed(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION, a.this.l);
                        }
                    });
                }
                if (a.this.n) {
                    a.this.b(hVar);
                }
            }
        });
    }

    private void a(List<String> list) {
        a(new m((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), this.i), new InterfaceC0050a<List<String>>() { // from class: com.ss.optimizer.live.sdk.dns.a.6
            @Override // com.ss.optimizer.live.sdk.dns.a.InterfaceC0050a
            public /* synthetic */ void call(List<String> list2) {
                call2((List<String>) ZeusTransformUtils.preCheckCast(list2, List.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: call, reason: avoid collision after fix types in other method */
            public void call2(List<String> list2) {
                a.this.i.addAll((List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"));
            }
        });
    }

    public static String c() {
        Map<String, h> map = f1055g;
        if (map == null) {
            return null;
        }
        int i = 0;
        StringBuilder sb = new StringBuilder("{ \"IpMap\":{");
        Iterator<h> it = map.values().iterator();
        while (it.hasNext()) {
            k d2 = ((h) ZeusTransformUtils.preCheckCast(it.next(), h.class, "com.byted.broadcast.lite")).d();
            if (d2 != null) {
                if (i != 0) {
                    sb.append(",");
                }
                sb.append(d2.toString());
                i++;
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.ss.optimizer.live.sdk.a.a.a aVar) {
        if (aVar == null) {
            return;
        }
        this.k = aVar.a();
        this.l = ((long) (aVar.b * 1000)) >= 300000 ? aVar.b * 1000 : 300000L;
        this.m = aVar.c;
        this.o = aVar.f1035d;
        Set<String> set = this.k;
        if (set == null || set.size() == 0) {
            f1055g.clear();
            return;
        }
        Iterator<String> it = this.k.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            Map<String, h> map = f1055g;
            h hVar = (h) ZeusTransformUtils.preCheckCast(map.get(str), h.class, "com.byted.broadcast.lite");
            if (hVar == null) {
                hVar = new h(str);
            }
            List<String> a = aVar.a(str);
            hVar.a(new k(str, a, 0L));
            hVar.b(aVar.a);
            map.put(str, hVar);
            if (this.q && a != null && !a.isEmpty()) {
                a(a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final h hVar) {
        List<String> e2 = hVar.e();
        if (e2.isEmpty()) {
            return;
        }
        Iterator<String> it = e2.iterator();
        while (it.hasNext()) {
            a(new j((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), 10), new InterfaceC0050a<i>() { // from class: com.ss.optimizer.live.sdk.dns.a.7
                @Override // com.ss.optimizer.live.sdk.dns.a.InterfaceC0050a
                public /* synthetic */ void call(i iVar) {
                    call2((i) ZeusTransformUtils.preCheckCast(iVar, i.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: call, reason: avoid collision after fix types in other method */
                public void call2(i iVar) {
                    hVar.a(iVar);
                }
            });
        }
    }

    private <T> void a(Callable<T> callable, InterfaceC0050a<T> interfaceC0050a) {
        Callable<?> callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        InterfaceC0050a interfaceC0050a2 = (InterfaceC0050a) ZeusTransformUtils.wrapperContextForParams(interfaceC0050a, InterfaceC0050a.class, "com.byted.broadcast.lite");
        if (this.j) {
            synchronized (this.h) {
                this.h.add(callable2);
            }
            this.b.submit(new Runnable(this, callable2, interfaceC0050a2) { // from class: com.ss.optimizer.live.sdk.dns.a.8
                final /* synthetic */ Callable a;
                final /* synthetic */ InterfaceC0050a b;
                final /* synthetic */ a c;

                {
                    Callable callable3 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable2, Callable.class, "com.byted.broadcast.lite");
                    InterfaceC0050a interfaceC0050a3 = (InterfaceC0050a) ZeusTransformUtils.wrapperContextForParams(interfaceC0050a2, InterfaceC0050a.class, "com.byted.broadcast.lite");
                    this.c = this;
                    this.a = callable3;
                    this.b = interfaceC0050a3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    synchronized (this.c.h) {
                        z = !this.c.h.contains(this.a);
                    }
                    if (z) {
                        return;
                    }
                    final Object obj = null;
                    try {
                        obj = this.a.call();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    this.c.c.post(new Runnable() { // from class: com.ss.optimizer.live.sdk.dns.a.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean z2;
                            synchronized (AnonymousClass8.this.c.h) {
                                z2 = !AnonymousClass8.this.c.h.remove(AnonymousClass8.this.a);
                            }
                            if (z2) {
                                return;
                            }
                            AnonymousClass8.this.b.call(obj);
                        }
                    });
                }
            });
        }
    }

    private static boolean b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite");
            if (connectivityManager == null || (activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo(connectivityManager, "com.byted.broadcast.lite")) == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Exception unused) {
            return false;
        }
    }

    /* compiled from: DnsOptimizer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class b implements ThreadFactory {
        private final ThreadGroup a;
        private final AtomicInteger b;
        private final String c;

        private b() {
            ThreadGroup threadGroup;
            this.b = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.a = threadGroup;
            this.c = "dns-optimizer-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            Thread thread = new Thread(this.a, runnable2, this.c + this.b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 1) {
                thread.setPriority(1);
            }
            return thread;
        }
    }
}
