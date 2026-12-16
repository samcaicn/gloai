package com.apm.insight.runtime;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private static long f869a = -1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static long f870a = -1;

        public static long a() {
            if (r.f869a == -1) {
                long unused = r.f869a = 1000 / b();
            }
            return r.f869a;
        }

        public static long a(long j) {
            long j2 = f870a;
            if (j2 > 0) {
                return j2;
            }
            long sysconf = Build.VERSION.SDK_INT >= 21 ? Os.sysconf(OsConstants._SC_CLK_TCK) : Build.VERSION.SDK_INT >= 14 ? a("_SC_CLK_TCK", j) : j;
            if (sysconf > 0) {
                j = sysconf;
            }
            f870a = j;
            return j;
        }

        private static long a(String str, long j) {
            try {
                int i = ZeusTransformUtils.forName("libcore.io.OsConstants", "com.byted.broadcast.lite").getField(str).getInt(null);
                Class forName = ZeusTransformUtils.forName("libcore.io.Libcore", "com.byted.broadcast.lite");
                Class forName2 = ZeusTransformUtils.forName("libcore.io.Os", "com.byted.broadcast.lite");
                return ((Long) ZeusTransformUtils.preCheckCast(forName2.getMethod("sysconf", Integer.TYPE).invoke(forName.getField("os").get(null), Integer.valueOf(i)), Long.class, "com.byted.broadcast.lite")).longValue();
            } catch (Throwable th) {
                th.printStackTrace();
                return j;
            }
        }

        public static long b() {
            return a(100L);
        }
    }
}
