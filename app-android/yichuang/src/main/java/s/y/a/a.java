package s.y.a;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import o.h0;
import o.j0;
import s.h;
import s.s;

/* compiled from: GsonConverterFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a extends h.a {
    public final Gson a;

    public a(Gson gson) {
        this.a = gson;
    }

    public static a f(Gson gson) {
        Objects.requireNonNull(gson, "gson == null");
        return new a(gson);
    }

    @Override // s.h.a
    public h<?, h0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, s sVar) {
        return new b(this.a, this.a.getAdapter(TypeToken.get(type)));
    }

    @Override // s.h.a
    public h<j0, ?> d(Type type, Annotation[] annotationArr, s sVar) {
        return new c(this.a, this.a.getAdapter(TypeToken.get(type)));
    }
}
