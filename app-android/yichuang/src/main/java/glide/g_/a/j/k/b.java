package glide.g_.a.j.k;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import glide.g_.a.j.j.d;
import glide.g_.a.j.k.e;
import glide.g_.a.j.l.n;
import java.io.File;
import java.util.List;

/* compiled from: DataCacheGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements e, d.a<Object> {
    public final List<glide.g_.a.j.c> a;
    public final f<?> b;

    /* renamed from: c, reason: collision with root package name */
    public final e.a f1103c;

    /* renamed from: d, reason: collision with root package name */
    public int f1104d;

    /* renamed from: e, reason: collision with root package name */
    public glide.g_.a.j.c f1105e;

    /* renamed from: f, reason: collision with root package name */
    public List<glide.g_.a.j.l.n<File, ?>> f1106f;
    public int g;
    public volatile n.a<?> h;
    public File i;

    public b(f<?> fVar, e.a aVar) {
        this(fVar.c(), fVar, aVar);
    }

    public final boolean a() {
        return this.g < this.f1106f.size();
    }

    @Override // glide.g_.a.j.k.e
    public boolean b() {
        while (true) {
            boolean z = false;
            if (this.f1106f != null && a()) {
                this.h = null;
                while (!z && a()) {
                    List<glide.g_.a.j.l.n<File, ?>> list = this.f1106f;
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
            int i2 = this.f1104d + 1;
            this.f1104d = i2;
            if (i2 >= this.a.size()) {
                return false;
            }
            glide.g_.a.j.c cVar = this.a.get(this.f1104d);
            File b = this.b.d().b(new c(cVar, this.b.o()));
            this.i = b;
            if (b != null) {
                this.f1105e = cVar;
                this.f1106f = this.b.j(b);
                this.g = 0;
            }
        }
    }

    @Override // glide.g_.a.j.j.d.a
    public void c(@NonNull Exception exc) {
        this.f1103c.a(this.f1105e, exc, this.h.f1204c, DataSource.DATA_DISK_CACHE);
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
        this.f1103c.d(this.f1105e, obj, this.h.f1204c, DataSource.DATA_DISK_CACHE, this.f1105e);
    }

    public b(List<glide.g_.a.j.c> list, f<?> fVar, e.a aVar) {
        this.f1104d = -1;
        this.a = list;
        this.b = fVar;
        this.f1103c = aVar;
    }
}
