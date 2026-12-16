package com.facebook.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;

/* compiled from: IncreasingQualityDataSourceSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g<T> implements k<c<T>> {
    private final List<k<c<T>>> a;
    private final boolean b;

    private g(List<k<c<T>>> list, boolean z) {
        List<k<c<T>>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(!list2.isEmpty(), "List of suppliers is empty!");
        this.a = list2;
        this.b = z;
    }

    public static <T> g<T> a(List<k<c<T>>> list, boolean z) {
        return new g<>((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
    }

    @Override // com.facebook.common.internal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c<T> get() {
        return new a();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, g.class)) {
            return false;
        }
        return com.facebook.common.internal.g.a(this.a, ((g) ZeusTransformUtils.preCheckCast(obj, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    public String toString() {
        return com.facebook.common.internal.g.a(this).a("list", this.a).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IncreasingQualityDataSourceSupplier.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends com.facebook.b.a<T> {

        @Nullable
        private ArrayList<c<T>> b;
        private int c;
        private int d;
        private AtomicInteger e;

        @Nullable
        private Throwable f;

        static /* synthetic */ void a(a aVar, int i, c cVar) {
            aVar.a(i, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        static /* synthetic */ void b(a aVar, int i, c cVar) {
            aVar.b(i, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public a() {
            if (g.this.b) {
                return;
            }
            k();
        }

        private void k() {
            if (this.e != null) {
                return;
            }
            synchronized (this) {
                if (this.e == null) {
                    this.e = new AtomicInteger(0);
                    int size = g.this.a.size();
                    this.d = size;
                    this.c = size;
                    this.b = new ArrayList<>(size);
                    for (int i = 0; i < size; i++) {
                        c<T> cVar = (c) ZeusTransformUtils.preCheckCast(((k) ZeusTransformUtils.preCheckCast(g.this.a.get(i), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.b.add(cVar);
                        cVar.a(new C0113a(i), com.facebook.common.b.a.a());
                        if (cVar.c()) {
                            break;
                        }
                    }
                }
            }
        }

        @Nullable
        private synchronized c<T> a(int i) {
            ArrayList<c<T>> arrayList;
            arrayList = this.b;
            return (arrayList == null || i >= arrayList.size()) ? null : (c) ZeusTransformUtils.preCheckCast(this.b.get(i), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Nullable
        private synchronized c<T> b(int i) {
            c<T> cVar;
            ArrayList<c<T>> arrayList = this.b;
            cVar = null;
            if (arrayList != null && i < arrayList.size()) {
                cVar = (c) ZeusTransformUtils.preCheckCast(this.b.set(i, null), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return cVar;
        }

        @Nullable
        private synchronized c<T> l() {
            return a(this.c);
        }

        @Override // com.facebook.b.a, com.facebook.b.c
        @Nullable
        public synchronized T d() {
            c<T> l;
            if (g.this.b) {
                k();
            }
            l = l();
            return l != null ? l.d() : null;
        }

        @Override // com.facebook.b.a, com.facebook.b.c
        public synchronized boolean c() {
            boolean z;
            if (g.this.b) {
                k();
            }
            c<T> l = l();
            if (l != null) {
                z = l.c();
            }
            return z;
        }

        @Override // com.facebook.b.a, com.facebook.b.c
        public boolean h() {
            if (g.this.b) {
                k();
            }
            synchronized (this) {
                if (!super.h()) {
                    return false;
                }
                ArrayList<c<T>> arrayList = this.b;
                this.b = null;
                if (arrayList == null) {
                    return true;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    a((c) ZeusTransformUtils.preCheckCast(arrayList.get(i), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                return true;
            }
        }

        private void a(int i, c<T> cVar) {
            c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a(i, cVar2, cVar2.b());
            if (cVar2 == l()) {
                setResult(null, i == 0 && cVar2.b());
            }
            m();
        }

        private void b(int i, c<T> cVar) {
            c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a((c) c(i, cVar2));
            if (i == 0) {
                this.f = cVar2.f();
            }
            m();
        }

        private void m() {
            Throwable th;
            if (this.e.incrementAndGet() != this.d || (th = this.f) == null) {
                return;
            }
            a(th);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[LOOP:0: B:17:0x002a->B:18:0x002c, LOOP_END] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a(int r3, com.facebook.b.c<T> r4, boolean r5) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.b.c> r0 = com.facebook.b.c.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.b.c r4 = (com.facebook.b.c) r4
                monitor-enter(r2)
                int r0 = r2.c     // Catch: java.lang.Throwable -> L39
                com.facebook.b.c r1 = r2.a(r3)     // Catch: java.lang.Throwable -> L39
                if (r4 != r1) goto L37
                int r4 = r2.c     // Catch: java.lang.Throwable -> L39
                if (r3 != r4) goto L18
                goto L37
            L18:
                com.facebook.b.c r4 = r2.l()     // Catch: java.lang.Throwable -> L39
                if (r4 == 0) goto L27
                if (r5 == 0) goto L25
                int r4 = r2.c     // Catch: java.lang.Throwable -> L39
                if (r3 >= r4) goto L25
                goto L27
            L25:
                r3 = r0
                goto L29
            L27:
                r2.c = r3     // Catch: java.lang.Throwable -> L39
            L29:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L39
            L2a:
                if (r0 <= r3) goto L36
                com.facebook.b.c r4 = r2.b(r0)
                r2.a(r4)
                int r0 = r0 + (-1)
                goto L2a
            L36:
                return
            L37:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L39
                return
            L39:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L39
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.b.g.a.a(int, com.facebook.b.c, boolean):void");
        }

        @Nullable
        private synchronized c<T> c(int i, c<T> cVar) {
            c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar2 == l()) {
                return null;
            }
            if (cVar2 != a(i)) {
                return cVar2;
            }
            return b(i);
        }

        private void a(c<T> cVar) {
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar2 != null) {
                cVar2.h();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: IncreasingQualityDataSourceSupplier.java */
        /* renamed from: com.facebook.b.g$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public class C0113a implements e<T> {
            private int b;

            @Override // com.facebook.b.e
            public void onCancellation(c<T> cVar) {
            }

            public C0113a(int i) {
                this.b = i;
            }

            @Override // com.facebook.b.e
            public void onNewResult(c<T> cVar) {
                c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar2.c()) {
                    a.a(a.this, this.b, cVar2);
                } else if (cVar2.b()) {
                    a.b(a.this, this.b, cVar2);
                }
            }

            @Override // com.facebook.b.e
            public void onFailure(c<T> cVar) {
                a.b(a.this, this.b, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.b.e
            public void onProgressUpdate(c<T> cVar) {
                c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (this.b == 0) {
                    a.this.a(cVar2.g());
                }
            }
        }
    }
}
