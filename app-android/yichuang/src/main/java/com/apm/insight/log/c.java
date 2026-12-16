package com.apm.insight.log;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import com.apm.insight.log.a.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements e {
    public static boolean a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String b2 = b();
        if (b2 == null || b2.contains(":")) {
            return false;
        }
        return b2.equals(context2.getPackageName()) || b2.equals(context2.getApplicationInfo().processName);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        if (r0 != null) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b() {
        /*
            java.lang.String r0 = "com.byted.broadcast.lite"
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto Ld
            java.lang.String r0 = android.app.Application.getProcessName()
            return r0
        Ld:
            r1 = 0
            java.lang.String r2 = "android.app.ActivityThread"
            java.lang.Class r2 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r2, r0)     // Catch: java.lang.Exception -> L30
            java.lang.String r3 = "currentProcessName"
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L30
            java.lang.reflect.Method r2 = r2.getMethod(r3, r5)     // Catch: java.lang.Exception -> L30
            r3 = 1
            r2.setAccessible(r3)     // Catch: java.lang.Exception -> L30
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L30
            java.lang.Object r2 = r2.invoke(r1, r3)     // Catch: java.lang.Exception -> L30
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r0)     // Catch: java.lang.Exception -> L30
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L30
            return r0
        L30:
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L64
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L64
            java.lang.String r3 = "/proc/self/cmdline"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L64
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L64
            java.lang.String r2 = r0.readLine()     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L65
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L65
            if (r3 != 0) goto L54
            java.lang.String r2 = r2.trim()     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L65
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L58 java.lang.Exception -> L65
            if (r3 != 0) goto L54
            r0.close()     // Catch: java.lang.Exception -> L53
        L53:
            return r2
        L54:
            r0.close()     // Catch: java.lang.Exception -> L68
            goto L68
        L58:
            r1 = move-exception
            goto L5e
        L5a:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
        L5e:
            if (r0 == 0) goto L63
            r0.close()     // Catch: java.lang.Exception -> L63
        L63:
            throw r1
        L64:
            r0 = r1
        L65:
            if (r0 == 0) goto L68
            goto L54
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.log.c.b():java.lang.String");
    }

    public static String b(Context context) {
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            str = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = null;
        }
        return TextUtils.isEmpty(str) ? EnvironmentCompat.MEDIA_UNKNOWN : str;
    }

    @Override // com.apm.insight.log.a.e
    public void c() {
        System.loadLibrary("volc_log");
    }

    public static File c(Context context) {
        File file = new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getFilesDir(), "volc_log");
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file, "logs");
        if (!file2.exists()) {
            file2.mkdir();
        }
        return file2;
    }

    public static String d(Context context) {
        File file = new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getFilesDir(), "volc_log");
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file, "cache");
        if (!file2.exists()) {
            file2.mkdir();
        }
        return file2.getAbsolutePath();
    }

    public static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (ZeusTransformUtils.instanceOf(th2, UnknownHostException.class)) {
                return "ALOG:UnknownHostException";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            th.printStackTrace(printWriter);
        } catch (Throwable unused) {
        }
        printWriter.flush();
        return stringWriter.toString();
    }
}
