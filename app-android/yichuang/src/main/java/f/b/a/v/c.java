package f.b.a.v;

import android.util.Log;
import f.b.a.i;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LogcatLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c implements i {
    public static final Set<String> a = new HashSet();

    @Override // f.b.a.i
    public void a(String str, Throwable th) {
        Set<String> set = a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    @Override // f.b.a.i
    public void b(String str) {
        a(str, null);
    }

    public void c(String str, Throwable th) {
        if (f.b.a.c.a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // f.b.a.i
    public void debug(String str) {
        c(str, null);
    }

    @Override // f.b.a.i
    public void error(String str, Throwable th) {
        if (f.b.a.c.a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
