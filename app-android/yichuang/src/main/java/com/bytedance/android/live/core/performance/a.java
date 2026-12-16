package com.bytedance.android.live.core.performance;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.android.live.core.utils.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import org.json.JSONObject;

/* compiled from: CommonMonitorUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static long f3377a = -1;

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0091, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008e, code lost:
    
        if (r1 == null) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double a() {
        /*
            java.lang.String r0 = "%"
            r1 = 0
            r2 = 0
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L86
            java.lang.String r5 = "top -n 1"
            java.lang.Process r1 = r4.exec(r5)     // Catch: java.lang.Throwable -> L86
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L86
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L86
            java.io.InputStream r6 = r1.getInputStream()     // Catch: java.lang.Throwable -> L86
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L86
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L86
            r5 = -1
            r6 = -1
        L20:
            java.lang.String r7 = r4.readLine()     // Catch: java.lang.Throwable -> L86
            if (r7 == 0) goto L80
            java.lang.String r7 = r7.trim()     // Catch: java.lang.Throwable -> L86
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L86
            if (r8 == 0) goto L31
            goto L20
        L31:
            int r8 = a(r7)     // Catch: java.lang.Throwable -> L86
            if (r8 == r5) goto L39
            r6 = r8
            goto L20
        L39:
            int r8 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L86
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L86
            boolean r8 = r7.startsWith(r8)     // Catch: java.lang.Throwable -> L86
            if (r8 == 0) goto L20
            if (r6 != r5) goto L4a
            goto L20
        L4a:
            java.lang.String r8 = "\\s+"
            java.lang.String[] r7 = r7.split(r8)     // Catch: java.lang.Throwable -> L86
            int r8 = r7.length     // Catch: java.lang.Throwable -> L86
            if (r8 > r6) goto L54
            goto L20
        L54:
            r7 = r7[r6]     // Catch: java.lang.Throwable -> L86
            boolean r8 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> L86
            if (r8 == 0) goto L65
            r8 = 0
            int r9 = r7.lastIndexOf(r0)     // Catch: java.lang.Throwable -> L86
            java.lang.String r7 = r7.substring(r8, r9)     // Catch: java.lang.Throwable -> L86
        L65:
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NumberFormatException -> L20 java.lang.Throwable -> L86
            r9 = 26
            if (r8 < r9) goto L7a
            double r7 = java.lang.Double.parseDouble(r7)     // Catch: java.lang.NumberFormatException -> L20 java.lang.Throwable -> L86
            java.lang.Runtime r9 = java.lang.Runtime.getRuntime()     // Catch: java.lang.NumberFormatException -> L20 java.lang.Throwable -> L86
            int r2 = r9.availableProcessors()     // Catch: java.lang.NumberFormatException -> L20 java.lang.Throwable -> L86
            double r2 = (double) r2     // Catch: java.lang.NumberFormatException -> L20 java.lang.Throwable -> L86
            double r7 = r7 / r2
            goto L7e
        L7a:
            double r7 = java.lang.Double.parseDouble(r7)     // Catch: java.lang.NumberFormatException -> L20 java.lang.Throwable -> L86
        L7e:
            r2 = r7
            goto L20
        L80:
            if (r1 == 0) goto L91
        L82:
            r1.destroy()
            goto L91
        L86:
            r0 = move-exception
            java.lang.String r4 = "CommonMonitorUtil"
            java.lang.String r5 = ""
            com.bytedance.common.utility.Logger.e(r4, r5, r0)     // Catch: java.lang.Throwable -> L92
            if (r1 == 0) goto L91
            goto L82
        L91:
            return r2
        L92:
            r0 = move-exception
            if (r1 == 0) goto L98
            r1.destroy()
        L98:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.performance.a.a():double");
    }

    private static int a(String str) {
        if (!str.contains("CPU")) {
            return -1;
        }
        String[] split = str.split("\\s+");
        for (int i = 0; i < split.length; i++) {
            if (split[i].contains("CPU")) {
                return i;
            }
        }
        return -1;
    }

    public static int a(Context context) {
        ActivityManager activityManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("activity"), ActivityManager.class, "com.byted.broadcast.lite")) == null) {
            return -1;
        }
        return activityManager.getMemoryClass();
    }

    public static long b() {
        long maxMemory = Runtime.getRuntime().maxMemory();
        Debug.MemoryInfo a2 = a(Process.myPid(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (Build.VERSION.SDK_INT < 23 || a2 == null) {
            return -1L;
        }
        return maxMemory - (Integer.parseInt(a2.getMemoryStat("summary.java-heap")) * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
    }

    public static long c() {
        return Debug.getNativeHeapFreeSize();
    }

    public static Debug.MemoryInfo a(int i, Context context) {
        ActivityManager activityManager;
        Debug.MemoryInfo[] processMemoryInfo;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("activity"), ActivityManager.class, "com.byted.broadcast.lite")) == null || (processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{i})) == null) {
            return null;
        }
        return processMemoryInfo[0];
    }

    public static void a(JSONObject jSONObject, Context context, int i) {
        ActivityManager activityManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (jSONObject == null || context2 == null || (activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("activity"), ActivityManager.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{i});
        try {
            jSONObject.put("total_mem", processMemoryInfo[0].getTotalPss());
            jSONObject.put("mem_class", a(context2));
            jSONObject.put("uss", processMemoryInfo[0].getTotalPrivateDirty());
            jSONObject.put("pss", processMemoryInfo[0].getTotalPss());
            jSONObject.put("rss", processMemoryInfo[0].getTotalSharedDirty());
            jSONObject.put("dalvikPss", processMemoryInfo[0].dalvikPss);
            jSONObject.put("dalvikPrivateDirty", processMemoryInfo[0].dalvikPrivateDirty);
            jSONObject.put("dalvikSharedDirty", processMemoryInfo[0].dalvikSharedDirty);
            jSONObject.put("nativePss", processMemoryInfo[0].nativePss);
            jSONObject.put("nativePrivateDirty", processMemoryInfo[0].nativePrivateDirty);
            jSONObject.put("nativeSharedDirty", processMemoryInfo[0].nativeSharedDirty);
        } catch (Throwable unused) {
        }
    }

    public static int a(Context context, int i) {
        ActivityManager activityManager;
        Debug.MemoryInfo[] processMemoryInfo;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("activity"), ActivityManager.class, "com.byted.broadcast.lite")) == null || (processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{i})) == null || processMemoryInfo.length <= 0) {
            return -1;
        }
        return processMemoryInfo[0].dalvikPss;
    }

    public static boolean d() {
        File file = new File("/proc/stat");
        return file.exists() && file.canRead();
    }
}
