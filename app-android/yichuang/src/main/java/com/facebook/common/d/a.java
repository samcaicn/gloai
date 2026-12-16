package com.facebook.common.d;

/* compiled from: FLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static c a = b.a();

    public static boolean a(int i) {
        return a.b(i);
    }

    public static void b(int i) {
        a.a(i);
    }

    public static void a(Class<?> cls, String str) {
        if (a.b(2)) {
            a.a(a(cls), str);
        }
    }

    public static void a(Class<?> cls, String str, Object obj) {
        if (a.b(2)) {
            a.a(a(cls), a(str, obj));
        }
    }

    public static void a(Class<?> cls, String str, Object obj, Object obj2) {
        if (a.b(2)) {
            a.a(a(cls), a(str, obj, obj2));
        }
    }

    public static void a(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (a(2)) {
            a(cls, a(str, obj, obj2, obj3));
        }
    }

    public static void a(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (a.b(2)) {
            a.a(a(cls), a(str, obj, obj2, obj3, obj4));
        }
    }

    public static void a(String str, String str2, Object... objArr) {
        if (a.b(2)) {
            a.a(str, a(str2, objArr));
        }
    }

    public static void a(Class<?> cls, String str, Object... objArr) {
        if (a.b(2)) {
            a.a(a(cls), a(str, objArr));
        }
    }

    public static void a(String str, String str2) {
        if (a.b(3)) {
            a.b(str, str2);
        }
    }

    public static void a(String str, String str2, Object obj, Object obj2) {
        if (a.b(3)) {
            a.b(str, a(str2, obj, obj2));
        }
    }

    public static void b(Class<?> cls, String str, Object obj) {
        if (a.b(3)) {
            a.b(a(cls), a(str, obj));
        }
    }

    public static void b(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (a.b(3)) {
            a.b(a(cls), a(str, obj, obj2, obj3));
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (a.b(3)) {
            a.a(str, str2, th);
        }
    }

    public static void b(Class<?> cls, String str) {
        if (a.b(5)) {
            a.c(a(cls), str);
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        if (a.b(5)) {
            a.c(str, a(str2, objArr));
        }
    }

    public static void a(String str, Throwable th, String str2, Object... objArr) {
        if (a.b(5)) {
            a.b(str, a(str2, objArr), th);
        }
    }

    public static void b(Class<?> cls, String str, Object... objArr) {
        if (a.b(5)) {
            a.c(a(cls), a(str, objArr));
        }
    }

    public static void a(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (a(5)) {
            a(cls, a(str, objArr), th);
        }
    }

    public static void a(Class<?> cls, String str, Throwable th) {
        if (a.b(5)) {
            a.b(a(cls), str, th);
        }
    }

    public static void b(String str, String str2) {
        if (a.b(6)) {
            a.d(str, str2);
        }
    }

    public static void c(Class<?> cls, String str) {
        if (a.b(6)) {
            a.d(a(cls), str);
        }
    }

    public static void c(String str, String str2, Object... objArr) {
        if (a.b(6)) {
            a.d(str, a(str2, objArr));
        }
    }

    public static void c(Class<?> cls, String str, Object... objArr) {
        if (a.b(6)) {
            a.d(a(cls), a(str, objArr));
        }
    }

    public static void b(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (a.b(6)) {
            a.c(a(cls), a(str, objArr), th);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (a.b(6)) {
            a.c(str, str2, th);
        }
    }

    public static void b(Class<?> cls, String str, Throwable th) {
        if (a.b(6)) {
            a.c(a(cls), str, th);
        }
    }

    public static void c(String str, String str2) {
        if (a.b(6)) {
            a.e(str, str2);
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (a.b(6)) {
            a.e(str, a(str2, objArr));
        }
    }

    public static void c(Class<?> cls, String str, Throwable th) {
        if (a.b(6)) {
            a.d(a(cls), str, th);
        }
    }

    private static String a(String str, Object... objArr) {
        return String.format(null, str, objArr);
    }

    private static String a(Class<?> cls) {
        return cls.getSimpleName();
    }
}
