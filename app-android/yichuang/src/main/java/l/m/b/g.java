package l.m.b;

import kotlin.jvm.internal.Lambda;

/* compiled from: Reflection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g {
    public static final h a;

    static {
        h hVar = null;
        try {
            hVar = (h) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (hVar == null) {
            hVar = new h();
        }
        a = hVar;
    }

    public static String a(Lambda lambda) {
        return a.b(lambda);
    }
}
