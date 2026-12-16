package f.h.a.a.a.h;

import com.bytedance.apm.common.utility.reflect.ReflectException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* compiled from: Reflect.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a {
    public final Object a;
    public final boolean b = true;

    /* compiled from: Reflect.java */
    /* renamed from: f.h.a.a.a.h.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class C0071a {
    }

    public a(Class<?> cls) {
        this.a = cls;
    }

    public static <T extends AccessibleObject> T a(T t) {
        if (t == null) {
            return null;
        }
        if (t instanceof Member) {
            Member member = (Member) t;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return t;
            }
        }
        if (!t.isAccessible()) {
            t.setAccessible(true);
        }
        return t;
    }

    public static Class<?> e(String str) {
        try {
            return Class.forName(str);
        } catch (Exception e2) {
            throw new ReflectException(e2);
        }
    }

    public static a i(Class<?> cls) {
        return new a(cls);
    }

    public static a j(Object obj) {
        return new a(obj);
    }

    public static a k(String str) {
        return i(e(str));
    }

    public static a l(Method method, Object obj, Object... objArr) {
        try {
            a(method);
            if (method.getReturnType() == Void.TYPE) {
                method.invoke(obj, objArr);
                return j(obj);
            }
            return j(method.invoke(obj, objArr));
        } catch (Exception e2) {
            throw new ReflectException(e2);
        }
    }

    public static Class<?> o(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (!cls.isPrimitive()) {
            return cls;
        }
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        if (Short.TYPE == cls) {
            return Short.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        return Void.TYPE == cls ? Void.class : cls;
    }

    public a b(String str) {
        return c(str, null, new Object[0]);
    }

    public a c(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            try {
                return l(d(str, clsArr, objArr), this.a, objArr);
            } catch (NoSuchMethodException unused) {
                return l(m(str, clsArr), this.a, objArr);
            }
        } catch (NoSuchMethodException e2) {
            throw new ReflectException(e2);
        }
    }

    public Method d(String str, Class<?>[] clsArr, Object... objArr) {
        Class<?> n = n();
        try {
            return n.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            Class<?> cls = n;
            do {
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException e2) {
                    e2.printStackTrace();
                    cls = cls.getSuperclass();
                }
            } while (cls != null);
            Class<?> n2 = n();
            for (Method method : n2.getMethods()) {
                if (str.equals(method.getName())) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (f.h.a.a.a.a.b()) {
                        int i = 1;
                        for (Class<?> cls2 : parameterTypes) {
                            f.h.a.a.a.a.a("Plugin", "Reflect type = " + n2 + " method = " + str + " paramTypes " + i + " = " + cls2.getName());
                            i++;
                        }
                    }
                    if (parameterTypes != null && parameterTypes.length == clsArr.length) {
                        return method;
                    }
                }
            }
            throw new NoSuchMethodException();
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.a.equals(((a) obj).f());
        }
        return false;
    }

    public <T> T f() {
        return (T) this.a;
    }

    public final boolean g(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && h(method.getParameterTypes(), clsArr);
    }

    public final boolean h(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != C0071a.class && !o(clsArr[i]).isAssignableFrom(o(clsArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final Method m(String str, Class<?>[] clsArr) {
        Class<?> n = n();
        for (Method method : n.getMethods()) {
            if (g(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : n.getDeclaredMethods()) {
                if (g(method2, str, clsArr)) {
                    return method2;
                }
            }
            n = n.getSuperclass();
        } while (n != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + n() + ".");
    }

    public Class<?> n() {
        if (this.b) {
            return (Class) this.a;
        }
        return this.a.getClass();
    }

    public String toString() {
        return this.a.toString();
    }

    public a(Object obj) {
        this.a = obj;
    }
}
