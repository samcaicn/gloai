package ab.yu.yu;

import ab.yu.yu.yu.g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.baidu.tiny.BuildConfig;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class c {

    @SuppressLint({"StaticFieldLeak"})
    private static Context a = null;
    private static volatile String b = null;
    private static String c = null;
    private static String d = null;
    private static volatile String e = null;
    private static String f = null;
    private static String g = null;
    private static String h = null;
    private static String i = null;
    private static String j = null;
    private static String k = null;
    private static String l = null;
    private static String m = null;
    private static String n = null;
    private static String o = "tvsafe";
    private static String p = "aHR0cHM6Ly9vdGEuYmFpZHUuY29tL2FwaS9yZXBvcnQ=";
    private static boolean q;
    private static boolean r;
    private static String s;

    private c() {
    }

    public static void a(String str) {
        ab.yu.yu.ab.a.c("Utility", "set sdk version : " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        h = str;
    }

    public static String b(Context context) {
        if (l == null) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                StringBuilder sb = new StringBuilder();
                sb.append("applicaionid : ");
                sb.append(context.getPackageName());
                ab.yu.yu.ab.a.c("Utility", sb.toString());
                if (applicationInfo.metaData != null) {
                    if (TextUtils.isEmpty(l)) {
                        l = applicationInfo.metaData.getString("ROO_SDK_SUPPLYID");
                    }
                    a(applicationInfo.metaData.getString("ROO_SDK_VERSION"));
                }
            } catch (Exception e2) {
                l = "";
            }
            if (!TextUtils.isEmpty(l)) {
                q = true;
            }
        }
        return l;
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(n)) {
            n = a.b(context);
        }
        return n;
    }

    public static String d(Context context) {
        PackageInfo packageInfo;
        if (TextUtils.isEmpty(i)) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e2) {
                ab.yu.yu.ab.a.d("Utility", e2.toString());
                packageInfo = null;
            }
            if (packageInfo != null) {
                i = packageInfo.versionName;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String e(android.content.Context r6) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.c.e(android.content.Context):java.lang.String");
    }

    public static String f(Context context) {
        if (f == null) {
            f = l(context);
        }
        return f;
    }

    public static String g() {
        if (TextUtils.isEmpty(k)) {
            k = Build.VERSION.RELEASE;
        }
        return k;
    }

    @SuppressLint({"HardwareIds"})
    public static void h(Context context) {
        synchronized (c.class) {
            if (b == null) {
                synchronized (c.class) {
                    try {
                        b = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), "android_id");
                    } catch (Exception e2) {
                        ab.yu.yu.ab.a.b("Utility", e2.toString());
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("mDeviceId : ");
                    sb.append(b);
                    ab.yu.yu.ab.a.c("Utility", sb.toString());
                }
            }
        }
    }

    @SuppressLint({"HardwareIds"})
    private static String i(Context context) {
        String string;
        try {
            string = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception e2) {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        }
        return TextUtils.isEmpty(string) ? "ddeviceid" : string;
    }

    @SuppressLint({"HardwareIds"})
    private static String j(Context context) {
        String str;
        try {
            str = ((TelephonyManager) context.getSystemService("phone")).getSimSerialNumber();
        } catch (Exception e2) {
            ab.yu.yu.ab.a.b("Utility", e2.toString());
            str = "";
        }
        return TextUtils.isEmpty(str) ? "123456" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String k(android.content.Context r2) {
        /*
            java.lang.String r0 = "02:00:00:00:00:00"
            java.lang.String r1 = "wifi"
            java.lang.Object r2 = r2.getSystemService(r1)     // Catch: java.lang.Exception -> L17
            android.net.wifi.WifiManager r2 = (android.net.wifi.WifiManager) r2     // Catch: java.lang.Exception -> L17
            if (r2 == 0) goto L21
            android.net.wifi.WifiInfo r2 = r2.getConnectionInfo()     // Catch: java.lang.Exception -> L17
            if (r2 == 0) goto L21
            java.lang.String r2 = r2.getMacAddress()     // Catch: java.lang.Exception -> L17
            goto L22
        L17:
            r2 = move-exception
            java.lang.String r2 = r2.toString()
            java.lang.String r1 = "Utility"
            ab.yu.yu.ab.a.b(r1, r2)
        L21:
            r2 = r0
        L22:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L2a
            java.lang.String r2 = "02:00:00:00:00:00"
        L2a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.c.k(android.content.Context):java.lang.String");
    }

    private static String l() {
        InputStreamReader inputStreamReader;
        char[] cArr;
        StringBuilder sb = new StringBuilder();
        String str = "02:00:00:00:00:00";
        InputStreamReader inputStreamReader2 = null;
        try {
            cArr = new char[20];
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th) {
            th = th;
            inputStreamReader = inputStreamReader2;
            g.a(inputStreamReader);
            throw th;
        }
        if (!new File("/sys/class/net/eth0/address").exists()) {
            g.a((Closeable) null);
            return "02:00:00:00:00:00";
        }
        inputStreamReader = new InputStreamReader(new FileInputStream("/sys/class/net/eth0/address"));
        while (true) {
            try {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    break;
                }
                if (read != cArr.length || cArr[cArr.length - 1] == '\r') {
                    for (int i2 = 0; i2 < read; i2++) {
                        if (cArr[i2] != '\r') {
                            sb.append(cArr[i2]);
                        }
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("eth mac ? ");
                    sb2.append(new String(cArr));
                    ab.yu.yu.ab.a.d("Utility", sb2.toString());
                }
                str = sb.toString().trim();
            } catch (Exception e3) {
                e = e3;
                inputStreamReader2 = inputStreamReader;
                try {
                    ab.yu.yu.ab.a.d("Utility", e.toString());
                    g.a(inputStreamReader2);
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamReader = inputStreamReader2;
                    g.a(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                g.a(inputStreamReader);
                throw th;
            }
        }
        g.a(inputStreamReader);
        return str;
    }

    private static String m() {
        try {
            return (String) ab.yu.yu.ZP.a.a(Class.forName("com.baidu.tiny.BuildConfig"), (Object) null, "SDK_VERSION");
        } catch (Exception e2) {
            ab.yu.yu.ab.a.d("Utility", e2.toString());
            return null;
        }
    }

    private static String n() {
        ArrayList<NetworkInterface> arrayList;
        byte[] bArr;
        String str = "02:00:00:00:00:00";
        try {
            arrayList = Collections.list(NetworkInterface.getNetworkInterfaces());
        } catch (SocketException e2) {
            ab.yu.yu.ab.a.d("Utility", e2.toString());
            arrayList = null;
        }
        if (arrayList != null) {
            for (NetworkInterface networkInterface : arrayList) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] bArr2 = new byte[0];
                    try {
                        bArr = networkInterface.getHardwareAddress();
                    } catch (SocketException e3) {
                        ab.yu.yu.ab.a.d("Utility", e3.toString());
                        bArr = bArr2;
                    }
                    if (bArr == null) {
                        break;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : bArr) {
                        sb.append(String.format("%02X:", Byte.valueOf(b2)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    str = sb.toString();
                }
            }
        }
        return TextUtils.isEmpty(str) ? "02:00:00:00:00:00" : str;
    }

    public static String a() {
        if (g == null) {
            g = l();
        }
        return g;
    }

    public static String c() {
        if (TextUtils.isEmpty(j)) {
            if (TextUtils.isEmpty(Build.BRAND)) {
                j = Build.MANUFACTURER + Build.MODEL;
            } else {
                j = Build.BRAND + Build.MODEL;
            }
        }
        return j;
    }

    public static String f() {
        if (h == null) {
            a(m());
        }
        return h;
    }

    @SuppressLint({"HardwareIds"})
    public static void g(Context context) {
        if (context != null && c == null) {
            i();
            ab.yu.yu.Vb.a.a(context);
            ab.yu.yu.ab.a.c("Utility", "init");
            String a2 = a(context);
            a = context;
            try {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    r = (applicationInfo.flags & 2) != 0;
                }
                ApplicationInfo applicationInfo2 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                StringBuilder sb = new StringBuilder();
                sb.append("supply : ");
                sb.append(a(context));
                ab.yu.yu.ab.a.c("Utility", sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("applicaionid : ");
                sb2.append(context.getPackageName());
                ab.yu.yu.ab.a.c("Utility", sb2.toString());
                if (applicationInfo2.metaData != null) {
                    String string = applicationInfo2.metaData.getString("ROO_SDK_REPORT_URL");
                    String string2 = applicationInfo2.metaData.getString("ROO_SDK_PRODUCT");
                    if (!TextUtils.isEmpty(string2)) {
                        o = string2;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        p = string;
                    }
                    if (!TextUtils.isEmpty(l)) {
                        q = true;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("supply : ");
                        sb3.append(l);
                        ab.yu.yu.ab.a.c("Utility", sb3.toString());
                    }
                }
            } catch (Exception e2) {
                ab.yu.yu.ab.a.b("Utility", e2.toString());
            }
            if (a2.startsWith(BuildConfig.SDK_CHANNEL)) {
                String e3 = e(context);
                c = e3;
                d = e3;
                f = e3;
                g = e3;
                b = e3;
                return;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            String str = "" + i(context);
            String str2 = "" + j(context);
            String str3 = "";
            try {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("");
                sb4.append(Settings.Secure.getString(context.getContentResolver(), "android_id"));
                str3 = sb4.toString();
            } catch (Exception e4) {
                ab.yu.yu.ab.a.b("Utility", e4.toString());
            }
            c = new UUID(str3.hashCode(), (str.hashCode() << 32) | str2.hashCode()).toString();
            d = "02:00:00:00:00:00";
            d = a();
            if ("02:00:00:00:00:00".equals(d)) {
                d = f(context);
            }
            if (telephonyManager != null) {
                try {
                    synchronized (c.class) {
                        b = telephonyManager.getDeviceId();
                    }
                } catch (SecurityException e5) {
                    ab.yu.yu.ab.a.d("Utility", e5.toString());
                }
            }
            h(context);
        }
    }

    public static String i() {
        if (m == null) {
            try {
                m = (String) ab.yu.yu.ZP.a.a(Class.forName("com.baidu.tiny.BuildConfig"), (Object) null, "SDK_CHANNEL");
            } catch (Exception e2) {
                ab.yu.yu.ab.a.d("Utility", e2.toString());
                m = "";
            }
        }
        return m;
    }

    public static boolean j() {
        return r;
    }

    public static boolean k() {
        return q;
    }

    public static String a(Context context) {
        if (s == null) {
            if (!TextUtils.isEmpty(i())) {
                s = i();
            } else if (!TextUtils.isEmpty(b(context))) {
                s = b(context);
            } else if (j()) {
                s = "app_test";
            } else {
                s = a.a(context);
            }
        }
        return s;
    }

    public static String d() {
        return o;
    }

    public static String h() {
        try {
            return (String) ab.yu.yu.ZP.a.a(Class.forName("com.baidu.tiny.BuildConfig"), (Object) null, "FLAVOR");
        } catch (Exception e2) {
            return "";
        }
    }

    public static String b() {
        if ("02:00:00:00:00:00".equals(d)) {
            Context context = a;
            if (context == null) {
                return d;
            }
            d = f(context);
        }
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String l(android.content.Context r8) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "02:00:00:00:00:00"
            r2 = 0
            r3 = 20
            char[] r3 = new char[r3]     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.lang.String r5 = "/sys/class/net/wlan0/address"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            boolean r4 = r4.exists()     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            if (r4 == 0) goto L74
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.lang.String r6 = "/sys/class/net/wlan0/address"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
        L25:
            int r2 = r4.read(r3)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            r5 = -1
            if (r2 == r5) goto L6d
            int r5 = r3.length     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            r6 = 13
            if (r2 != r5) goto L54
            int r5 = r3.length     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            int r5 = r5 + (-1)
            char r5 = r3[r5]     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            if (r5 == r6) goto L54
            java.lang.String r2 = "Utility"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            r5.<init>()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            java.lang.String r6 = "eth mac ? "
            r5.append(r6)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            r5.append(r6)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            ab.yu.yu.ab.a.d(r2, r5)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            goto L63
        L54:
            r5 = 0
        L55:
            if (r5 >= r2) goto L63
            char r7 = r3[r5]     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            if (r7 == r6) goto L60
            char r7 = r3[r5]     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            r0.append(r7)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
        L60:
            int r5 = r5 + 1
            goto L55
        L63:
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            java.lang.String r2 = r2.trim()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            r1 = r2
            goto L25
        L6d:
            r2 = r4
            goto L74
        L6f:
            r8 = move-exception
            goto Lb5
        L71:
            r0 = move-exception
            r2 = r4
            goto L7c
        L74:
            ab.yu.yu.yu.g.a(r2)
            goto L88
        L78:
            r8 = move-exception
            r4 = r2
            goto Lb5
        L7b:
            r0 = move-exception
        L7c:
            java.lang.String r3 = "Utility"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb3
            ab.yu.yu.ab.a.d(r3, r0)     // Catch: java.lang.Throwable -> Lb3
            ab.yu.yu.yu.g.a(r2)
        L88:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L96
            java.lang.String r0 = "02:00:00:00:00:00"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb2
        L96:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r0 >= r2) goto La0
            java.lang.String r1 = k(r8)
        La0:
            boolean r8 = android.text.TextUtils.isEmpty(r1)
            if (r8 != 0) goto Lae
            java.lang.String r8 = "02:00:00:00:00:00"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto Lb2
        Lae:
            java.lang.String r1 = n()
        Lb2:
            return r1
        Lb3:
            r8 = move-exception
            r4 = r2
        Lb5:
            ab.yu.yu.yu.g.a(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.c.l(android.content.Context):java.lang.String");
    }

    public static String e() {
        return p;
    }
}
