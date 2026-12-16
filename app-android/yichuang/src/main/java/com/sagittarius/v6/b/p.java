package com.sagittarius.v6.b;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class p {
    private static final String[] a = null;

    static {
        a();
    }

    private p() {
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
        strArr[0] = a("OAoZAS4hGBk=", "Hkmib");
        a[1] = a("IgMOAycjCxMoPzU=", "FfvFK");
        a[2] = a("PSYUMQY8LgkaHioQGQQaKyYfBw89BhQXDyk3BRsEKg==", "YCltj");
        a[3] = a("Om0CTBQLISgcBRotI0wVBjAkAhZTLywHFDcnNSkdFi8oAgU=", "sBMlq");
        a[4] = a("GRQBIS0aOA8pCwYMLiEcMRkPKQEaARk=", "tujDd");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(ClassLoader classLoader, ByteBuffer byteBuffer) {
        a(classLoader, new ByteBuffer[]{byteBuffer});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(ClassLoader classLoader, ByteBuffer[] byteBufferArr) {
        IOException[] iOExceptionArr;
        Object obj = s.a(classLoader, a[0]).get(classLoader);
        ArrayList arrayList = new ArrayList();
        Object[] a2 = a(obj, byteBufferArr, arrayList);
        synchronized (p.class) {
            try {
                h.a(obj, a[1], a2);
                h.a(a2);
                if (arrayList.size() > 0) {
                    Field a3 = s.a(obj, a[2]);
                    IOException[] iOExceptionArr2 = (IOException[]) a3.get(obj);
                    if (iOExceptionArr2 == null) {
                        iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                    } else {
                        IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                        arrayList.toArray(iOExceptionArr3);
                        System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                        iOExceptionArr = iOExceptionArr3;
                    }
                    a3.set(obj, iOExceptionArr);
                    IOException iOException = new IOException(a[3]);
                    iOException.initCause((Throwable) arrayList.get(0));
                    throw iOException;
                }
            } finally {
            }
        }
    }

    private static Object[] a(Object obj, ByteBuffer[] byteBufferArr, ArrayList arrayList) {
        return (Object[]) s.a(obj, a[4], ByteBuffer[].class, List.class).invoke(obj, byteBufferArr, arrayList);
    }
}
