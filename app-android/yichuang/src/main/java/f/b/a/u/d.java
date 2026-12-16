package f.b.a.u;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.List;

/* compiled from: AnimatableValueParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    @Nullable
    public static <T> List<f.b.a.w.a<T>> a(JsonReader jsonReader, float f2, f.b.a.d dVar, j0<T> j0Var) {
        return r.a(jsonReader, dVar, f2, j0Var);
    }

    @Nullable
    public static <T> List<f.b.a.w.a<T>> b(JsonReader jsonReader, f.b.a.d dVar, j0<T> j0Var) {
        return r.a(jsonReader, dVar, 1.0f, j0Var);
    }

    public static f.b.a.s.i.a c(JsonReader jsonReader, f.b.a.d dVar) {
        return new f.b.a.s.i.a(b(jsonReader, dVar, f.a));
    }

    public static f.b.a.s.i.j d(JsonReader jsonReader, f.b.a.d dVar) {
        return new f.b.a.s.i.j(b(jsonReader, dVar, h.a));
    }

    public static f.b.a.s.i.b e(JsonReader jsonReader, f.b.a.d dVar) {
        return f(jsonReader, dVar, true);
    }

    public static f.b.a.s.i.b f(JsonReader jsonReader, f.b.a.d dVar, boolean z) {
        return new f.b.a.s.i.b(a(jsonReader, z ? f.b.a.v.h.e() : 1.0f, dVar, i.a));
    }

    public static f.b.a.s.i.c g(JsonReader jsonReader, f.b.a.d dVar, int i) {
        return new f.b.a.s.i.c(b(jsonReader, dVar, new l(i)));
    }

    public static f.b.a.s.i.d h(JsonReader jsonReader, f.b.a.d dVar) {
        return new f.b.a.s.i.d(b(jsonReader, dVar, o.a));
    }

    public static f.b.a.s.i.f i(JsonReader jsonReader, f.b.a.d dVar) {
        return new f.b.a.s.i.f(a(jsonReader, f.b.a.v.h.e(), dVar, y.a));
    }

    public static f.b.a.s.i.g j(JsonReader jsonReader, f.b.a.d dVar) {
        return new f.b.a.s.i.g(b(jsonReader, dVar, c0.a));
    }

    public static f.b.a.s.i.h k(JsonReader jsonReader, f.b.a.d dVar) {
        return new f.b.a.s.i.h(a(jsonReader, f.b.a.v.h.e(), dVar, d0.a));
    }
}
