package s;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import o.h0;
import o.j0;

/* compiled from: Converter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface h<F, T> {

    /* compiled from: Converter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class a {
        public static Type a(int i2, ParameterizedType parameterizedType) {
            return w.g(i2, parameterizedType);
        }

        public static Class<?> b(Type type) {
            return w.h(type);
        }

        @Nullable
        public h<?, h0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, s sVar) {
            return null;
        }

        @Nullable
        public h<j0, ?> d(Type type, Annotation[] annotationArr, s sVar) {
            return null;
        }

        @Nullable
        public h<?, String> e(Type type, Annotation[] annotationArr, s sVar) {
            return null;
        }
    }

    @Nullable
    T a(F f2);
}
