package s;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import o.j0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import s.h;

/* compiled from: OptionalConverterFactory.java */
@IgnoreJRERequirement
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class m extends h.a {
    public static final h.a a = new m();

    /* compiled from: OptionalConverterFactory.java */
    @IgnoreJRERequirement
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T> implements h<j0, Optional<T>> {
        public final h<j0, T> a;

        public a(h<j0, T> hVar) {
            this.a = hVar;
        }

        @Override // s.h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Optional<T> a(j0 j0Var) {
            return Optional.ofNullable(this.a.a(j0Var));
        }
    }

    @Override // s.h.a
    @Nullable
    public h<j0, ?> d(Type type, Annotation[] annotationArr, s sVar) {
        if (h.a.b(type) != Optional.class) {
            return null;
        }
        return new a(sVar.h(h.a.a(0, (ParameterizedType) type), annotationArr));
    }
}
