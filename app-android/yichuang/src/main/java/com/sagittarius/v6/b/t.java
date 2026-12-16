package com.sagittarius.v6.b;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.sagittarius.v6.AppInfo;
import com.sagittarius.v6.StubApplication;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class t {
    private static Context a;
    private static Application b;
    private static final String[] c = null;

    static {
        g();
        b = null;
        a = null;
    }

    public static String a() {
        try {
            return (String) Class.forName(c[3]).getDeclaredMethod(Build.VERSION.SDK_INT >= 18 ? c[4] : c[5], new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            return c[6];
        }
    }

    public static String a(String str) {
        if (Build.VERSION.SDK_INT < 17) {
            return c[1] + AppInfo.PKGNAME;
        }
        try {
            new File(str).listFiles();
            return str;
        } catch (Exception e) {
            return c[2] + AppInfo.PKGNAME;
        }
    }

    public static void a(Application application) {
        if (StubApplication.mRealApplicationPatched || StubApplication.mRealApplication == null) {
            return;
        }
        StubApplication.mRealApplicationPatched = true;
        g.a(a, application, StubApplication.mRealApplication);
    }

    public static void a(Application application, Context context) {
        b = application;
        a = context;
    }

    public static void a(Context context) {
        try {
            new Thread(new u(context)).start();
        } catch (Exception e) {
        }
    }

    private static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:1|(1:3)|4|5|(3:7|8|(4:10|11|12|13)(1:18))|20|21|23|24|25|26|27|28|29|(2:30|(3:32|33|34)(1:48))|49|(1:51)|53|54|55|38|39|40|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c0, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b9, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00bd, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00be, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b5, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x009c, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x009d, code lost:
    
        r0 = null;
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sagittarius.v6.b.t.a(java.lang.String, java.lang.String):boolean");
    }

    private static String b(String str, String str2) {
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

    public static void b() {
        String str;
        if (Build.VERSION.SDK_INT >= 30 || ((AppInfo.SUPPORT_ARCH != null && AppInfo.SUPPORT_ARCH.contains(c[10])) || !e())) {
            if ((AppInfo.FLAGS & 65536) != 0) {
                f();
                return;
            } else {
                System.loadLibrary(AppInfo.LIBNAME);
                return;
            }
        }
        String str2 = c[16] + AppInfo.LIBNAME + c[17];
        if (d()) {
            str = c[18] + AppInfo.LIBNAME + c[19];
        } else {
            str = c[20] + AppInfo.LIBNAME + c[21];
        }
        String str3 = (AppInfo.DATAPATH + c[22]) + File.separator + str2;
        a(str, str3);
        System.load(str3);
    }

    public static void b(Application application) {
        if (StubApplication.mRealApplication != null) {
            g.b(a, application, StubApplication.mRealApplication);
        }
    }

    public static void c() {
        boolean z = true;
        if ((AppInfo.FLAGS & 64) != 0 && Build.VERSION.SDK_INT >= 23 && (Build.BRAND.equalsIgnoreCase(c[23]) || Build.BRAND.equalsIgnoreCase(c[24]))) {
            z = false;
        }
        if (z) {
            return;
        }
        File[] listFiles = new File(AppInfo.DATAPATH + c[25]).listFiles();
        if (listFiles == null || listFiles.length <= 0) {
            return;
        }
        for (File file : listFiles) {
            if (!file.isDirectory()) {
                SharedPreferences sharedPreferences = b.getSharedPreferences(file.getName().replace(c[26], c[27]), 0);
                try {
                    Class<?> cls = sharedPreferences.getClass();
                    Field declaredField = cls.getDeclaredField(c[28]);
                    declaredField.setAccessible(true);
                    if (declaredField.getBoolean(sharedPreferences)) {
                        declaredField.set(sharedPreferences, Boolean.FALSE);
                        synchronized (sharedPreferences) {
                            try {
                                Method declaredMethod = cls.getDeclaredMethod(c[29], new Class[0]);
                                declaredMethod.setAccessible(true);
                                declaredMethod.invoke(sharedPreferences, new Object[0]);
                            } catch (Exception e) {
                                Method declaredMethod2 = cls.getDeclaredMethod(c[30], new Class[0]);
                                declaredMethod2.setAccessible(true);
                                declaredMethod2.invoke(sharedPreferences, new Object[0]);
                            }
                        }
                    } else {
                        continue;
                    }
                } catch (Exception e2) {
                }
            }
        }
    }

    private static boolean d() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(c[7])));
            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                if (readLine.endsWith(c[8])) {
                    bufferedReader.close();
                    return true;
                }
            }
        } catch (Exception e) {
        }
        return false;
    }

    private static boolean e() {
        boolean z = false;
        try {
            byte[] bArr = new byte[20];
            FileInputStream fileInputStream = new FileInputStream(c[9]);
            fileInputStream.read(bArr, 0, 20);
            if (bArr[18] == 3) {
                fileInputStream.close();
                z = true;
            } else {
                fileInputStream.close();
            }
        } catch (Exception e) {
        }
        return z;
    }

    private static void f() {
        String[] strArr = Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
        String str = AppInfo.DATAPATH + c[11];
        for (String str2 : strArr) {
            String str3 = c[12] + AppInfo.LIBNAME + c[13] + str2;
            String str4 = str + File.separator + (c[14] + AppInfo.LIBNAME + c[15]);
            if (a(str3, str4)) {
                try {
                    System.load(str4);
                    return;
                } catch (Exception e) {
                }
            }
        }
    }

    private static void g() {
        String[] strArr = new String[31];
        c = strArr;
        strArr[0] = b("QBsaOSI=", "nwuZI");
        c[1] = b("ShUJIgBKFQkiAEo=", "eqhVa");
        c[2] = b("QA4SATlADhIBOUA=", "ojsuX");
        c[3] = b("MyQRJzs7Lls0JCJkNDYgOzwcIS0GIgcwNTY=", "RJuUT");
        c[4] = b("EjQQOQgfNTI5AhIkETgjECwH", "qAbKm");
        c[5] = b("JTcfKCooNj07LC0jCj8BJy8I", "FBmZO");
        c[6] = b("", "wmRSO");
        c[7] = b("WSAYAihZIw8BLVk9Cx04", "vPjmK");
        c[8] = b("bQcTPyYnGUUuOyxbBiU8KREYemY=", "BtjLR");
        c[9] = b("bAkpHj4mF38PIy1VPAQkKB8i", "CzPmJ");
        c[10] = b("EWtf", "iSiSJ");
        c[11] = b("QmQUIDwBIxc=", "mJuRQ");
        c[12] = b("PgYv", "RoMUM");
        c[13] = b("Ew==", "LiAmI");
        c[14] = b("NgQE", "Zmfkx");
        c[15] = b("TTkM", "cJcoV");
        c[16] = b("AgUH", "nleis");
        c[17] = b("Qz8r", "mLDft");
        c[18] = b("FTEJ", "yXkOm");
        c[19] = b("LChCcgZFZA==", "sPzDY");
        c[20] = b("Dz8z", "cVQSz");
        c[21] = b("HjJXWw==", "AJomu");
        c[22] = b("fVkrUXw+HjE=", "RwSiJ");
        c[23] = b("EC0VMxwx", "XXtDy");
        c[24] = b("LAcZBR8=", "dHWJM");
        c[25] = b("RjwONiYMKzknJgwpFQ==", "iOfWT");
        c[26] = b("YTQvCQ==", "OLBeT");
        c[27] = b("", "QAdCY");
        c[28] = b("NT0WKDA9FQ==", "XqyIT");
        c[29] = b("OxksLBAlGSAMPyQdASc1PBMp", "WvMHV");
        c[30] = b("GCAEBhUGIAgmOgck", "tOebS");
    }
}
