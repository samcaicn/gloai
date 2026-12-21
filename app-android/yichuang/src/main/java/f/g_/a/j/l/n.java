package f.g_.a.j.l;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* compiled from: ModelLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public interface n<Model, Data> {

    /* compiled from: ModelLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a<Data> {
        public final f.g_.a.j.c a;
        public final List<f.g_.a.j.c> b;

        /* renamed from: c, reason: collision with root package name */
        public final f.g_.a.j.j.d<Data> f1204c;

        public a(@NonNull f.g_.a.j.c cVar, @NonNull f.g_.a.j.j.d<Data> dVar) {
            this(cVar, Collections.emptyList(), dVar);
        }

        public a(@NonNull f.g_.a.j.c cVar, @NonNull List<f.g_.a.j.c> list, @NonNull f.g_.a.j.j.d<Data> dVar) {
            f.g_.a.p.i.d(cVar);
            this.a = cVar;
            f.g_.a.p.i.d(list);
            this.b = list;
            f.g_.a.p.i.d(dVar);
            this.f1204c = dVar;
        }
    }

    boolean a(@NonNull Model model);

    @Nullable
    a<Data> b(@NonNull Model model, int i, int i2, @NonNull f.g_.a.j.f fVar);
}
