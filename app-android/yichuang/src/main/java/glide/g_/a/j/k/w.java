package glide.g_.a.j.k;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import glide.g_.a.j.j.d;
import glide.g_.a.j.k.e;
import glide.g_.a.j.l.n;
import java.util.Collections;
import java.util.List;

/* compiled from: SourceGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class w implements e, e.a {
    public final f<?> a;
    public final e.a b;

    /* renamed from: c, reason: collision with root package name */
    public int f1153c;

    /* renamed from: d, reason: collision with root package name */
    public b f1154d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1155e;

    /* renamed from: f, reason: collision with root package name */
    public volatile n.a<?> f1156f;
    public c g;

    /* compiled from: SourceGenerator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements d.a<Object> {
        public final /* synthetic */ n.a a;

        public a(n.a aVar) {
            this.a = aVar;
        }

        @Override // glide.g_.a.j.j.d.a
        public void c(@NonNull Exception exc) {
            if (w.this.g(this.a)) {
                w.this.i(this.a, exc);
            }
        }

        @Override // glide.g_.a.j.j.d.a
        public void e(@Nullable Object obj) {
            if (w.this.g(this.a)) {
                w.this.h(this.a, obj);
            }
        }
    }

    public w(f<?> fVar, e.a aVar) {
        this.a = fVar;
        this.b = aVar;
    }

    @Override // glide.g_.a.j.k.e.a
    public void a(glide.g_.a.j.c cVar, Exception exc, glide.g_.a.j.j.d<?> dVar, DataSource dataSource) {
        this.b.a(cVar, exc, dVar, this.f1156f.f1204c.getDataSource());
    }

    @Override // glide.g_.a.j.k.e
    public boolean b() {
        Object obj = this.f1155e;
        if (obj != null) {
            this.f1155e = null;
            e(obj);
        }
        b bVar = this.f1154d;
        if (bVar != null && bVar.b()) {
            return true;
        }
        this.f1154d = null;
        this.f1156f = null;
        boolean z = false;
        while (!z && f()) {
            List<n.a<?>> g = this.a.g();
            int i = this.f1153c;
            this.f1153c = i + 1;
            this.f1156f = g.get(i);
            if (this.f1156f != null && (this.a.e().c(this.f1156f.f1204c.getDataSource()) || this.a.t(this.f1156f.f1204c.a()))) {
                j(this.f1156f);
                z = true;
            }
        }
        return z;
    }

    @Override // glide.g_.a.j.k.e.a
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // glide.g_.a.j.k.e
    public void cancel() {
        n.a<?> aVar = this.f1156f;
        if (aVar != null) {
            aVar.f1204c.cancel();
        }
    }

    @Override // glide.g_.a.j.k.e.a
    public void d(glide.g_.a.j.c cVar, Object obj, glide.g_.a.j.j.d<?> dVar, DataSource dataSource, glide.g_.a.j.c cVar2) {
        this.b.d(cVar, obj, dVar, this.f1156f.f1204c.getDataSource(), cVar);
    }

    public final void e(Object obj) {
        long b = glide.g_.a.p.e.b();
        try {
            glide.g_.a.j.a<X> p = this.a.p(obj);
            d dVar = new d(p, obj, this.a.k());
            this.g = new c(this.f1156f.a, this.a.o());
            this.a.d().a(this.g, dVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.g + ", data: " + obj + ", encoder: " + p + ", duration: " + glide.g_.a.p.e.a(b));
            }
            this.f1156f.f1204c.b();
            this.f1154d = new b(Collections.singletonList(this.f1156f.a), this.a, this);
        } catch (Throwable th) {
            this.f1156f.f1204c.b();
            throw th;
        }
    }

    public final boolean f() {
        return this.f1153c < this.a.g().size();
    }

    public boolean g(n.a<?> aVar) {
        n.a<?> aVar2 = this.f1156f;
        return aVar2 != null && aVar2 == aVar;
    }

    public void h(n.a<?> aVar, Object obj) {
        h e2 = this.a.e();
        if (obj != null && e2.c(aVar.f1204c.getDataSource())) {
            this.f1155e = obj;
            this.b.c();
        } else {
            e.a aVar2 = this.b;
            glide.g_.a.j.c cVar = aVar.a;
            glide.g_.a.j.j.d<?> dVar = aVar.f1204c;
            aVar2.d(cVar, obj, dVar, dVar.getDataSource(), this.g);
        }
    }

    public void i(n.a<?> aVar, @NonNull Exception exc) {
        e.a aVar2 = this.b;
        c cVar = this.g;
        glide.g_.a.j.j.d<?> dVar = aVar.f1204c;
        aVar2.a(cVar, exc, dVar, dVar.getDataSource());
    }

    public final void j(n.a<?> aVar) {
        this.f1156f.f1204c.d(this.a.l(), new a(aVar));
    }
}
