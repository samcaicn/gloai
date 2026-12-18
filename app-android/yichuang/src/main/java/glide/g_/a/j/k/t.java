package glide.g_.a.j.k;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import glide.g_.a.j.j.d;
import glide.g_.a.j.k.e;
import glide.g_.a.j.l.n;
import java.io.File;
import java.util.List;

/* compiled from: ResourceCacheGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class t implements e, d.a<Object> {
    public final e.a a;
    public final f<?> b;

    /* renamed from: c, reason: collision with root package name */
    public int f1145c;

    /* renamed from: d, reason: collision with root package name */
    public int f1146d = -1;

    /* renamed from: e, reason: collision with root package name */
    public glide.g_.a.j.c f1147e;

    /* renamed from: f, reason: collision with root package name */
    public List<glide.g_.a.j.l.n<File, ?>> f1148f;
    public int g;
    public volatile n.a<?> h;
    public File i;
    public u j;

    public t(f<?> fVar, e.a aVar) {
        this.b = fVar;
        this.a = aVar;
    }

    public final boolean a() {
        return this.g < this.f1148f.size();
    }

    @Override // glide.g_.a.j.k.e
    public boolean b() {
        List<glide.g_.a.j.c> c2 = this.b.c();
        boolean z = false;
        if (c2.isEmpty()) {
            return false;
        }
        List<Class<?>> m = this.b.m();
        if (m.isEmpty()) {
            if (File.class.equals(this.b.q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.q());
        }
        while (true) {
            if (this.f1148f != null && a()) {
                this.h = null;
                while (!z && a()) {
                    List<glide.g_.a.j.l.n<File, ?>> list = this.f1148f;
                    int i = this.g;
                    this.g = i + 1;
                    this.h = list.get(i).b(this.i, this.b.s(), this.b.f(), this.b.k());
                    if (this.h != null && this.b.t(this.h.f1204c.a())) {
                        this.h.f1204c.d(this.b.l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f1146d + 1;
            this.f1146d = i2;
            if (i2 >= m.size()) {
                int i3 = this.f1145c + 1;
                this.f1145c = i3;
                if (i3 >= c2.size()) {
                    return false;
                }
                this.f1146d = 0;
            }
            glide.g_.a.j.c cVar = c2.get(this.f1145c);
            Class<?> cls = m.get(this.f1146d);
            this.j = new u(this.b.b(), cVar, this.b.o(), this.b.s(), this.b.f(), this.b.r(cls), cls, this.b.k());
            File b = this.b.d().b(this.j);
            this.i = b;
            if (b != null) {
                this.f1147e = cVar;
                this.f1148f = this.b.j(b);
                this.g = 0;
            }
        }
    }

    @Override // glide.g_.a.j.j.d.a
    public void c(@NonNull Exception exc) {
        this.a.a(this.j, exc, this.h.f1204c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // glide.g_.a.j.k.e
    public void cancel() {
        n.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.f1204c.cancel();
        }
    }

    @Override // glide.g_.a.j.j.d.a
    public void e(Object obj) {
        this.a.d(this.f1147e, obj, this.h.f1204c, DataSource.RESOURCE_DISK_CACHE, this.j);
    }
}
