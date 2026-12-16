package f.d.b.w;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class s {
    public static long a = -1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a {
        public static long a = -1;

        public static long a() {
            if (s.a == -1) {
                long unused = s.a = 1000 / d();
            }
            return s.a;
        }

        public static long b(long j) {
            long j2 = a;
            if (j2 > 0) {
                return j2;
            }
            int i = Build.VERSION.SDK_INT;
            long sysconf = i >= 21 ? Os.sysconf(OsConstants._SC_CLK_TCK) : i >= 14 ? c("_SC_CLK_TCK", j) : j;
            if (sysconf > 0) {
                j = sysconf;
            }
            a = j;
            return j;
        }

        public static long c(String str, long j) {
            try {
                int i = Class.forName("libcore.io.OsConstants").getField(str).getInt(null);
                Class<?> cls = Class.forName("libcore.io.Libcore");
                Class<?> cls2 = Class.forName("libcore.io.Os");
                return ((Long) cls2.getMethod("sysconf", Integer.TYPE).invoke(cls.getField("os").get(null), Integer.valueOf(i))).longValue();
            } catch (Throwable th) {
                th.printStackTrace();
                return j;
            }
        }

        public static long d() {
            return b(100L);
        }
    }
}
