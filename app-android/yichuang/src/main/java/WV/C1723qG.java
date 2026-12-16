package WV;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import java.util.ListIterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1723qG implements OnBackAnimationCallback {
    public final /* synthetic */ C1467mG a;
    public final /* synthetic */ C1467mG b;
    public final /* synthetic */ C1531nG c;
    public final /* synthetic */ C1531nG d;

    public C1723qG(C1467mG c1467mG, C1467mG c1467mG2, C1531nG c1531nG, C1531nG c1531nG2) {
        this.a = c1467mG;
        this.b = c1467mG2;
        this.c = c1531nG;
        this.d = c1531nG2;
    }

    public final void onBackCancelled() {
        this.d.a();
    }

    public final void onBackInvoked() {
        this.c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        this.b.g(new U9(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        Object obj;
        C1467mG c1467mG = this.a;
        C2.c(backEvent);
        C2.d(backEvent);
        C2.a(backEvent);
        C2.b(backEvent);
        C2042vG c2042vG = c1467mG.c;
        R3 r3 = c2042vG.b;
        r3.getClass();
        ListIterator listIterator = r3.listIterator(r3.c);
        while (true) {
            if (listIterator.hasPrevious()) {
                obj = listIterator.previous();
                if (((C0015Ap) obj).a) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        C0015Ap c0015Ap = (C0015Ap) obj;
        if (c2042vG.c != null) {
            c2042vG.a();
        }
        c2042vG.c = c0015Ap;
        if (c0015Ap != null) {
            C0301Lp c0301Lp = c0015Ap.d;
            c0301Lp.v();
            c0301Lp.w(new C0275Kp(c0301Lp), false);
        }
    }
}
