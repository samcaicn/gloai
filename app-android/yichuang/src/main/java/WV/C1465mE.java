package WV;

import android.os.SystemClock;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mE, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1465mE implements EW {
    public final Map a = Collections.synchronizedMap(new HashMap());

    @Override // WV.EW
    public final void a(int i, int i2, int i3, int i4, String str) {
        long f = f(str);
        g(f, str, J.N.JIIIIJO(1, i, i2, i3, i4, f, str));
    }

    @Override // WV.EW
    public final void b(String str, boolean z) {
        long f = f(str);
        g(f, str, J.N.JJOZ(0, f, str, z));
    }

    @Override // WV.EW
    public final void c(int i, int i2, int i3, int i4, String str) {
        long f = f(str);
        g(f, str, J.N.JIIIIJO(0, i, i2, i3, i4, f, str));
    }

    @Override // WV.EW
    public final void d(long j, String str) {
        J.N.VJO(39, SystemClock.elapsedRealtime() - j, str);
    }

    @Override // WV.EW
    public final void e(int i, String str) {
        long f = f(str);
        g(f, str, J.N.JIJO(0, i, f, str));
    }

    public final long f(String str) {
        Long l = (Long) this.a.get(str);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public final void g(long j, String str, long j2) {
        if (j != j2) {
            this.a.put(str, Long.valueOf(j2));
        }
    }
}
