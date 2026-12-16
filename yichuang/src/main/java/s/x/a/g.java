package s.x.a;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import k.a.m;
import k.a.n;
import s.e;
import s.r;
import s.s;

/* compiled from: RxJava2CallAdapterFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class g extends e.a {

    @Nullable
    public final m a;
    public final boolean b;

    public g(@Nullable m mVar, boolean z) {
        this.a = mVar;
        this.b = z;
    }

    public static g d() {
        return new g(null, false);
    }

    @Override // s.e.a
    public s.e<?, ?> a(Type type, Annotation[] annotationArr, s sVar) {
        Type type2;
        boolean z;
        boolean z2;
        Class<?> c = e.a.c(type);
        if (c == k.a.a.class) {
            return new f(Void.class, this.a, this.b, false, true, false, false, false, true);
        }
        boolean z3 = c == k.a.d.class;
        boolean z4 = c == n.class;
        boolean z5 = c == k.a.e.class;
        if (c != k.a.g.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type b = e.a.b(0, (ParameterizedType) type);
        Class<?> c2 = e.a.c(b);
        if (c2 == r.class) {
            if (b instanceof ParameterizedType) {
                type2 = e.a.b(0, (ParameterizedType) b);
                z = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (c2 == d.class) {
            if (b instanceof ParameterizedType) {
                type2 = e.a.b(0, (ParameterizedType) b);
                z = true;
            } else {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
        } else {
            type2 = b;
            z = false;
            z2 = true;
            return new f(type2, this.a, this.b, z, z2, z3, z4, z5, false);
        }
        z2 = false;
        return new f(type2, this.a, this.b, z, z2, z3, z4, z5, false);
    }
}
