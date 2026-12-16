package com.sagittarius.v6.b;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
final class d {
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
        strArr[0] = a("Ayc7Lj0aNTs=", "sFOFq");
        a[1] = a("LBg+IRAnNSMqFCMLMwwPMBwpPAkwEC87", "ByJHf");
        a[2] = a("MRYFITcvIRchOzQKOjwwMA4ELBYrHRM2Ji0dHzAh", "BovUR");
        a[3] = a("Gy0sFyAXOC83HBMhIhwEBQ==", "vLGrp");
        a[4] = a("DCoCKDsHBx8jPwM5DxEsFiMzLSgPLhg1Pg==", "bKvAM");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void a(ClassLoader classLoader, File file) {
        Object obj = s.a(classLoader, a[0]).get(classLoader);
        List list = (List) s.a(obj, a[1]).get(obj);
        list.add(0, file);
        List list2 = (List) s.a(obj, a[2]).get(obj);
        Method a2 = s.a(obj, a[3], List.class, File.class, List.class);
        ArrayList arrayList = new ArrayList();
        list.addAll(list2);
        Object[] objArr = (Object[]) a2.invoke(obj, list, null, arrayList);
        Field a3 = s.a(obj, a[4]);
        a3.setAccessible(true);
        a3.set(obj, objArr);
    }
}
