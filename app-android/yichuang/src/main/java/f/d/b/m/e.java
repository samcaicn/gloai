package f.d.b.m;

import f.d.b.n;
import f.d.b.u.q;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e {
    public static boolean a(long j) {
        if (q.e(2)) {
            return true;
        }
        if (q.e(1024)) {
            return false;
        }
        return (f.d.b.w.a.b.s() == -1 || j - f.d.b.w.a.b.s() <= n.z().getLaunchCrashInterval()) && !(n.D() && n.G() == 0);
    }
}
