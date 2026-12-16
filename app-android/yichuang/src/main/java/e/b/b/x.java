package e.b.b;

import android.content.Context;
import e.b.b.o;
import java.lang.reflect.Method;

/* compiled from: XiaomiOppoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class x implements o {
    public static Object a;
    public static Class<?> b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f354c;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            b = cls;
            a = cls.newInstance();
            f354c = b.getMethod("getOAID", Context.class);
        } catch (Exception e2) {
            String str = n.j;
            StringBuilder b2 = e.a.a.a.a.b("Api#static reflect exception! ");
            b2.append(e2.getMessage());
            b2.toString();
        }
    }

    public static boolean c() {
        return (b == null || a == null || f354c == null) ? false : true;
    }

    @Override // e.b.b.o
    public o.a a(Context context) {
        String str;
        Object invoke;
        try {
            o.a aVar = new o.a();
            Method method = f354c;
            Object obj = a;
            if (obj != null && method != null) {
                try {
                    invoke = method.invoke(obj, context);
                } catch (Exception unused) {
                }
                if (invoke != null) {
                    str = (String) invoke;
                    aVar.a = str;
                    return aVar;
                }
            }
            str = null;
            aVar.a = str;
            return aVar;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // e.b.b.o
    public boolean b(Context context) {
        return c();
    }
}
