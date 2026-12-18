package glide.g_.a.j.k;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import glide.g_.a.p.k.a;

/* compiled from: LockedResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r<Z> implements s<Z>, a.f {

    /* renamed from: e, reason: collision with root package name */
    public static final Pools.Pool<r<?>> f1142e = glide.g_.a.p.k.a.d(20, new a());
    public final glide.g_.a.p.k.c a = glide.g_.a.p.k.c.a();
    public s<Z> b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1143c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1144d;

    /* compiled from: LockedResource.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements a.d<r<?>> {
        @Override // glide.g_.a.p.k.a.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r<?> create() {
            return new r<>();
        }
    }

    @NonNull
    public static <Z> r<Z> e(s<Z> sVar) {
        r<Z> rVar = (r) f1142e.acquire();
        glide.g_.a.p.i.d(rVar);
        r<Z> rVar2 = rVar;
        rVar2.d(sVar);
        return rVar2;
    }

    @Override // glide.g_.a.j.k.s
    public synchronized void a() {
        this.a.c();
        this.f1144d = true;
        if (!this.f1143c) {
            this.b.a();
            f();
        }
    }

    @Override // glide.g_.a.p.k.a.f
    @NonNull
    public glide.g_.a.p.k.c b() {
        return this.a;
    }

    @Override // glide.g_.a.j.k.s
    @NonNull
    public Class<Z> c() {
        return this.b.c();
    }

    public final void d(s<Z> sVar) {
        this.f1144d = false;
        this.f1143c = true;
        this.b = sVar;
    }

    public final void f() {
        this.b = null;
        f1142e.release(this);
    }

    public synchronized void g() {
        this.a.c();
        if (this.f1143c) {
            this.f1143c = false;
            if (this.f1144d) {
                a();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // glide.g_.a.j.k.s
    @NonNull
    public Z get() {
        return this.b.get();
    }

    @Override // glide.g_.a.j.k.s
    public int getSize() {
        return this.b.getSize();
    }
}
