package glide.x_.a;

import glide.x_.a.f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RuntimeEnumAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e<E extends f> extends a<E> {
    public final Class<E> k;
    public Method l;

    public e(Class<E> cls) {
        super(cls);
        this.k = cls;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && ((e) obj).k == this.k;
    }

    public int hashCode() {
        return this.k.hashCode();
    }

    @Override // glide.x_.a.a
    public E u(int i) {
        try {
            return (E) v().invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    public final Method v() {
        Method method = this.l;
        if (method != null) {
            return method;
        }
        try {
            Method method2 = this.k.getMethod("fromValue", Integer.TYPE);
            this.l = method2;
            return method2;
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }
}
