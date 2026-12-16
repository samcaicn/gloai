package s;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import o.i0;
import o.j;
import o.j0;
import retrofit2.KotlinExtensions;
import s.w;

/* compiled from: HttpServiceMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class j<ResponseT, ReturnT> extends t<ReturnT> {
    public final q a;
    public final j.a b;
    public final h<j0, ResponseT> c;

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<ResponseT, ReturnT> extends j<ResponseT, ReturnT> {
        public final e<ResponseT, ReturnT> d;

        public a(q qVar, j.a aVar, h<j0, ResponseT> hVar, e<ResponseT, ReturnT> eVar) {
            super(qVar, aVar, hVar);
            this.d = eVar;
        }

        @Override // s.j
        public ReturnT c(d<ResponseT> dVar, Object[] objArr) {
            return this.d.b(dVar);
        }
    }

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b<ResponseT> extends j<ResponseT, Object> {
        public final e<ResponseT, d<ResponseT>> d;
        public final boolean e;

        public b(q qVar, j.a aVar, h<j0, ResponseT> hVar, e<ResponseT, d<ResponseT>> eVar, boolean z) {
            super(qVar, aVar, hVar);
            this.d = eVar;
            this.e = z;
        }

        @Override // s.j
        public Object c(d<ResponseT> dVar, Object[] objArr) {
            d<ResponseT> b = this.d.b(dVar);
            l.j.a aVar = (l.j.a) objArr[objArr.length - 1];
            try {
                if (this.e) {
                    return KotlinExtensions.b(b, aVar);
                }
                return KotlinExtensions.a(b, aVar);
            } catch (Exception e) {
                return KotlinExtensions.d(e, aVar);
            }
        }
    }

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class c<ResponseT> extends j<ResponseT, Object> {
        public final e<ResponseT, d<ResponseT>> d;

        public c(q qVar, j.a aVar, h<j0, ResponseT> hVar, e<ResponseT, d<ResponseT>> eVar) {
            super(qVar, aVar, hVar);
            this.d = eVar;
        }

        @Override // s.j
        public Object c(d<ResponseT> dVar, Object[] objArr) {
            d<ResponseT> b = this.d.b(dVar);
            l.j.a aVar = (l.j.a) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.c(b, aVar);
            } catch (Exception e) {
                return KotlinExtensions.d(e, aVar);
            }
        }
    }

    public j(q qVar, j.a aVar, h<j0, ResponseT> hVar) {
        this.a = qVar;
        this.b = aVar;
        this.c = hVar;
    }

    public static <ResponseT, ReturnT> e<ResponseT, ReturnT> d(s sVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (e<ResponseT, ReturnT>) sVar.a(type, annotationArr);
        } catch (RuntimeException e) {
            throw w.n(method, e, "Unable to create call adapter for %s", type);
        }
    }

    public static <ResponseT> h<j0, ResponseT> e(s sVar, Method method, Type type) {
        try {
            return sVar.h(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw w.n(method, e, "Unable to create converter for %s", type);
        }
    }

    public static <ResponseT, ReturnT> j<ResponseT, ReturnT> f(s sVar, Method method, q qVar) {
        Type genericReturnType;
        boolean z;
        boolean z2 = qVar.f675k;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type f2 = w.f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (w.h(f2) == r.class && (f2 instanceof ParameterizedType)) {
                f2 = w.g(0, (ParameterizedType) f2);
                z = true;
            } else {
                z = false;
            }
            genericReturnType = new w.b(null, d.class, f2);
            annotations = v.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        e d = d(sVar, method, genericReturnType, annotations);
        Type a2 = d.a();
        if (a2 != i0.class) {
            if (a2 != r.class) {
                if (qVar.c.equals("HEAD") && !Void.class.equals(a2)) {
                    throw w.m(method, "HEAD method must use Void as response type.", new Object[0]);
                }
                h e = e(sVar, method, a2);
                j.a aVar = sVar.b;
                if (!z2) {
                    return new a(qVar, aVar, e, d);
                }
                if (z) {
                    return new c(qVar, aVar, e, d);
                }
                return new b(qVar, aVar, e, d, false);
            }
            throw w.m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        throw w.m(method, "'" + w.h(a2).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
    }

    @Override // s.t
    @Nullable
    public final ReturnT a(Object[] objArr) {
        return c(new l(this.a, objArr, this.b, this.c), objArr);
    }

    @Nullable
    public abstract ReturnT c(d<ResponseT> dVar, Object[] objArr);
}
