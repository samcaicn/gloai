package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

/* compiled from: BasePool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a<V> implements com.facebook.common.f.f<V> {
    final com.facebook.common.f.d a;
    final af b;
    final SparseArray<f<V>> c;
    final Set<V> d;
    final C0130a e;
    final C0130a f;
    private final Class<?> g;
    private boolean h;
    private final ag i;

    public abstract V b(int i);

    public void b() {
    }

    public abstract void b(V v);

    public abstract int c(int i);

    public abstract int c(V v);

    public abstract int d(int i);

    public a(com.facebook.common.f.d dVar, af afVar, ag agVar) {
        com.facebook.common.f.d dVar2 = (com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ag agVar2 = (ag) ZeusTransformUtils.wrapperContextForParams(agVar, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = getClass();
        this.a = (com.facebook.common.f.d) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(dVar2), com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        af afVar2 = (af) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(afVar), af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = afVar2;
        this.i = (ag) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(agVar2), ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = new SparseArray<>();
        if (afVar2.f) {
            g();
        } else {
            a(new SparseIntArray(0));
        }
        this.d = com.facebook.common.internal.j.a();
        this.f = new C0130a();
        this.e = new C0130a();
    }

    public void a() {
        this.a.a(this);
        this.i.a(this);
    }

    @Nullable
    public synchronized V a(f<V> fVar) {
        return fVar.c();
    }

    @Override // com.facebook.common.f.f
    public V a(int i) {
        V a;
        f();
        int c2 = c(i);
        synchronized (this) {
            f<V> f = f(c2);
            if (f != null && (a = a((f) f)) != null) {
                com.facebook.common.internal.h.b(this.d.add(a));
                int c3 = c((a<V>) a);
                int d = d(c3);
                this.e.a(d);
                this.f.b(d);
                this.i.a(d);
                i();
                if (com.facebook.common.d.a_.a(2)) {
                    com.facebook.common.d.a_.a(this.g, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(a)), Integer.valueOf(c3));
                }
                return a;
            }
            int d2 = d(c2);
            if (!h(d2)) {
                throw new c(this.b.a, this.e.b, this.f.b, d2);
            }
            this.e.a(d2);
            if (f != null) {
                glide.e();
            }
            V v = null;
            try {
                v = b(c2);
            } catch (Throwable th) {
                synchronized (this) {
                    this.e.b(d2);
                    f<V> f2 = f(c2);
                    if (f2 != null) {
                        f2.f();
                    }
                    com.facebook.common.internal.m.a(th);
                }
            }
            synchronized (this) {
                com.facebook.common.internal.h.b(this.d.add(v));
                d();
                this.i.b(d2);
                i();
                if (com.facebook.common.d.a_.a(2)) {
                    com.facebook.common.d.a_.a(this.g, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v)), Integer.valueOf(c2));
                }
            }
            return v;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r2.f();
     */
    @Override // com.facebook.common.f.f, com.facebook.common.g.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(V r8) {
        /*
            r7 = this;
            com.facebook.common.internal.h.a(r8)
            int r0 = r7.c(r8)
            int r1 = r7.d(r0)
            monitor-enter(r7)
            com.facebook.imagepipeline.memory.f r2 = r7.i(r0)     // Catch: java.lang.Throwable -> Lae
            java.util.Set<V> r3 = r7.d     // Catch: java.lang.Throwable -> Lae
            boolean r3 = r3.remove(r8)     // Catch: java.lang.Throwable -> Lae
            r4 = 2
            if (r3 != 0) goto L3d
            java.lang.Class<?> r2 = r7.g     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "release (free, value unrecognized) (object, size) = (%x, %s)"
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lae
            r5 = 0
            int r6 = java.lang.System.identityHashCode(r8)     // Catch: java.lang.Throwable -> Lae
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> Lae
            r4[r5] = r6     // Catch: java.lang.Throwable -> Lae
            r5 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lae
            r4[r5] = r0     // Catch: java.lang.Throwable -> Lae
            com.facebook.common.d.a_.c(r2, r3, r4)     // Catch: java.lang.Throwable -> Lae
            r7.b(r8)     // Catch: java.lang.Throwable -> Lae
            com.facebook.imagepipeline.memory.ag r8 = r7.i     // Catch: java.lang.Throwable -> Lae
            r8.c(r1)     // Catch: java.lang.Throwable -> Lae
            goto La9
        L3d:
            if (r2 == 0) goto L7e
            boolean r3 = r2.a()     // Catch: java.lang.Throwable -> Lae
            if (r3 != 0) goto L7e
            boolean r3 = r7.e()     // Catch: java.lang.Throwable -> Lae
            if (r3 != 0) goto L7e
            boolean r3 = r7.d(r8)     // Catch: java.lang.Throwable -> Lae
            if (r3 != 0) goto L52
            goto L7e
        L52:
            r2.a(r8)     // Catch: java.lang.Throwable -> Lae
            com.facebook.imagepipeline.memory.a$a r2 = r7.f     // Catch: java.lang.Throwable -> Lae
            r2.a(r1)     // Catch: java.lang.Throwable -> Lae
            com.facebook.imagepipeline.memory.a$a r2 = r7.e     // Catch: java.lang.Throwable -> Lae
            r2.b(r1)     // Catch: java.lang.Throwable -> Lae
            com.facebook.imagepipeline.memory.ag r2 = r7.i     // Catch: java.lang.Throwable -> Lae
            r2.d(r1)     // Catch: java.lang.Throwable -> Lae
            boolean r1 = com.facebook.common.d.a_.a(r4)     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto La9
            java.lang.Class<?> r1 = r7.g     // Catch: java.lang.Throwable -> Lae
            java.lang.String r2 = "release (reuse) (object, size) = (%x, %s)"
            int r8 = java.lang.System.identityHashCode(r8)     // Catch: java.lang.Throwable -> Lae
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> Lae
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lae
            com.facebook.common.d.a_.a(r1, r2, r8, r0)     // Catch: java.lang.Throwable -> Lae
            goto La9
        L7e:
            if (r2 == 0) goto L83
            r2.f()     // Catch: java.lang.Throwable -> Lae
        L83:
            boolean r2 = com.facebook.common.d.a_.a(r4)     // Catch: java.lang.Throwable -> Lae
            if (r2 == 0) goto L9c
            java.lang.Class<?> r2 = r7.g     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "release (free) (object, size) = (%x, %s)"
            int r4 = java.lang.System.identityHashCode(r8)     // Catch: java.lang.Throwable -> Lae
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lae
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lae
            com.facebook.common.d.a_.a(r2, r3, r4, r0)     // Catch: java.lang.Throwable -> Lae
        L9c:
            r7.b(r8)     // Catch: java.lang.Throwable -> Lae
            com.facebook.imagepipeline.memory.a$a r8 = r7.e     // Catch: java.lang.Throwable -> Lae
            r8.b(r1)     // Catch: java.lang.Throwable -> Lae
            com.facebook.imagepipeline.memory.ag r8 = r7.i     // Catch: java.lang.Throwable -> Lae
            r8.c(r1)     // Catch: java.lang.Throwable -> Lae
        La9:
            r7.i()     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lae
            return
        Lae:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lae
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.memory.a.a(java.lang.Object):void");
    }

    @Override // com.facebook.common.f.c
    public void a(com.facebook.common.f.b bVar) {
        c();
    }

    public boolean d(V v) {
        com.facebook.common.internal.h.a(v);
        return true;
    }

    private synchronized void f() {
        boolean z;
        if (e() && this.f.b != 0) {
            z = false;
            com.facebook.common.internal.h.b(z);
        }
        z = true;
        com.facebook.common.internal.h.b(z);
    }

    private synchronized void a(SparseIntArray sparseIntArray) {
        com.facebook.common.internal.h.a(sparseIntArray);
        this.c.clear();
        SparseIntArray sparseIntArray2 = this.b.c;
        if (sparseIntArray2 != null) {
            for (int i = 0; i < sparseIntArray2.size(); i++) {
                int keyAt = sparseIntArray2.keyAt(i);
                this.c.put(keyAt, new f<>(d(keyAt), sparseIntArray2.valueAt(i), sparseIntArray.get(keyAt, 0), this.b.f));
            }
            this.h = false;
        } else {
            this.h = true;
        }
    }

    private synchronized void g() {
        SparseIntArray sparseIntArray = this.b.c;
        if (sparseIntArray != null) {
            b(sparseIntArray);
            this.h = false;
        } else {
            this.h = true;
        }
    }

    private void b(SparseIntArray sparseIntArray) {
        this.c.clear();
        for (int i = 0; i < sparseIntArray.size(); i++) {
            int keyAt = sparseIntArray.keyAt(i);
            this.c.put(keyAt, new f<>(d(keyAt), sparseIntArray.valueAt(i), 0, this.b.f));
        }
    }

    private List<f<V>> h() {
        ArrayList arrayList = new ArrayList(this.c.size());
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(this.c.valueAt(i), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int i2 = fVar.a;
            int i3 = fVar.b;
            int g = fVar.g();
            if (fVar.b() > 0) {
                arrayList.add(fVar);
            }
            this.c.setValueAt(i, new f<>(d(i2), i3, g, this.b.f));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void c() {
        int i;
        List arrayList;
        synchronized (this) {
            if (this.b.f) {
                arrayList = h();
            } else {
                arrayList = new ArrayList(this.c.size());
                SparseIntArray sparseIntArray = new SparseIntArray();
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    f fVar = (f) ZeusTransformUtils.preCheckCast(this.c.valueAt(i2), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (fVar.b() > 0) {
                        arrayList.add(fVar);
                    }
                    sparseIntArray.put(this.c.keyAt(i2), fVar.g());
                }
                a(sparseIntArray);
            }
            this.f.a();
            i();
        }
        b();
        for (i = 0; i < arrayList.size(); i++) {
            f fVar2 = (f) ZeusTransformUtils.preCheckCast(arrayList.get(i), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            while (true) {
                Object d = fVar2.d();
                if (d == null) {
                    break;
                } else {
                    b((a<V>) d);
                }
            }
        }
    }

    synchronized void d() {
        if (e()) {
            e(this.b.b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    synchronized void e(int i) {
        int min = Math.min((this.e.b + this.f.b) - i, this.f.b);
        if (min <= 0) {
            return;
        }
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(this.g, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i), Integer.valueOf(this.e.b + this.f.b), Integer.valueOf(min));
        }
        i();
        for (int i2 = 0; i2 < this.c.size() && min > 0; i2++) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(this.c.valueAt(i2), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            while (min > 0) {
                Object d = fVar.d();
                if (d == null) {
                    break;
                }
                b((a<V>) d);
                min -= fVar.a;
                this.f.b(fVar.a);
            }
        }
        i();
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(this.g, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i), Integer.valueOf(this.e.b + this.f.b));
        }
    }

    private synchronized f<V> i(int i) {
        return (f) ZeusTransformUtils.preCheckCast(this.c.get(i), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    synchronized f<V> f(int i) {
        f<V> fVar = (f) ZeusTransformUtils.preCheckCast(this.c.get(i), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (fVar == null && this.h) {
            if (com.facebook.common.d.a_.a(2)) {
                com.facebook.common.d.a_.a(this.g, "creating new bucket %s", Integer.valueOf(i));
            }
            f<V> g = g(i);
            this.c.put(i, g);
            return g;
        }
        return fVar;
    }

    f<V> g(int i) {
        return new f<>(d(i), CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, 0, this.b.f);
    }

    synchronized boolean e() {
        boolean z;
        z = this.e.b + this.f.b > this.b.b;
        if (z) {
            this.i.b();
        }
        return z;
    }

    synchronized boolean h(int i) {
        int i2 = this.b.a;
        if (i > i2 - this.e.b) {
            this.i.c();
            return false;
        }
        int i3 = this.b.b;
        if (i > i3 - (this.e.b + this.f.b)) {
            e(i3 - i);
        }
        if (i <= i2 - (this.e.b + this.f.b)) {
            return true;
        }
        this.i.c();
        return false;
    }

    private void i() {
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(this.g, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.e.a), Integer.valueOf(this.e.b), Integer.valueOf(this.f.a), Integer.valueOf(this.f.b));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BasePool.java */
    /* renamed from: com.facebook.imagepipeline.memory.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0130a {
        int a;
        int b;

        C0130a() {
        }

        public void a(int i) {
            this.a++;
            this.b += i;
        }

        public void b(int i) {
            int i2;
            int i3 = this.b;
            if (i3 >= i && (i2 = this.a) > 0) {
                this.a = i2 - 1;
                this.b = i3 - i;
            } else {
                com.facebook.common.d.a_.d("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i), Integer.valueOf(this.b), Integer.valueOf(this.a));
            }
        }

        public void a() {
            this.a = 0;
            this.b = 0;
        }
    }

    /* compiled from: BasePool.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends RuntimeException {
        public b(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    /* compiled from: BasePool.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c extends RuntimeException {
        public c(int i, int i2, int i3, int i4) {
            super("Pool hard cap violation? Hard cap = " + i + " Used size = " + i2 + " Free size = " + i3 + " Request size = " + i4);
        }
    }
}
