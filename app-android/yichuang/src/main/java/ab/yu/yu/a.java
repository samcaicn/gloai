package ab.yu.yu;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    private static String a;
    private static String b;

    public static String a(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        a = c(context);
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        a = a(context, "cztchannel");
        if (TextUtils.isEmpty(a)) {
            return "guanfang";
        }
        b(context, a);
        return a;
    }

    public static String b(Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        b = a(context, "s2");
        return !TextUtils.isEmpty(b) ? b : "";
    }

    private static String c(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return (d(context) == -1 || defaultSharedPreferences.getInt("cztchannel_version", -1) == -1) ? "" : defaultSharedPreferences.getString("cztchannel", "");
    }

    private static int d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            ab.yu.yu.ab.a.b("ChannelUtil", e.toString());
            return -1;
        }
    }

    private static void b(Context context, String str) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putString("cztchannel", str);
        edit.putInt("cztchannel_version", d(context));
        edit.apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(android.content.Context r4, java.lang.String r5) {
        /*
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo()
            java.lang.String r4 = r4.sourceDir
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "assets/"
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = ""
            r1 = 0
            java.util.zip.ZipFile r2 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L51
            java.util.Enumeration r4 = r2.entries()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
        L23:
            boolean r1 = r4.hasMoreElements()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r4.nextElement()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            java.util.zip.ZipEntry r1 = (java.util.zip.ZipEntry) r1     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            boolean r3 = r1.startsWith(r5)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            if (r3 == 0) goto L23
            r0 = r1
        L3a:
            r2.close()     // Catch: java.io.IOException -> L3e
            goto L6b
        L3e:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "ChannelUtil"
            ab.yu.yu.ab.a.b(r5, r4)
            goto L6b
        L49:
            r4 = move-exception
            r1 = r2
            goto L86
        L4c:
            r4 = move-exception
            r1 = r2
            goto L52
        L4f:
            r4 = move-exception
            goto L86
        L51:
            r4 = move-exception
        L52:
            java.lang.String r5 = "ChannelUtil"
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L85
            ab.yu.yu.ab.a.b(r5, r4)     // Catch: java.lang.Throwable -> L85
            if (r1 == 0) goto L6b
            r1.close()     // Catch: java.io.IOException -> L61
            goto L6b
        L61:
            r4 = move-exception
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "ChannelUtil"
            ab.yu.yu.ab.a.b(r5, r4)
        L6b:
            java.lang.String r4 = "_"
            java.lang.String[] r4 = r0.split(r4)
            java.lang.String r5 = ""
            int r1 = r4.length
            r2 = 2
            if (r1 < r2) goto L84
            r5 = 0
            r4 = r4[r5]
            int r4 = r4.length()
            int r4 = r4 + 1
            java.lang.String r5 = r0.substring(r4)
        L84:
            return r5
        L85:
            r4 = move-exception
        L86:
            if (r1 == 0) goto L96
            r1.close()     // Catch: java.io.IOException -> L8c
            goto L96
        L8c:
            r5 = move-exception
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "ChannelUtil"
            ab.yu.yu.ab.a.b(r0, r5)
        L96:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.a.a(android.content.Context, java.lang.String):java.lang.String");
    }
}
