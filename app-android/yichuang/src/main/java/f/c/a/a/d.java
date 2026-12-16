package f.c.a.a;

import java.lang.reflect.Type;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d implements i, j {
    @Override // f.c.a.a.j
    public final Object a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // f.c.a.a.i, f.c.a.a.j
    public final boolean a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }

    @Override // f.c.a.a.i
    public final Object b(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }
}
