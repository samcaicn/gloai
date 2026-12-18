package glide.g_.a.j.k.x;

import android.util.Log;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: LruArrayPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j implements glide.g_.a.j.k.x.b {
    public final h<a, Object> a = new h<>();
    public final b b = new b();

    /* renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f1161c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Map<Class<?>, glide.g_.a.j.k.x.a<?>> f1162d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final int f1163e;

    /* renamed from: f, reason: collision with root package name */
    public int f1164f;

    /* compiled from: LruArrayPool.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a implements m {
        public final b a;
        public int b;

        /* renamed from: c, reason: collision with root package name */
        public Class<?> f1165c;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // glide.g_.a.j.k.x.m
        public void a() {
            this.a.c(this);
        }

        public void b(int i, Class<?> cls) {
            this.b = i;
            this.f1165c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.f1165c == aVar.f1165c;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.f1165c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.f1165c + '}';
        }
    }

    /* compiled from: LruArrayPool.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b extends d<a> {
        @Override // glide.g_.a.j.k.x.d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        public a e(int i, Class<?> cls) {
            a b = b();
            b.b(i, cls);
            return b;
        }
    }

    public j(int i) {
        this.f1163e = i;
    }

    @Override // glide.g_.a.j.k.x.b
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                h(this.f1163e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // glide.g_.a.j.k.x.b
    public synchronized void b() {
        h(0);
    }

    @Override // glide.g_.a.j.k.x.b
    public synchronized <T> T c(int i, Class<T> cls) {
        return (T) l(this.b.e(i, cls), cls);
    }

    @Override // glide.g_.a.j.k.x.b
    public synchronized <T> void d(T t) {
        Class<?> cls = t.getClass();
        glide.g_.a.j.k.x.a<T> j = j(cls);
        int c2 = j.c(t);
        int a2 = j.a() * c2;
        if (o(a2)) {
            a e2 = this.b.e(c2, cls);
            this.a.d(e2, t);
            NavigableMap<Integer, Integer> m = m(cls);
            Integer num = (Integer) m.get(Integer.valueOf(e2.b));
            Integer valueOf = Integer.valueOf(e2.b);
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            m.put(valueOf, Integer.valueOf(i));
            this.f1164f += a2;
            g();
        }
    }

    @Override // glide.g_.a.j.k.x.b
    public synchronized <T> T e(int i, Class<T> cls) {
        a e2;
        Integer ceilingKey = m(cls).ceilingKey(Integer.valueOf(i));
        if (p(i, ceilingKey)) {
            e2 = this.b.e(ceilingKey.intValue(), cls);
        } else {
            e2 = this.b.e(i, cls);
        }
        return (T) l(e2, cls);
    }

    public final void f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> m = m(cls);
        Integer num = (Integer) m.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                m.remove(Integer.valueOf(i));
                return;
            } else {
                m.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void g() {
        h(this.f1163e);
    }

    public final void h(int i) {
        while (this.f1164f > i) {
            Object f2 = this.a.f();
            glide.g_.a.p.i.d(f2);
            glide.g_.a.j.k.x.a i2 = i(f2);
            this.f1164f -= i2.c(f2) * i2.a();
            f(i2.c(f2), f2.getClass());
            if (Log.isLoggable(i2.b(), 2)) {
                Log.v(i2.b(), "evicted: " + i2.c(f2));
            }
        }
    }

    public final <T> glide.g_.a.j.k.x.a<T> i(T t) {
        return j(t.getClass());
    }

    public final <T> glide.g_.a.j.k.x.a<T> j(Class<T> cls) {
        glide.g_.a.j.k.x.a<T> aVar = (glide.g_.a.j.k.x.a) this.f1162d.get(cls);
        if (aVar == null) {
            if (cls.equals(int[].class)) {
                aVar = new i();
            } else if (cls.equals(byte[].class)) {
                aVar = new g();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f1162d.put(cls, aVar);
        }
        return aVar;
    }

    @Nullable
    public final <T> T k(a aVar) {
        return (T) this.a.a(aVar);
    }

    public final <T> T l(a aVar, Class<T> cls) {
        glide.g_.a.j.k.x.a<T> j = j(cls);
        T t = (T) k(aVar);
        if (t != null) {
            this.f1164f -= j.c(t) * j.a();
            f(j.c(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(j.b(), 2)) {
            Log.v(j.b(), "Allocated " + aVar.b + " bytes");
        }
        return j.newArray(aVar.b);
    }

    public final NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f1161c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f1161c.put(cls, treeMap);
        return treeMap;
    }

    public final boolean n() {
        int i = this.f1164f;
        return i == 0 || this.f1163e / i >= 2;
    }

    public final boolean o(int i) {
        return i <= this.f1163e / 2;
    }

    public final boolean p(int i, Integer num) {
        return num != null && (n() || num.intValue() <= i * 8);
    }
}
