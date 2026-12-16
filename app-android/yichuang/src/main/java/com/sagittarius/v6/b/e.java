package com.sagittarius.v6.b;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
final class e {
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

    private static void a() {
        String[] strArr = new String[5];
        a = strArr;
        strArr[0] = a("NSkgKzUsOyA=", "EHTCy");
        a[1] = a("BS4fOSUOAwIyIQo9EhQ6GSoIJDwZJg4j", "kOkPS");
        a[2] = a("GwApFR8FNzsVEx4cFggYGhgoGD4BCz8CDgcLMwQJ", "hyZaz");
        a[3] = a("CgcAHxIGEgM/LgILDhQ2FA==", "gfkzB");
        a[4] = a("PRcVMTE2Ogg6NTIEGAgmJx4kNCI+Ew8sNA==", "SvaXG");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void a(ClassLoader classLoader, File file) {
        Object obj = s.a(classLoader, a[0]).get(classLoader);
        List list = (List) s.a(obj, a[1]).get(obj);
        list.add(0, file);
        List list2 = (List) s.a(obj, a[2]).get(obj);
        Method a2 = s.a(obj, a[3], List.class);
        list.addAll(list2);
        Object[] objArr = (Object[]) a2.invoke(obj, list);
        Field a3 = s.a(obj, a[4]);
        a3.setAccessible(true);
        a3.set(obj, objArr);
    }
}
