package f.g_.a.j.k;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import f.g_.a.j.k.n;
import f.g_.a.j.k.y.a;
import f.g_.a.j.k.y.h;
import f.g_.a.p.k.a;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: Engine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i implements k, h.a, n.a {
    public static final boolean i = Log.isLoggable("Engine", 2);
    public final p a;
    public final m b;

    /* renamed from: c, reason: collision with root package name */
    public final f.g_.a.j.k.y.h f1119c;

    /* renamed from: d, reason: collision with root package name */
    public final b f1120d;

    /* renamed from: e, reason: collision with root package name */
    public final v f1121e;

    /* renamed from: f, reason: collision with root package name */
    public final c f1122f;
    public final a g;
    public final f.g_.a.j.k.a h;

    /* compiled from: Engine.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a {
        public final DecodeJob.e a;
        public final Pools.Pool<DecodeJob<?>> b = f.g_.a.p.k.a.d(150, new C0048a());

        /* renamed from: c, reason: collision with root package name */
        public int f1123c;

        /* compiled from: Engine.java */
        /* renamed from: f.g_.a.j.k.i$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public class C0048a implements a.d<DecodeJob<?>> {
            public C0048a() {
            }

            @Override // f.g_.a.p.k.a.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.a, aVar.b);
            }
        }

        public a(DecodeJob.e eVar) {
            this.a = eVar;
        }

        public <R> DecodeJob<R> a(f.g_.a.d dVar, Object obj, l lVar, f.g_.a.j.c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, f.g_.a.j.i<?>> map, boolean z, boolean z2, boolean z3, f.g_.a.j.f fVar, DecodeJob.b<R> bVar) {
            DecodeJob<R> decodeJob = (DecodeJob) this.b.acquire();
            f.g_.a.p.i.d(decodeJob);
            DecodeJob<R> decodeJob2 = decodeJob;
            int i3 = this.f1123c;
            this.f1123c = i3 + 1;
            decodeJob2.n(dVar, obj, lVar, cVar, i, i2, cls, cls2, priority, hVar, map, z, z2, z3, fVar, bVar, i3);
            return decodeJob2;
        }
    }

    /* compiled from: Engine.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b {
        public final f.g_.a.j.k.z.a a;
        public final f.g_.a.j.k.z.a b;

        /* renamed from: c, reason: collision with root package name */
        public final f.g_.a.j.k.z.a f1124c;

        /* renamed from: d, reason: collision with root package name */
        public final f.g_.a.j.k.z.a f1125d;

        /* renamed from: e, reason: collision with root package name */
        public final k f1126e;

        /* renamed from: f, reason: collision with root package name */
        public final n.a f1127f;
        public final Pools.Pool<j<?>> g = f.g_.a.p.k.a.d(150, new a());

        /* compiled from: Engine.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public class a implements a.d<j<?>> {
            public a() {
            }

            @Override // f.g_.a.p.k.a.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public j<?> create() {
                b bVar = b.this;
                return new j<>(bVar.a, bVar.b, bVar.f1124c, bVar.f1125d, bVar.f1126e, bVar.f1127f, bVar.g);
            }
        }

        public b(f.g_.a.j.k.z.a aVar, f.g_.a.j.k.z.a aVar2, f.g_.a.j.k.z.a aVar3, f.g_.a.j.k.z.a aVar4, k kVar, n.a aVar5) {
            this.a = aVar;
            this.b = aVar2;
            this.f1124c = aVar3;
            this.f1125d = aVar4;
            this.f1126e = kVar;
            this.f1127f = aVar5;
        }

        public <R> j<R> a(f.g_.a.j.c cVar, boolean z, boolean z2, boolean z3, boolean z4) {
            j<R> jVar = (j) this.g.acquire();
            f.g_.a.p.i.d(jVar);
            j<R> jVar2 = jVar;
            jVar2.l(cVar, z, z2, z3, z4);
            return jVar2;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class c implements DecodeJob.e {
        public final a.InterfaceC0049a a;
        public volatile f.g_.a.j.k.y.a b;

        public c(a.InterfaceC0049a interfaceC0049a) {
            this.a = interfaceC0049a;
        }

        public f.g_.a.j.k.y.a a() {
            if (this.b == null) {
                synchronized (this) {
                    if (this.b == null) {
                        this.b = this.a.build();
                    }
                    if (this.b == null) {
                        this.b = new f.g_.a.j.k.y.b();
                    }
                }
            }
            return this.b;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class d {
        public final j<?> a;
        public final f.g_.a.n.f b;

        public d(f.g_.a.n.f fVar, j<?> jVar) {
            this.b = fVar;
            this.a = jVar;
        }

        public void a() {
            synchronized (i.this) {
                this.a.r(this.b);
            }
        }
    }

    public i(f.g_.a.j.k.y.h hVar, a.InterfaceC0049a interfaceC0049a, f.g_.a.j.k.z.a aVar, f.g_.a.j.k.z.a aVar2, f.g_.a.j.k.z.a aVar3, f.g_.a.j.k.z.a aVar4, boolean z) {
        this(hVar, interfaceC0049a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z);
    }

    public static void j(String str, long j, f.g_.a.j.c cVar) {
        Log.v("Engine", str + " in " + f.g_.a.p.e.a(j) + "ms, key: " + cVar);
    }

    @Override // f.g_.a.j.k.y.h.a
    public void a(@NonNull s<?> sVar) {
        this.f1121e.a(sVar, true);
    }

    @Override // f.g_.a.j.k.k
    public synchronized void b(j<?> jVar, f.g_.a.j.c cVar, n<?> nVar) {
        if (nVar != null) {
            if (nVar.e()) {
                this.h.a(cVar, nVar);
            }
        }
        this.a.d(cVar, jVar);
    }

    @Override // f.g_.a.j.k.k
    public synchronized void c(j<?> jVar, f.g_.a.j.c cVar) {
        this.a.d(cVar, jVar);
    }

    @Override // f.g_.a.j.k.n.a
    public void d(f.g_.a.j.c cVar, n<?> nVar) {
        this.h.d(cVar);
        if (nVar.e()) {
            this.f1119c.c(cVar, nVar);
        } else {
            this.f1121e.a(nVar, false);
        }
    }

    public final n<?> e(f.g_.a.j.c cVar) {
        s<?> d2 = this.f1119c.d(cVar);
        if (d2 == null) {
            return null;
        }
        if (d2 instanceof n) {
            return (n) d2;
        }
        return new n<>(d2, true, true, cVar, this);
    }

    public <R> d f(f.g_.a.d dVar, Object obj, f.g_.a.j.c cVar, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, f.g_.a.j.i<?>> map, boolean z, boolean z2, f.g_.a.j.f fVar, boolean z3, boolean z4, boolean z5, boolean z6, f.g_.a.n.f fVar2, Executor executor) {
        long b2 = i ? f.g_.a.p.e.b() : 0L;
        l a2 = this.b.a(obj, cVar, i2, i3, map, cls, cls2, fVar);
        synchronized (this) {
            n<?> i4 = i(a2, z3, b2);
            if (i4 == null) {
                return l(dVar, obj, cVar, i2, i3, cls, cls2, priority, hVar, map, z, z2, fVar, z3, z4, z5, z6, fVar2, executor, a2, b2);
            }
            fVar2.c(i4, DataSource.MEMORY_CACHE);
            return null;
        }
    }

    @Nullable
    public final n<?> g(f.g_.a.j.c cVar) {
        n<?> e2 = this.h.e(cVar);
        if (e2 != null) {
            e2.b();
        }
        return e2;
    }

    public final n<?> h(f.g_.a.j.c cVar) {
        n<?> e2 = e(cVar);
        if (e2 != null) {
            e2.b();
            this.h.a(cVar, e2);
        }
        return e2;
    }

    @Nullable
    public final n<?> i(l lVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        n<?> g = g(lVar);
        if (g != null) {
            if (i) {
                j("Loaded resource from active resources", j, lVar);
            }
            return g;
        }
        n<?> h = h(lVar);
        if (h == null) {
            return null;
        }
        if (i) {
            j("Loaded resource from cache", j, lVar);
        }
        return h;
    }

    public void k(s<?> sVar) {
        if (sVar instanceof n) {
            ((n) sVar).f();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    public final <R> d l(f.g_.a.d dVar, Object obj, f.g_.a.j.c cVar, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, f.g_.a.j.i<?>> map, boolean z, boolean z2, f.g_.a.j.f fVar, boolean z3, boolean z4, boolean z5, boolean z6, f.g_.a.n.f fVar2, Executor executor, l lVar, long j) {
        j<?> a2 = this.a.a(lVar, z6);
        if (a2 != null) {
            a2.e(fVar2, executor);
            if (i) {
                j("Added to existing load", j, lVar);
            }
            return new d(fVar2, a2);
        }
        j<R> a3 = this.f1120d.a(lVar, z3, z4, z5, z6);
        DecodeJob<R> a4 = this.g.a(dVar, obj, lVar, cVar, i2, i3, cls, cls2, priority, hVar, map, z, z2, z6, fVar, a3);
        this.a.c(lVar, a3);
        a3.e(fVar2, executor);
        a3.s(a4);
        if (i) {
            j("Started new load", j, lVar);
        }
        return new d(fVar2, a3);
    }

    @VisibleForTesting
    public i(f.g_.a.j.k.y.h hVar, a.InterfaceC0049a interfaceC0049a, f.g_.a.j.k.z.a aVar, f.g_.a.j.k.z.a aVar2, f.g_.a.j.k.z.a aVar3, f.g_.a.j.k.z.a aVar4, p pVar, m mVar, f.g_.a.j.k.a aVar5, b bVar, a aVar6, v vVar, boolean z) {
        this.f1119c = hVar;
        c cVar = new c(interfaceC0049a);
        this.f1122f = cVar;
        f.g_.a.j.k.a aVar7 = aVar5 == null ? new f.g_.a.j.k.a(z) : aVar5;
        this.h = aVar7;
        aVar7.f(this);
        this.b = mVar == null ? new m() : mVar;
        this.a = pVar == null ? new p() : pVar;
        this.f1120d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.g = aVar6 == null ? new a(cVar) : aVar6;
        this.f1121e = vVar == null ? new v() : vVar;
        hVar.e(this);
    }
}
