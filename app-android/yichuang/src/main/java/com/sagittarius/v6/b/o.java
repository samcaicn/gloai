package com.sagittarius.v6.b;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class o {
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
        strArr[0] = a("NDEmGwotIyY=", "DPRsF");
        a[1] = a("CjErDCgLOTYnMB0=", "nTSID");
        a[2] = a("IxA2Jy0iGCsMNTQmOxIxNRA9ESQjMDYBJDcBJw0vNA==", "GuNbA");
        a[3] = a("GHooYjwpNgIyLTg6CWI9JCcOLD5xOAYpPBUwHwc1NDgCLC0=", "QUgBY");
        a[4] = a("NDsFNh44LgYWIjw3Cz06Kg==", "YZnSN");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(ClassLoader classLoader, List list, File file) {
        IOException[] iOExceptionArr;
        Object obj = s.a(classLoader, a[0]).get(classLoader);
        ArrayList arrayList = new ArrayList();
        Object[] objArr = (Object[]) s.a(obj, a[4], List.class, File.class, List.class).invoke(obj, new ArrayList(list), file, arrayList);
        h.a(obj, a[1], objArr);
        h.a(objArr);
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                it.next();
            }
            Field a2 = s.a(obj, a[2]);
            IOException[] iOExceptionArr2 = (IOException[]) a2.get(obj);
            if (iOExceptionArr2 == null) {
                iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
            } else {
                IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                arrayList.toArray(iOExceptionArr3);
                System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                iOExceptionArr = iOExceptionArr3;
            }
            a2.set(obj, iOExceptionArr);
            IOException iOException = new IOException(a[3]);
            iOException.initCause((Throwable) arrayList.get(0));
            throw iOException;
        }
    }
}
