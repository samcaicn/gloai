package com.sagittarius.v6.b;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import com.sagittarius.v6.StubApplication;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class g {
    private static final String[] a = null;

    static {
        a();
    }

    public static Application a(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        try {
            return (Application) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable th) {
            throw new IllegalStateException(th);
        }
    }

    private static Object a(Context context, Class cls) {
        if (cls == null) {
            try {
                cls = Class.forName(a[1]);
            } catch (Throwable th) {
                return null;
            }
        }
        Method method = cls.getMethod(a[2], new Class[0]);
        method.setAccessible(true);
        Object invoke = method.invoke(cls, new Object[0]);
        if (invoke != null || context == null) {
            return invoke;
        }
        Field field = context.getClass().getField(a[3]);
        field.setAccessible(true);
        Object obj = field.get(context);
        Field declaredField = obj.getClass().getDeclaredField(a[4]);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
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

    private static void a() {
        String[] strArr = new String[20];
        a = strArr;
        strArr[0] = a("DT8TMhIECQYgFC8kCScUFD8=", "lKgSq");
        a[1] = a("NAMuPSA8CWQuPyVDCyw7PBsjOzYBBTgqLjE=", "UmJOO");
        a[2] = a("Ex4rKA8eHxg5HhkdMC4TJAMrPwsU", "pkYZj");
        a[3] = a("LzQEOygnHCoqJw==", "BxkZL");
        a[4] = a("JjExJzM9GSYqDiMCNzI+", "KpRSZ");
        a[5] = a("IAg3GgooAn0JFTFIEgsRKBA6HBwVDiENBCU=", "AfShe");
        a[6] = a("PTktIjg5ES8KPCAcKigtJBksJQ==", "PpCKL");
        a[7] = a("MRkOOjksHw==", "BxcIL");
        a[8] = a("PBYdNhchJx0zNTAjGDU4Ig==", "QWqZV");
        a[9] = a("IAQwNgEnBDY6Gz0VIQEA", "SaDyt");
        a[10] = a("FjgeGSMeMlQKPAd4NgQtEzMeKjwc", "wVzkL");
        a[11] = a("FC8GJQwcJUw2EwVvIzQXHDcLIxohKRAyAhFlMjYAHiAFMiobJw0=", "uAbWc");
        a[12] = a("LgQdKg4qJgwuCywr", "CEmZb");
        a[13] = a("JTADKwYhEA==", "HbfXB");
        a[14] = a("BwocDyEPIjIeLg==", "jFsnE");
        a[15] = a("ORs7GyA1LD8L", "TKZxK");
        a[16] = a("HRgfJhwFOBkwIxEpETQUFTk=", "pJzUs");
        a[17] = a("OCILEA8lJA==", "KCfcz");
        a[18] = a("Egk8JScaA3Y2OANJGTQ8GhExIzEnDyoyKRc=", "sgXWH");
        a[19] = a("NDs4Aw4wEzorCikePwkbLRs5BA==", "YrVjz");
    }

    public static void a(Context context, Application application) {
        if (application != null) {
            try {
                Method declaredMethod = ContextWrapper.class.getDeclaredMethod(a[0], Context.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(application, context);
            } catch (Throwable th) {
                throw new IllegalStateException(th);
            }
        }
    }

    public static void a(Context context, Application application, Application application2) {
        Class<?> cls;
        Field field;
        try {
            Class<?> cls2 = Class.forName(a[5]);
            try {
                Object a2 = a(context, cls2);
                Field declaredField = cls2.getDeclaredField(a[6]);
                declaredField.setAccessible(true);
                Application application3 = (Application) declaredField.get(a2);
                if (!Build.BRAND.equals(a[7]) && application2 != null && application3 == application) {
                    declaredField.set(a2, application2);
                }
                if (application2 != null) {
                    Field declaredField2 = cls2.getDeclaredField(a[8]);
                    declaredField2.setAccessible(true);
                    List list = (List) declaredField2.get(a2);
                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i) == application) {
                            list.set(i, application2);
                        }
                    }
                    try {
                        Method declaredMethod = StubApplication.mContext.getClass().getDeclaredMethod(a[9], Context.class);
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(StubApplication.mContext, application2);
                    } catch (Throwable th) {
                    }
                }
                try {
                    cls = Class.forName(a[10]);
                } catch (ClassNotFoundException e) {
                    cls = Class.forName(a[11]);
                }
                Field declaredField3 = cls.getDeclaredField(a[12]);
                declaredField3.setAccessible(true);
                cls.getDeclaredField(a[13]).setAccessible(true);
                try {
                    field = Application.class.getDeclaredField(a[14]);
                } catch (NoSuchFieldException e2) {
                    field = null;
                }
                for (int i2 = 0; i2 < 2; i2++) {
                    Field declaredField4 = cls2.getDeclaredField(new String[]{a[15], a[16]}[i2]);
                    declaredField4.setAccessible(true);
                    Iterator it = ((Map) declaredField4.get(a2)).entrySet().iterator();
                    while (it.hasNext()) {
                        Object obj = ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                        if (obj != null && declaredField3.get(obj) == application) {
                            if (application2 != null) {
                                declaredField3.set(obj, application2);
                            }
                            if (application2 != null && field != null) {
                                field.set(application2, obj);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
            }
        } catch (Throwable th3) {
        }
    }

    public static void b(Context context, Application application, Application application2) {
        if (Build.BRAND.equals(a[17])) {
            try {
                Class<?> cls = Class.forName(a[18]);
                Object a2 = a(context, cls);
                Field declaredField = cls.getDeclaredField(a[19]);
                declaredField.setAccessible(true);
                Application application3 = (Application) declaredField.get(a2);
                if (application2 == null || application3 != application) {
                    return;
                }
                declaredField.set(a2, application2);
            } catch (Exception e) {
            }
        }
    }
}
