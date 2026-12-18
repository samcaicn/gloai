package glide.g_.a.j.k;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DecodeJob;
import glide.g_.a.j.l.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: DecodeHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class f<Transcode> {
    public final List<n.a<?>> a = new ArrayList();
    public final List<glide.g_.a.j.c> b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public glide.g_.a.d f1109c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1110d;

    /* renamed from: e, reason: collision with root package name */
    public int f1111e;

    /* renamed from: f, reason: collision with root package name */
    public int f1112f;
    public Class<?> g;
    public DecodeJob.e h;
    public glide.g_.a.j.f i;
    public Map<Class<?>, glide.g_.a.j.i<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public glide.g_.a.j.c n;
    public Priority o;
    public h p;
    public boolean q;
    public boolean r;

    public void a() {
        this.f1109c = null;
        this.f1110d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.m = false;
    }

    public glide.g_.a.j.k.x.b b() {
        return this.f1109c.b();
    }

    public List<glide.g_.a.j.c> c() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            List<n.a<?>> g = g();
            int size = g.size();
            for (int i = 0; i < size; i++) {
                n.a<?> aVar = g.get(i);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.b.size(); i2++) {
                    if (!this.b.contains(aVar.b.get(i2))) {
                        this.b.add(aVar.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    public glide.g_.a.j.k.y.a d() {
        return this.h.a();
    }

    public h e() {
        return this.p;
    }

    public int f() {
        return this.f1112f;
    }

    public List<n.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List i = this.f1109c.h().i(this.f1110d);
            int size = i.size();
            for (int i2 = 0; i2 < size; i2++) {
                n.a<?> b = ((glide.g_.a.j.l.n) i.get(i2)).b(this.f1110d, this.f1111e, this.f1112f, this.i);
                if (b != null) {
                    this.a.add(b);
                }
            }
        }
        return this.a;
    }

    public <Data> q<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f1109c.h().h(cls, this.g, this.k);
    }

    public Class<?> i() {
        return this.f1110d.getClass();
    }

    public List<glide.g_.a.j.l.n<File, ?>> j(File file) {
        return this.f1109c.h().i(file);
    }

    public glide.g_.a.j.f k() {
        return this.i;
    }

    public Priority l() {
        return this.o;
    }

    public List<Class<?>> m() {
        return this.f1109c.h().j(this.f1110d.getClass(), this.g, this.k);
    }

    public <Z> glide.g_.a.j.h<Z> n(s<Z> sVar) {
        return this.f1109c.h().k(sVar);
    }

    public glide.g_.a.j.c o() {
        return this.n;
    }

    public <X> glide.g_.a.j.a<X> p(X x) {
        return this.f1109c.h().m(x);
    }

    public Class<?> q() {
        return this.k;
    }

    public <Z> glide.g_.a.j.i<Z> r(Class<Z> cls) {
        glide.g_.a.j.i<Z> iVar = (glide.g_.a.j.i) this.j.get(cls);
        if (iVar == null) {
            Iterator<Map.Entry<Class<?>, glide.g_.a.j.i<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, glide.g_.a.j.i<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    iVar = (glide.g_.a.j.i) next.getValue();
                    break;
                }
            }
        }
        if (iVar != null) {
            return iVar;
        }
        if (this.j.isEmpty() && this.q) {
            throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        }
        return glide.g_.a.j.m.c.c();
    }

    public int s() {
        return this.f1111e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean t(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <R> void u(glide.g_.a.d dVar, Object obj, glide.g_.a.j.c cVar, int i, int i2, h hVar, Class<?> cls, Class<R> cls2, Priority priority, glide.g_.a.j.f fVar, Map<Class<?>, glide.g_.a.j.i<?>> map, boolean z, boolean z2, DecodeJob.e eVar) {
        this.f1109c = dVar;
        this.f1110d = obj;
        this.n = cVar;
        this.f1111e = i;
        this.f1112f = i2;
        this.p = hVar;
        this.g = cls;
        this.h = eVar;
        this.k = cls2;
        this.o = priority;
        this.i = fVar;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    public boolean v(s<?> sVar) {
        return this.f1109c.h().n(sVar);
    }

    public boolean w() {
        return this.r;
    }

    public boolean x(glide.g_.a.j.c cVar) {
        List<n.a<?>> g = g();
        int size = g.size();
        for (int i = 0; i < size; i++) {
            if (g.get(i).a.equals(cVar)) {
                return true;
            }
        }
        return false;
    }
}
