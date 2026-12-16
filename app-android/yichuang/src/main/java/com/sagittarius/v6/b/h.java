package com.sagittarius.v6.b;

import android.content.Context;
import android.os.Build;
import com.sagittarius.v6.A;
import com.sagittarius.v6.AppInfo;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexClassLoader;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class h {
    public static String a;
    private static String b;
    private static String c;
    private static String d;
    private static int e;
    private static List f;
    private static List g;
    private static final String[] h = null;

    static {
        b();
        d = null;
        a = null;
        f = new ArrayList();
        g = null;
        a = h[2];
        d = h[3];
        b = h[4] + AppInfo.h;
        c = h[5];
        e = d.length();
    }

    private static File a(Context context, File file, String str) {
        File file2 = new File(file, b);
        try {
            a(file2);
        } catch (IOException e2) {
            file2 = new File(context.getFilesDir(), b);
            a(file2);
        }
        File file3 = new File(file2, str);
        a(file3);
        return file3;
    }

    private static ClassLoader a(Context context) {
        try {
            ClassLoader classLoader = context.getClassLoader();
            if (Build.VERSION.SDK_INT >= 14) {
                if (classLoader instanceof BaseDexClassLoader) {
                    return classLoader;
                }
            } else if ((classLoader instanceof DexClassLoader) || (classLoader instanceof PathClassLoader)) {
                return classLoader;
            }
            return null;
        } catch (RuntimeException e2) {
            return null;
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

    public static Enumeration a(DexFile dexFile) {
        boolean z;
        Enumeration enumeration;
        Enumeration<String> entries = dexFile.entries();
        String name = A.class.getName();
        while (true) {
            if (!entries.hasMoreElements()) {
                z = false;
                break;
            }
            if (entries.nextElement().startsWith(name)) {
                z = true;
                break;
            }
        }
        if (!z) {
            return dexFile.entries();
        }
        synchronized (f) {
            if (g == null) {
                ArrayList arrayList = new ArrayList();
                Enumeration<String> entries2 = dexFile.entries();
                while (entries2.hasMoreElements()) {
                    String nextElement = entries2.nextElement();
                    if (!nextElement.startsWith(h[0])) {
                        arrayList.add(nextElement);
                    }
                }
                Iterator it = f.iterator();
                while (it.hasNext()) {
                    Enumeration<String> entries3 = ((DexFile) it.next()).entries();
                    while (entries3.hasMoreElements()) {
                        arrayList.add(entries3.nextElement());
                    }
                }
                g = arrayList;
            }
            enumeration = Collections.enumeration(g);
        }
        return enumeration;
    }

    public static void a(Context context, String str) {
        ClassLoader a2;
        try {
            String[] split = str.split(h[6]);
            ArrayList arrayList = new ArrayList();
            for (String str2 : split) {
                arrayList.add(new File(str2));
            }
            if (arrayList.isEmpty() || (a2 = a(context)) == null) {
                return;
            }
            File a3 = a(context, new File(AppInfo.DATAPATH), c);
            if (Build.VERSION.SDK_INT >= 23) {
                o.a(a2, arrayList, a3);
            } else if (Build.VERSION.SDK_INT >= 19) {
                n.a(a2, arrayList, a3);
            } else if (Build.VERSION.SDK_INT >= 14) {
                i.a(a2, arrayList);
            } else {
                q.a(a2, arrayList);
            }
            try {
                b.a(a2, new File(String.format(h[7], AppInfo.DATAPATH, AppInfo.h)));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Exception e2) {
            throw new RuntimeException(h[8] + e2.getMessage() + h[9]);
        }
    }

    public static void a(Context context, ByteBuffer byteBuffer) {
        ClassLoader a2 = a(context);
        if (a2 == null) {
            throw new RuntimeException(h[11]);
        }
        if (Build.VERSION.SDK_INT < 26) {
            throw new RuntimeException(h[10]);
        }
        try {
            p.a(a2, byteBuffer);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void a(Context context, ByteBuffer[] byteBufferArr) {
        ClassLoader a2 = a(context);
        if (a2 == null) {
            throw new RuntimeException(h[13]);
        }
        if (Build.VERSION.SDK_INT < 26) {
            throw new RuntimeException(h[12]);
        }
        try {
            p.a(a2, byteBufferArr);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    private static void a(File file) {
        file.mkdir();
        if (file.isDirectory()) {
            return;
        }
        file.getParentFile();
        throw new IOException(h[14] + file.getPath());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void a(Object obj, String str, Object[] objArr) {
        Field a2 = s.a(obj, str);
        Object[] objArr2 = (Object[]) a2.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        a2.set(obj, objArr3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void a(Object[] objArr) {
        try {
            Field a2 = s.a(objArr[0], h[1]);
            for (Object obj : objArr) {
                f.add((DexFile) a2.get(obj));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void b() {
        String[] strArr = new String[15];
        h = strArr;
        strArr[0] = a("FQ4GYjoXBgI4PRcTAjk6WA==", "vakLI");
        h[1] = a("FgcMBy4eBw==", "rbtAG");
        h[2] = a("bQZjNDA7", "CoMPU");
        h[3] = a("fh4ZPQ==", "PtxOv");
        h[4] = a("VA==", "zaLOB");
        h[5] = a("eA==", "ILYCi");
        h[6] = a("cQ==", "JlyWs");
        h[7] = a("SxxrXGgdQCgbLw==", "noDrM");
        h[8] = a("PhgNOiI3CBluIh0eFS8nHwwVJyQdTQcvIh8IBW5j", "smaNK");
        h[9] = a("UUI=", "xlzSp");
        h[10] = a("ISQjEjAkJhkIHC0nPxQoDC8oXAQmOSUWISc4JAM1aDo8ByUuJSIL", "HJPfQ");
        h[11] = a("PSUdLAQ4Jyc2KDEmASocEC4WYiY4Kh0rKTsqCj0XdCIdeAshJwI=", "TKnXe");
        h[12] = a("HisrPwIbKRElLhIoNzkaMyAgcTYZNi07Exg3LC4HVzU0KhcRKiom", "wEXKc");
        h[13] = a("LQcHPRAoBT0nPCEEGzsIAAwMczIoCAc6PSsIECwDZAAHaR8xBRg=", "DitIq");
        h[14] = a("Bw4CABclTx8DUiIdDg0GJE8PBQAkDB8DADhP", "Aoklr");
    }
}
