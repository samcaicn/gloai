package f.d.b.w;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {
    public static long a = -30000;
    public static File b;

    public static String a(long j, String str) {
        try {
            return f.d.b.u.i.z(new File(f.d.b.u.n.H(f.d.b.n.x()), "apminsight/TrackInfo/" + ((j - (j % 86400000)) / 86400000) + "/" + str));
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    public static void b() {
        File file = new File(f.d.b.u.n.H(f.d.b.n.x()), "apminsight/TrackInfo/");
        String[] list = file.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            for (int i = 0; i < list.length - 5; i++) {
                f.d.b.u.i.s(new File(file, list[i]));
            }
        }
    }

    public static void c(long j) {
        if (j - a < 30000) {
            return;
        }
        a = j;
        try {
            f.d.b.u.i.k(d(), String.valueOf(System.currentTimeMillis()), false);
        } catch (IOException unused) {
        }
    }

    public static File d() {
        if (b == null) {
            long currentTimeMillis = System.currentTimeMillis();
            b = new File(f.d.b.u.n.H(f.d.b.n.x()), "apminsight/TrackInfo/" + ((currentTimeMillis - (currentTimeMillis % 86400000)) / 86400000) + "/" + f.d.b.n.w());
        }
        return b;
    }
}
