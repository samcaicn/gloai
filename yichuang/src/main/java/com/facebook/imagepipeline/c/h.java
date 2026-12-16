package com.facebook.imagepipeline.c;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: CountingMemoryCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h<K, V> implements com.facebook.common.f.c, p<K, V> {
    static final long a = TimeUnit.MINUTES.toMillis(5);
    final g<K, b<K, V>> b;
    final g<K, b<K, V>> c;
    final Map<Bitmap, Object> d;
    protected q e;
    private final w<V> f;
    private final a g;
    private final com.facebook.common.internal.k<q> h;
    private long i;

    /* compiled from: CountingMemoryCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        double a(com.facebook.common.f.b bVar);
    }

    /* compiled from: CountingMemoryCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c<K> {
        void a(K k, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CountingMemoryCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b<K, V> {
        public final K a;
        public final com.facebook.common.g.a<V> b;
        public int c;
        public boolean d;

        @Nullable
        public final c<K> e;

        private b(K k, com.facebook.common.g.a<V> aVar, @Nullable c<K> cVar) {
            c<K> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = (K) com.facebook.common.internal.h.a(k);
            this.b = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(com.facebook.common.g.a.b(aVar)), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.c = 0;
            this.d = false;
            this.e = cVar2;
        }

        static <K, V> b<K, V> a(K k, com.facebook.common.g.a<V> aVar, @Nullable c<K> cVar) {
            return new b<>(k, aVar, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public h(w<V> wVar, a aVar, com.facebook.common.internal.k<q> kVar) {
        w<V> wVar2 = (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.k<q> kVar2 = (com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = new WeakHashMap();
        this.f = wVar2;
        this.b = new g<>(a((w) wVar2));
        this.c = new g<>(a((w) wVar2));
        this.g = aVar2;
        this.h = kVar2;
        this.e = (q) ZeusTransformUtils.preCheckCast(kVar2.get(), q.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = SystemClock.uptimeMillis();
    }

    private w<b<K, V>> a(w<V> wVar) {
        return new w<b<K, V>>(this, (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.facebook.imagepipeline.c.h.1
            final /* synthetic */ w a;
            final /* synthetic */ h b;

            {
                w wVar2 = (w) ZeusTransformUtils.wrapperContextForParams(r4, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = wVar2;
            }

            @Override // com.facebook.imagepipeline.c.w
            public /* synthetic */ int a(Object obj) {
                return a((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public int a(b<K, V> bVar) {
                return this.a.a(bVar.b.a());
            }
        };
    }

    @Override // com.facebook.imagepipeline.c.p
    public com.facebook.common.g.a<V> a(K k, com.facebook.common.g.a<V> aVar) {
        return a(k, aVar, null);
    }

    public com.facebook.common.g.a<V> a(K k, com.facebook.common.g.a<V> aVar, c<K> cVar) {
        b bVar;
        com.facebook.common.g.a<V> aVar2;
        com.facebook.common.g.a<V> aVar3;
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(k);
        com.facebook.common.internal.h.a(aVar);
        d();
        synchronized (this) {
            bVar = (b) ZeusTransformUtils.preCheckCast(this.b.c(k), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            b<K, V> bVar2 = (b) ZeusTransformUtils.preCheckCast(this.c.c(k), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            aVar2 = null;
            if (bVar2 != null) {
                f(bVar2);
                aVar3 = i(bVar2);
            } else {
                aVar3 = null;
            }
            if (d((h<K, V>) aVar.a())) {
                b<K, V> a2 = b.a(k, aVar, cVar2);
                this.c.a(k, a2);
                aVar2 = a((b) a2);
            }
        }
        com.facebook.common.g.a.c(aVar3);
        d(bVar);
        e();
        return aVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (c() <= (r3.e.a - r4)) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean d(V r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            com.facebook.imagepipeline.c.w<V> r0 = r3.f     // Catch: java.lang.Throwable -> L28
            int r4 = r0.a(r4)     // Catch: java.lang.Throwable -> L28
            com.facebook.imagepipeline.c.q r0 = r3.e     // Catch: java.lang.Throwable -> L28
            int r0 = r0.e     // Catch: java.lang.Throwable -> L28
            r1 = 1
            if (r4 > r0) goto L25
            int r0 = r3.b()     // Catch: java.lang.Throwable -> L28
            com.facebook.imagepipeline.c.q r2 = r3.e     // Catch: java.lang.Throwable -> L28
            int r2 = r2.b     // Catch: java.lang.Throwable -> L28
            int r2 = r2 - r1
            if (r0 > r2) goto L25
            int r0 = r3.c()     // Catch: java.lang.Throwable -> L28
            com.facebook.imagepipeline.c.q r2 = r3.e     // Catch: java.lang.Throwable -> L28
            int r2 = r2.a     // Catch: java.lang.Throwable -> L28
            int r2 = r2 - r4
            if (r0 > r2) goto L25
            goto L26
        L25:
            r1 = 0
        L26:
            monitor-exit(r3)
            return r1
        L28:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.c.h.d(java.lang.Object):boolean");
    }

    @Override // com.facebook.imagepipeline.c.p
    @Nullable
    public com.facebook.common.g.a<V> a(K k) {
        b bVar;
        com.facebook.common.g.a<V> a2;
        com.facebook.common.internal.h.a(k);
        synchronized (this) {
            bVar = (b) ZeusTransformUtils.preCheckCast(this.b.c(k), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            b<K, V> bVar2 = (b) ZeusTransformUtils.preCheckCast(this.c.b(k), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a2 = bVar2 != null ? a((b) bVar2) : null;
        }
        d(bVar);
        d();
        e();
        return a2;
    }

    private synchronized com.facebook.common.g.a<V> a(final b<K, V> bVar) {
        g(bVar);
        return com.facebook.common.g.a.a(bVar.b.a(), new com.facebook.common.g.c<V>() { // from class: com.facebook.imagepipeline.c.h.2
            @Override // com.facebook.common.g.c
            public void a(V v) {
                h.this.b(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(b<K, V> bVar) {
        boolean c2;
        com.facebook.common.g.a<V> i;
        com.facebook.common.internal.h.a(bVar);
        synchronized (this) {
            h(bVar);
            c2 = c((b) bVar);
            i = i(bVar);
        }
        com.facebook.common.g.a.c(i);
        if (!c2) {
            bVar = null;
        }
        e(bVar);
        d();
        e();
    }

    private synchronized boolean c(b<K, V> bVar) {
        if (bVar.d || bVar.c != 0) {
            return false;
        }
        this.b.a(bVar.a, bVar);
        return true;
    }

    @Nullable
    public com.facebook.common.g.a<V> b(K k) {
        b bVar;
        boolean z;
        com.facebook.common.g.a<V> aVar;
        com.facebook.common.internal.h.a(k);
        synchronized (this) {
            bVar = (b) ZeusTransformUtils.preCheckCast(this.b.c(k), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            z = true;
            if (bVar != null) {
                b bVar2 = (b) ZeusTransformUtils.preCheckCast(this.c.c(k), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.facebook.common.internal.h.a(bVar2);
                com.facebook.common.internal.h.b(bVar2.c == 0);
                aVar = bVar2.b;
            } else {
                aVar = null;
                z = false;
            }
        }
        if (z) {
            d(bVar);
        }
        return aVar;
    }

    @Override // com.facebook.imagepipeline.c.p
    public int a(com.facebook.common.internal.i<K> iVar) {
        ArrayList<b<K, V>> a2;
        ArrayList<b<K, V>> a3;
        com.facebook.common.internal.i<K> iVar2 = (com.facebook.common.internal.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.internal.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this) {
            a2 = this.b.a((com.facebook.common.internal.i) iVar2);
            a3 = this.c.a((com.facebook.common.internal.i) iVar2);
            c((ArrayList) a3);
        }
        a((ArrayList) a3);
        b((ArrayList) a2);
        d();
        e();
        return a3.size();
    }

    public int b(com.facebook.common.internal.i<K> iVar) {
        ArrayList<b<K, V>> a2;
        com.facebook.common.internal.i<K> iVar2 = (com.facebook.common.internal.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.internal.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList<b<K, V>> arrayList = new ArrayList<>();
        synchronized (this) {
            a2 = this.b.a((com.facebook.common.internal.i) iVar2);
            for (int i = 0; i < a2.size(); i++) {
                arrayList.add(this.c.c(((b) ZeusTransformUtils.preCheckCast(a2.get(i), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a));
            }
        }
        a((ArrayList) arrayList);
        b((ArrayList) a2);
        d();
        e();
        return arrayList.size();
    }

    public void a() {
        ArrayList<b<K, V>> d;
        ArrayList<b<K, V>> d2;
        synchronized (this) {
            d = this.b.d();
            d2 = this.c.d();
            c((ArrayList) d2);
        }
        a((ArrayList) d2);
        b((ArrayList) d);
        d();
    }

    public synchronized boolean c(K k) {
        return this.c.a((g<K, b<K, V>>) k);
    }

    @Override // com.facebook.common.f.c
    public void a(com.facebook.common.f.b bVar) {
        double a2 = this.g.a(bVar);
        synchronized (this) {
            a(CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, Math.max(0, ((int) (this.c.b() * (1.0d - a2))) - c()));
        }
        d();
        e();
    }

    private synchronized void d() {
        if (this.i + a > SystemClock.uptimeMillis()) {
            return;
        }
        this.i = SystemClock.uptimeMillis();
        this.e = (q) ZeusTransformUtils.preCheckCast(this.h.get(), q.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private void e() {
        synchronized (this) {
            a(Math.min(this.e.d, this.e.b - b()), Math.min(this.e.c, this.e.a - c()));
        }
    }

    @Nullable
    private synchronized void a(int i, int i2) {
        int max = Math.max(i, 0);
        int max2 = Math.max(i2, 0);
        if (this.b.a() <= max && this.b.b() <= max2) {
            return;
        }
        while (true) {
            if (this.b.a() <= max && this.b.b() <= max2) {
                return;
            }
            K c2 = this.b.c();
            if (c2 == null) {
                return;
            }
            this.b.c(c2);
            b<K, V> bVar = (b) ZeusTransformUtils.preCheckCast(this.c.c(c2), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar != null) {
                f(bVar);
                com.facebook.common.g.a.c(i(bVar));
                d((b) bVar);
            }
        }
    }

    private void a(@Nullable ArrayList<b<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<b<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                com.facebook.common.g.a.c(i((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
        }
    }

    private void b(@Nullable ArrayList<b<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<b<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                d((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    private static <K, V> void d(@Nullable b<K, V> bVar) {
        if (bVar == null || bVar.e == null) {
            return;
        }
        bVar.e.a(bVar.a, false);
    }

    private static <K, V> void e(@Nullable b<K, V> bVar) {
        if (bVar == null || bVar.e == null) {
            return;
        }
        bVar.e.a(bVar.a, true);
    }

    private synchronized void c(@Nullable ArrayList<b<K, V>> arrayList) {
        if (arrayList != null) {
            Iterator<b<K, V>> it = arrayList.iterator();
            while (it.hasNext()) {
                f((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    private synchronized void f(b<K, V> bVar) {
        com.facebook.common.internal.h.a(bVar);
        com.facebook.common.internal.h.b(!bVar.d);
        bVar.d = true;
    }

    private synchronized void g(b<K, V> bVar) {
        com.facebook.common.internal.h.a(bVar);
        com.facebook.common.internal.h.b(!bVar.d);
        bVar.c++;
    }

    private synchronized void h(b<K, V> bVar) {
        com.facebook.common.internal.h.a(bVar);
        com.facebook.common.internal.h.b(bVar.c > 0);
        bVar.c--;
    }

    @Nullable
    private synchronized com.facebook.common.g.a<V> i(b<K, V> bVar) {
        com.facebook.common.internal.h.a(bVar);
        return (bVar.d && bVar.c == 0) ? bVar.b : null;
    }

    public synchronized int b() {
        return this.c.a() - this.b.a();
    }

    public synchronized int c() {
        return this.c.b() - this.b.b();
    }
}
