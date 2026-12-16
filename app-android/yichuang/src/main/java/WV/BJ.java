package WV;

import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BJ extends AbstractC0804c {
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static final AtomicReference e;
    public static final AtomicLong f;
    public static final ConcurrentLinkedQueue g;

    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        String str = Build.FINGERPRINT;
        if (str != null && !"robolectric".equals(str)) {
            z = false;
        } else {
            z = true;
        }
        b = z;
        String str2 = Build.HARDWARE;
        if (!"goldfish".equals(str2) && !"ranchu".equals(str2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        c = z2;
        String str3 = Build.TYPE;
        if (!"eng".equals(str3) && !"userdebug".equals(str3)) {
            z3 = false;
        }
        d = z3;
        e = new AtomicReference();
        f = new AtomicLong();
        g = new ConcurrentLinkedQueue();
    }
}
