package WV;

import android.os.Build;
import dalvik.system.VMStack;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.m2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1453m2 extends AbstractC0954eI {
    private static final boolean e = C1389l2.a();
    private static final boolean f;
    private static final AbstractC0890dI g;

    static {
        boolean z;
        String str = Build.FINGERPRINT;
        if (str != null && !"robolectric".equals(str)) {
            z = false;
        } else {
            z = true;
        }
        f = z;
        g = new C1325k2();
    }

    public static Class r() {
        return VMStack.getStackClass2();
    }

    public static boolean s() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return C1389l2.class.getName().equals(t());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String t() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // WV.AbstractC0954eI
    public HA c(String str) {
        AtomicReference atomicReference = BJ.e;
        if (atomicReference.get() != null) {
            return ((C2051vP) atomicReference.get()).a(str);
        }
        int length = str.length() - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            char charAt = str.charAt(length);
            if (charAt == '$') {
                str = str.replace('$', '.');
                break;
            }
            if (charAt == '.') {
                break;
            }
            length--;
        }
        AbstractC0804c abstractC0804c = new AbstractC0804c(str);
        if (!BJ.b && !BJ.c) {
            if (BJ.d) {
                C2051vP c2051vP = C2179xP.d;
                c2051vP.getClass();
                new C2179xP(abstractC0804c.a(), Level.OFF, c2051vP.b, c2051vP.c);
            }
        } else {
            String a = abstractC0804c.a();
            Set set = C2179xP.b;
            C1209iD c1209iD = C2179xP.c;
            new AbstractC0804c(a);
        }
        AbstractC2301zJ.a.offer(abstractC0804c);
        if (BJ.e.get() != null) {
            while (true) {
                BJ bj = (BJ) AbstractC2301zJ.a.poll();
                if (bj == null) {
                    break;
                }
                ((C2051vP) BJ.e.get()).a(bj.a());
            }
        }
        return abstractC0804c;
    }

    @Override // WV.AbstractC0954eI
    public AbstractC0890dI e() {
        return g;
    }

    @Override // WV.AbstractC0954eI
    public AbstractC0577Wg h() {
        return FJ.b;
    }

    public String q() {
        return "platform: Android";
    }
}
