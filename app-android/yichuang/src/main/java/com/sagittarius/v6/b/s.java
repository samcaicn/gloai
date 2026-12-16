package com.sagittarius.v6.b;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class s {
    private static final String[] a = null;

    static {
        a();
    }

    private static String a(String str, String str2) {
        byte[] a2 = com.sagittarius.v6.a.a.a(str);
        StringBuilder sb = new StringBuilder();
        char[] charArray = str2.toCharArray();
        int i = 0;
        for (byte b : a2) {
            sb.append((char) (b ^ charArray[i % charArray.length]));
            i++;
        }
        return sb.toString();
    }

    public static Field a(Object obj, String str) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
            }
        }
        throw new NoSuchFieldException(a[0] + str + a[1] + obj.getClass());
    }

    public static Method a(Object obj, String str, Class... clsArr) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException e) {
            }
        }
        throw new NoSuchMethodException(a[2] + str + a[3] + Arrays.asList(clsArr) + a[4] + obj.getClass());
    }

    private static void a() {
        String[] strArr = new String[5];
        a = strArr;
        strArr[0] = a("IQswBQVH", "gbUia");
        a[1] = a("SCcGPlEOJhwkFUggB2o=", "hIiJq");
        a[2] = a("Kj0/AyoDeA==", "gXKkE");
        a[3] = a("USQ4FRhRIzATERw2JQQCAnM=", "qSQap");
        a[4] = a("awIqPlEtAzAkFWsFK2o=", "KlEJq");
    }

    public static void a(Object obj, String str, Object[] objArr) {
        Field a2 = a(obj, str);
        Object[] objArr2 = (Object[]) a2.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + 1);
        System.arraycopy(objArr, 0, objArr3, 0, 1);
        System.arraycopy(objArr2, 0, objArr3, 1, objArr2.length);
        a2.set(obj, objArr3);
    }
}
