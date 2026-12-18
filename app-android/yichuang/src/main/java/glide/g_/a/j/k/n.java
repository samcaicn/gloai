package glide.g_.a.j.k;

import androidx.annotation.NonNull;

/* compiled from: EngineResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n<Z> implements s<Z> {
    public final boolean a;
    public final boolean b;

    /* renamed from: c, reason: collision with root package name */
    public final s<Z> f1137c;

    /* renamed from: d, reason: collision with root package name */
    public final a f1138d;

    /* renamed from: e, reason: collision with root package name */
    public final glide.g_.a.j.c f1139e;

    /* renamed from: f, reason: collision with root package name */
    public int f1140f;
    public boolean g;

    /* compiled from: EngineResource.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a {
        void d(glide.g_.a.j.c cVar, n<?> nVar);
    }

    public n(s<Z> sVar, boolean z, boolean z2, glide.g_.a.j.c cVar, a aVar) {
        glide.g_.a.p.i.d(sVar);
        this.f1137c = sVar;
        this.a = z;
        this.b = z2;
        this.f1139e = cVar;
        glide.g_.a.p.i.d(aVar);
        this.f1138d = aVar;
    }

    @Override // glide.g_.a.j.k.s
    public synchronized void a() {
        if (this.f1140f <= 0) {
            if (!this.g) {
                this.g = true;
                if (this.b) {
                    this.f1137c.a();
                }
            } else {
                throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
    }

    public synchronized void b() {
        if (!this.g) {
            this.f1140f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    @Override // glide.g_.a.j.k.s
    @NonNull
    public Class<Z> c() {
        return this.f1137c.c();
    }

    public s<Z> d() {
        return this.f1137c;
    }

    public boolean e() {
        return this.a;
    }

    public void f() {
        boolean z;
        synchronized (this) {
            int i = this.f1140f;
            if (i > 0) {
                z = true;
                int i2 = i - 1;
                this.f1140f = i2;
                if (i2 != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.f1138d.d(this.f1139e, this);
        }
    }

    @Override // glide.g_.a.j.k.s
    @NonNull
    public Z get() {
        return this.f1137c.get();
    }

    @Override // glide.g_.a.j.k.s
    public int getSize() {
        return this.f1137c.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.f1138d + ", key=" + this.f1139e + ", acquired=" + this.f1140f + ", isRecycled=" + this.g + ", resource=" + this.f1137c + '}';
    }
}
