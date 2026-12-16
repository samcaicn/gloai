package f.d.b.e;

import f.d.b.n;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static AtomicBoolean a = new AtomicBoolean(false);

    public static boolean a() {
        synchronized (a) {
            if (a.get()) {
                return false;
            }
            a.set(true);
            return b();
        }
    }

    public static boolean b() {
        if (!f.d.b.w.b.t()) {
            return false;
        }
        try {
            File file = new File(n.y().getFilesDir(), "apminsight/crashCommand");
            file.mkdirs();
            new File(file, "0_" + System.currentTimeMillis()).createNewFile();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
