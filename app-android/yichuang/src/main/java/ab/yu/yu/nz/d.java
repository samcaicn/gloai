package ab.yu.yu.nz;

import android.os.Build;
import android.os.Environment;
import android.os.StatFs;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class d {
    private static boolean a;
    private static long b;
    private static boolean c;
    private static long d;

    public static long a() {
        long blockCount;
        if (a) {
            return b;
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        if (Build.VERSION.SDK_INT >= 18) {
            blockCount = statFs.getBlockCountLong();
        } else {
            blockCount = statFs.getBlockCount();
        }
        b = blockCount * blockSize;
        a = true;
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long a(android.content.Context r5) {
        /*
            if (r5 != 0) goto L5
            r0 = 0
            return r0
        L5:
            boolean r0 = ab.yu.yu.nz.d.c
            if (r0 == 0) goto Lc
            long r0 = ab.yu.yu.nz.d.d
            return r0
        Lc:
            java.lang.String r0 = "/proc/meminfo"
            r1 = 0
            r2 = 1
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Exception -> L2e
            r3.<init>(r0)     // Catch: java.lang.Exception -> L2e
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L2e
            r4 = 8192(0x2000, float:1.14794E-41)
            r0.<init>(r3, r4)     // Catch: java.lang.Exception -> L2e
            java.lang.String r3 = r0.readLine()     // Catch: java.lang.Exception -> L2e
            java.lang.String r4 = "\\s+"
            java.lang.String[] r3 = r3.split(r4)     // Catch: java.lang.Exception -> L2e
            r3 = r3[r2]     // Catch: java.lang.Exception -> L2e
            r0.close()     // Catch: java.lang.Exception -> L2c
            goto L39
        L2c:
            r0 = move-exception
            goto L30
        L2e:
            r0 = move-exception
            r3 = r1
        L30:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "SysUtil"
            ab.yu.yu.ab.a.d(r1, r0)
        L39:
            if (r3 != 0) goto L50
            java.lang.String r0 = "activity"
            java.lang.Object r5 = r5.getSystemService(r0)
            android.app.ActivityManager r5 = (android.app.ActivityManager) r5
            android.app.ActivityManager$MemoryInfo r0 = new android.app.ActivityManager$MemoryInfo
            r0.<init>()
            r5.getMemoryInfo(r0)
            long r0 = r0.totalMem
            ab.yu.yu.nz.d.d = r0
            goto L5e
        L50:
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            long r0 = r5.longValue()
            r3 = 1024(0x400, double:5.06E-321)
            long r0 = r0 * r3
            ab.yu.yu.nz.d.d = r0
        L5e:
            ab.yu.yu.nz.d.c = r2
            long r0 = ab.yu.yu.nz.d.d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.nz.d.a(android.content.Context):long");
    }
}
