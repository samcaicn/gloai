package f.m.c.j;

import android.os.IBinder;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: FlashlightManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d {
    public static final String a = "d";
    public static final Object b;
    public static final Method c;

    static {
        String simpleName = d.class.getSimpleName();
        Object c2 = c();
        b = c2;
        c = d(c2);
        if (c2 == null) {
            Log.v(simpleName, "This device does supports control of a flashlight");
        } else {
            Log.v(simpleName, "This device does not support control of a flashlight");
        }
    }

    public static void a() {
        h(false);
    }

    public static void b() {
        h(false);
    }

    public static Object c() {
        Method g;
        Object e;
        Class<?> f2;
        Method g2;
        Class<?> f3 = f("android.os.ServiceManager");
        if (f3 == null || (g = g(f3, "getService", String.class)) == null || (e = e(g, null, "hardware")) == null || (f2 = f("android.os.IHardwareService$Stub")) == null || (g2 = g(f2, "asInterface", IBinder.class)) == null) {
            return null;
        }
        return e(g2, null, e);
    }

    public static Method d(Object obj) {
        if (obj == null) {
            return null;
        }
        return g(obj.getClass(), "setFlashlightEnabled", Boolean.TYPE);
    }

    public static Object e(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            Log.w(a, "Unexpected error while invoking " + method, e);
            return null;
        } catch (RuntimeException e2) {
            Log.w(a, "Unexpected error while invoking " + method, e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.w(a, "Unexpected error while invoking " + method, e3.getCause());
            return null;
        }
    }

    public static Class<?> f(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (RuntimeException e) {
            Log.w(a, "Unexpected error while finding class " + str, e);
            return null;
        }
    }

    public static Method g(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (RuntimeException e) {
            Log.w(a, "Unexpected error while finding method " + str, e);
            return null;
        }
    }

    public static void h(boolean z) {
        Object obj = b;
        if (obj != null) {
            e(c, obj, Boolean.valueOf(z));
        }
    }
}
