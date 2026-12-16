package f.g.a.j.l;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import f.g.a.j.j.d;
import f.g.a.j.l.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: MultiModelLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class q<Model, Data> implements n<Model, Data> {
    public final List<n<Model, Data>> a;
    public final Pools.Pool<List<Throwable>> b;

    /* compiled from: MultiModelLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a<Data> implements f.g.a.j.j.d<Data>, d.a<Data> {
        public final List<f.g.a.j.j.d<Data>> a;
        public final Pools.Pool<List<Throwable>> b;

        /* renamed from: c, reason: collision with root package name */
        public int f1205c;

        /* renamed from: d, reason: collision with root package name */
        public Priority f1206d;

        /* renamed from: e, reason: collision with root package name */
        public d.a<? super Data> f1207e;

        /* renamed from: f, reason: collision with root package name */
        @Nullable
        public List<Throwable> f1208f;
        public boolean g;

        public a(@NonNull List<f.g.a.j.j.d<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.b = pool;
            f.g.a.p.i.c(list);
            this.a = list;
            this.f1205c = 0;
        }

        @Override // f.g.a.j.j.d
        @NonNull
        public Class<Data> a() {
            return this.a.get(0).a();
        }

        @Override // f.g.a.j.j.d
        public void b() {
            List<Throwable> list = this.f1208f;
            if (list != null) {
                this.b.release(list);
            }
            this.f1208f = null;
            Iterator<f.g.a.j.j.d<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // f.g.a.j.j.d.a
        public void c(@NonNull Exception exc) {
            List<Throwable> list = this.f1208f;
            f.g.a.p.i.d(list);
            list.add(exc);
            f();
        }

        @Override // f.g.a.j.j.d
        public void cancel() {
            this.g = true;
            Iterator<f.g.a.j.j.d<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // f.g.a.j.j.d
        public void d(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            this.f1206d = priority;
            this.f1207e = aVar;
            this.f1208f = (List) this.b.acquire();
            this.a.get(this.f1205c).d(priority, this);
            if (this.g) {
                cancel();
            }
        }

        @Override // f.g.a.j.j.d.a
        public void e(@Nullable Data data) {
            if (data != null) {
                this.f1207e.e(data);
            } else {
                f();
            }
        }

        public final void f() {
            if (this.g) {
                return;
            }
            if (this.f1205c < this.a.size() - 1) {
                this.f1205c++;
                d(this.f1206d, this.f1207e);
            } else {
                f.g.a.p.i.d(this.f1208f);
                this.f1207e.c(new GlideException("Fetch failed", new ArrayList(this.f1208f)));
            }
        }

        @Override // f.g.a.j.j.d
        @NonNull
        public DataSource getDataSource() {
            return this.a.get(0).getDataSource();
        }
    }

    public q(@NonNull List<n<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.a = list;
        this.b = pool;
    }

    @Override // f.g.a.j.l.n
    public boolean a(@NonNull Model model) {
        Iterator<n<Model, Data>> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // f.g.a.j.l.n
    public n.a<Data> b(@NonNull Model model, int i, int i2, @NonNull f.g.a.j.f fVar) {
        n.a<Data> b;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        f.g.a.j.c cVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            n<Model, Data> nVar = this.a.get(i3);
            if (nVar.a(model) && (b = nVar.b(model, i, i2, fVar)) != null) {
                cVar = b.a;
                arrayList.add(b.f1204c);
            }
        }
        if (arrayList.isEmpty() || cVar == null) {
            return null;
        }
        return new n.a<>(cVar, new a(arrayList, this.b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }
}
