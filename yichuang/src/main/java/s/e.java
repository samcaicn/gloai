package s;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* compiled from: CallAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface e<R, T> {

    /* compiled from: CallAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class a {
        public static Type b(int i2, ParameterizedType parameterizedType) {
            return w.g(i2, parameterizedType);
        }

        public static Class<?> c(Type type) {
            return w.h(type);
        }

        @Nullable
        public abstract e<?, ?> a(Type type, Annotation[] annotationArr, s sVar);
    }

    Type a();

    T b(d<R> dVar);
}
