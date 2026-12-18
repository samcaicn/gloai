package f.g_.a.j.l;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import f.g_.a.j.j.d;
import f.g_.a.j.l.n;

/* compiled from: UnitModelLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class v<Model> implements n<Model, Model> {
    public static final v<?> a = new v<>();

    /* compiled from: UnitModelLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a<Model> implements o<Model, Model> {
        public static final a<?> a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) a;
        }

        @Override // f.g_.a.j.l.o
        @NonNull
        public n<Model, Model> b(r rVar) {
            return v.c();
        }
    }

    /* compiled from: UnitModelLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b<Model> implements f.g_.a.j.j.d<Model> {
        public final Model a;

        public b(Model model) {
            this.a = model;
        }

        @Override // f.g_.a.j.j.d
        @NonNull
        public Class<Model> a() {
            return (Class<Model>) this.a.getClass();
        }

        @Override // f.g_.a.j.j.d
        public void b() {
        }

        @Override // f.g_.a.j.j.d
        public void cancel() {
        }

        @Override // f.g_.a.j.j.d
        public void d(@NonNull Priority priority, @NonNull d.a<? super Model> aVar) {
            aVar.e(this.a);
        }

        @Override // f.g_.a.j.j.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    @Deprecated
    public v() {
    }

    public static <T> v<T> c() {
        return (v<T>) a;
    }

    @Override // f.g_.a.j.l.n
    public boolean a(@NonNull Model model) {
        return true;
    }

    @Override // f.g_.a.j.l.n
    public n.a<Model> b(@NonNull Model model, int i, int i2, @NonNull f.g_.a.j.f fVar) {
        return new n.a<>(new f.g_.a.o.d(model), new b(model));
    }
}
