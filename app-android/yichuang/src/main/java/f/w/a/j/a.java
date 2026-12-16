package f.w.a.j;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: QMUIDeviceHelper.java */
@SuppressLint({"PrivateApi"})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static String b;
    public static String c;
    public static final String[] a = {"m9", "M9", "mx", "MX"};
    public static final String d = Build.BRAND.toLowerCase();

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x003c -> B:31:0x0073). Please report as a decompilation issue!!! */
    static {
        /*
            java.lang.String r0 = "m9"
            java.lang.String r1 = "M9"
            java.lang.String r2 = "mx"
            java.lang.String r3 = "MX"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3}
            f.w.a.j.a.a = r0
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r0 = r0.toLowerCase()
            f.w.a.j.a.d = r0
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.String r2 = "QMUIDeviceHelper"
            r3 = 26
            if (r1 >= r3) goto L73
            r1 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.io.File r5 = android.os.Environment.getRootDirectory()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r6 = "build.prop"
            r4.<init>(r5, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r0.load(r3)     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L66
            r3.close()     // Catch: java.io.IOException -> L3b
            goto L73
        L3b:
            r1 = move-exception
            r1.printStackTrace()
            goto L73
        L40:
            r1 = move-exception
            goto L48
        L42:
            r0 = move-exception
            goto L68
        L44:
            r3 = move-exception
            r7 = r3
            r3 = r1
            r1 = r7
        L48:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r4.<init>()     // Catch: java.lang.Throwable -> L66
            java.lang.String r5 = "read file error "
            r4.append(r5)     // Catch: java.lang.Throwable -> L66
            java.lang.String r1 = r1.getLocalizedMessage()     // Catch: java.lang.Throwable -> L66
            r4.append(r1)     // Catch: java.lang.Throwable -> L66
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L66
            android.util.Log.e(r2, r1)     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto L73
            r3.close()     // Catch: java.io.IOException -> L3b
            goto L73
        L66:
            r0 = move-exception
            r1 = r3
        L68:
            if (r1 == 0) goto L72
            r1.close()     // Catch: java.io.IOException -> L6e
            goto L72
        L6e:
            r1 = move-exception
            r1.printStackTrace()
        L72:
            throw r0
        L73:
            java.lang.String r1 = "android.os.SystemProperties"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L98
            java.lang.String r3 = "get"
            r4 = 1
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L98
            r5 = 0
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r4[r5] = r6     // Catch: java.lang.Exception -> L98
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r3, r4)     // Catch: java.lang.Exception -> L98
            java.lang.String r3 = "ro.miui.ui.version.name"
            java.lang.String r3 = a(r0, r1, r3)     // Catch: java.lang.Exception -> L98
            f.w.a.j.a.b = r3     // Catch: java.lang.Exception -> L98
            java.lang.String r3 = "ro.build.display.id"
            java.lang.String r0 = a(r0, r1, r3)     // Catch: java.lang.Exception -> L98
            f.w.a.j.a.c = r0     // Catch: java.lang.Exception -> L98
            goto Lb1
        L98:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "read SystemProperties error "
            r1.append(r3)
            java.lang.String r0 = r0.getLocalizedMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.e(r2, r0)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.w.a.j.a.<clinit>():void");
    }

    @Nullable
    public static String a(Properties properties, Method method, String str) {
        String property = properties.getProperty(str);
        if (property == null) {
            try {
                property = (String) method.invoke(null, str);
            } catch (Exception unused) {
            }
        }
        return property != null ? property.toLowerCase() : property;
    }

    public static boolean b() {
        return d.contains("essential");
    }

    public static boolean c() {
        return !TextUtils.isEmpty(c) && c.contains("flyme");
    }

    public static boolean d() {
        boolean z;
        String group;
        String str = c;
        if (str != null && !str.equals("")) {
            Matcher matcher = Pattern.compile("(\\d+\\.){2}\\d").matcher(c);
            if (matcher.find() && (group = matcher.group()) != null && !group.equals("")) {
                String[] split = group.split("\\.");
                if (split.length >= 1 && Integer.parseInt(split[0]) < 8) {
                    z = true;
                    return !k() && z;
                }
            }
        }
        z = false;
        if (k()) {
        }
    }

    public static boolean e() {
        return !TextUtils.isEmpty(b);
    }

    public static boolean f() {
        return "v5".equals(b);
    }

    public static boolean g() {
        return "v6".equals(b);
    }

    public static boolean h() {
        return "v7".equals(b);
    }

    public static boolean i() {
        return "v8".equals(b);
    }

    public static boolean j() {
        return "v9".equals(b);
    }

    public static boolean k() {
        return l(a) || c();
    }

    public static boolean l(String[] strArr) {
        String str = Build.BOARD;
        if (str == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean m() {
        String str = Build.MODEL;
        return str != null && str.toLowerCase().contains("zte c2016");
    }

    public static boolean n() {
        String str = Build.MODEL;
        return str != null && str.toLowerCase().contains("zuk z1");
    }
}
