package com.ss.ugc.effectplatform.util;

import android.content.Context;
import android.os.Build;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DeviceUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class e {
    private static Map<String, Object> a = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long a(android.content.Context r6) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = -1
            r4 = 16
            if (r0 < r4) goto L2d
            android.app.ActivityManager$MemoryInfo r0 = new android.app.ActivityManager$MemoryInfo     // Catch: java.lang.Exception -> L2d
            r0.<init>()     // Catch: java.lang.Exception -> L2d
            java.lang.String r4 = "activity"
            java.lang.Object r6 = r6.getSystemService(r4)     // Catch: java.lang.Exception -> L2d
            java.lang.Class<android.app.ActivityManager> r4 = android.app.ActivityManager.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r4, r1)     // Catch: java.lang.Exception -> L2d
            android.app.ActivityManager r6 = (android.app.ActivityManager) r6     // Catch: java.lang.Exception -> L2d
            if (r6 == 0) goto L2d
            r6.getMemoryInfo(r0)     // Catch: java.lang.Exception -> L2d
            long r0 = r0.totalMem     // Catch: java.lang.Exception -> L2d
            goto L2e
        L2d:
            r0 = r2
        L2e:
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L5f
            r6 = 0
            java.lang.String r2 = "/proc/meminfo"
            java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L58
            r3.<init>(r2)     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L58
            boolean r3 = r3.exists()     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L58
            if (r3 == 0) goto L54
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L58
            r3.<init>(r2)     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L58
            java.lang.String r6 = "MemTotal"
            int r6 = a(r6, r3)     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L52
            long r0 = (long) r6
            r4 = 1024(0x400, double:5.06E-321)
            long r0 = r0 * r4
        L50:
            r6 = r3
            goto L54
        L52:
            r6 = move-exception
            goto L5b
        L54:
            a(r6)
            goto L5f
        L58:
            r0 = move-exception
            r3 = r6
            r6 = r0
        L5b:
            a(r3)
            throw r6
        L5f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.util.e.a(android.content.Context):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long b(android.content.Context r5) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = -1
            r4 = 16
            if (r0 < r4) goto L2d
            android.app.ActivityManager$MemoryInfo r0 = new android.app.ActivityManager$MemoryInfo     // Catch: java.lang.Exception -> L2d
            r0.<init>()     // Catch: java.lang.Exception -> L2d
            java.lang.String r4 = "activity"
            java.lang.Object r5 = r5.getSystemService(r4)     // Catch: java.lang.Exception -> L2d
            java.lang.Class<android.app.ActivityManager> r4 = android.app.ActivityManager.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r4, r1)     // Catch: java.lang.Exception -> L2d
            android.app.ActivityManager r5 = (android.app.ActivityManager) r5     // Catch: java.lang.Exception -> L2d
            if (r5 == 0) goto L2d
            r5.getMemoryInfo(r0)     // Catch: java.lang.Exception -> L2d
            long r0 = r0.availMem     // Catch: java.lang.Exception -> L2d
            goto L2e
        L2d:
            r0 = r2
        L2e:
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L57
            r5 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L54
            java.lang.String r3 = "/proc/meminfo"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L54
            java.lang.String r5 = "MemAvailable"
            int r5 = a(r5, r2)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            long r0 = (long) r5
            r3 = 1024(0x400, double:5.06E-321)
            long r0 = r0 * r3
            a(r2)
            goto L57
        L49:
            r5 = move-exception
            goto L50
        L4b:
            r5 = r2
            goto L54
        L4d:
            r0 = move-exception
            r2 = r5
            r5 = r0
        L50:
            a(r2)
            throw r5
        L54:
            a(r5)
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.util.e.b(android.content.Context):long");
    }

    public static int a(String str, FileInputStream fileInputStream) {
        byte[] bArr = new byte[MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION];
        try {
            int read = fileInputStream.read(bArr);
            int i = 0;
            while (i < read) {
                if (bArr[i] == 10 || i == 0) {
                    if (bArr[i] == 10) {
                        i++;
                    }
                    for (int i2 = i; i2 < read; i2++) {
                        int i3 = i2 - i;
                        if (bArr[i2] != str.charAt(i3)) {
                            break;
                        }
                        if (i3 == str.length() - 1) {
                            return a(bArr, i2);
                        }
                    }
                }
                i++;
            }
            return -1;
        } catch (IOException | NumberFormatException unused) {
            return -1;
        }
    }

    private static int a(byte[] bArr, int i) {
        while (i < bArr.length && bArr[i] != 10) {
            if (Character.isDigit(bArr[i])) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    public static String a() {
        Object obj = a.get("cache_key_cpu_model");
        if (obj != null) {
            return (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        }
        String b = b();
        a.put("cache_key_cpu_model", b);
        return b;
    }

    private static synchronized String b() {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e2;
        synchronized (e.class) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    if (new File("/proc/cpuinfo").exists()) {
                        bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
                        while (true) {
                            try {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    bufferedReader2 = bufferedReader;
                                    break;
                                }
                                if (readLine.contains(":")) {
                                    String[] split = readLine.split(":");
                                    if (split[0].contains("Hardware")) {
                                        String str = split[1];
                                        a(bufferedReader);
                                        return str;
                                    }
                                }
                            } catch (Exception e3) {
                                e2 = e3;
                                e2.printStackTrace();
                                a(bufferedReader);
                                return Build.HARDWARE;
                            }
                        }
                    }
                    a(bufferedReader2);
                } catch (Throwable th2) {
                    th = th2;
                    a((Closeable) null);
                    throw th;
                }
            } catch (Exception e4) {
                bufferedReader = null;
                e2 = e4;
            } catch (Throwable th3) {
                th = th3;
                a((Closeable) null);
                throw th;
            }
            return Build.HARDWARE;
        }
    }

    private static void a(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite");
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static a c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Object obj = a.get("cache_key_memory_info");
        if (obj != null) {
            return (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite");
        }
        a d2 = d(context2);
        a.put("cache_key_memory_info", d2);
        return d2;
    }

    private static a d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a aVar = new a();
        aVar.a = a(context2);
        aVar.b = b(context2);
        return aVar;
    }

    /* compiled from: DeviceUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private long a;
        private long b;

        public long a() {
            return this.a;
        }
    }
}
