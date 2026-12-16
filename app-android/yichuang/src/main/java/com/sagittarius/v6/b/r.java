package com.sagittarius.v6.b;

import android.os.Build;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class r {
    private static Method a;
    private static Object b;
    private static final String[] c = null;

    static {
        b();
        b = null;
        a = null;
        if (Build.VERSION.SDK_INT > 27) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod(c[0], String.class, Class[].class);
                Class<?> cls = Class.forName(c[1]);
                Method method = (Method) declaredMethod.invoke(cls, c[2], null);
                a = (Method) declaredMethod.invoke(cls, c[3], new Class[]{String[].class});
                b = method.invoke(null, new Object[0]);
            } catch (Exception e) {
            }
        }
    }

    private static String a(String str, String str2) {
        byte[] a2 = com.sagittarius.v6.a.a.a(str);
        StringBuilder sb = new StringBuilder();
        char[] charArray = str2.toCharArray();
        int i = 0;
        for (byte b2 : a2) {
            sb.append((char) (b2 ^ charArray[i % charArray.length]));
            i++;
        }
        return sb.toString();
    }

    public static void a() {
        a(c[4]);
    }

    private static boolean a(String... strArr) {
        Method method;
        Object obj = b;
        if (obj == null || (method = a) == null) {
            return false;
        }
        try {
            method.invoke(obj, strArr);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void b() {
        String[] strArr = new String[5];
        c = strArr;
        strArr[0] = a("FzMmETATOjMnMBQbNyE9HzI=", "pVRUU");
        c[1] = a("HhUjADMRWjwPKQ4RIlgMNyY6GC4TGSo=", "ztOvZ");
        c[2] = a("JA8OATItHhM+Ig==", "CjzSG");
        c[3] = a("JCQQOTAzJQEfGCcoIQk8OjEQGDY5Mg==", "WAdqY");
        c[4] = a("Ag==", "NSSgw");
    }
}
