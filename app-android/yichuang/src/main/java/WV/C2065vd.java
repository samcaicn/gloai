package WV;

import java.util.Random;
import org.chromium.content.browser.LauncherThread;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2065vd {
    public static C2065vd d;
    public final C0682a4 a = new C0682a4(0);
    public final Random b = new Random();
    public final RunnableC1937td c = new Runnable() { // from class: WV.td
        @Override // java.lang.Runnable
        public final void run() {
            C2065vd c2065vd = C2065vd.this;
            C0682a4 c0682a4 = c2065vd.a;
            c0682a4.getClass();
            Z3 z3 = new Z3(c0682a4);
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (z3.hasNext()) {
                C1809rd c1809rd = (C1809rd) z3.next();
                if (c1809rd.w.h) {
                    i++;
                } else if (c1809rd.x.h) {
                    i2++;
                    i5++;
                } else {
                    ServiceConnectionC0418Qd serviceConnectionC0418Qd = c1809rd.y;
                    if (serviceConnectionC0418Qd != null && serviceConnectionC0418Qd.h) {
                        i3++;
                    } else {
                        i4++;
                    }
                    i6++;
                }
            }
            AbstractC1663pK.e(c0682a4.c, "Android.ChildProcessBinding.TotalConnections");
            AbstractC1663pK.e(i, "Android.ChildProcessBinding.StrongConnections");
            AbstractC1663pK.e(i2, "Android.ChildProcessBinding.VisibleConnections");
            AbstractC1663pK.e(i3, "Android.ChildProcessBinding.NotPerceptibleConnections");
            AbstractC1663pK.e(i4, "Android.ChildProcessBinding.WaivedConnections");
            AbstractC1663pK.e(i5, "Android.ChildProcessBinding.ContentVisibleConnections");
            AbstractC1663pK.e(i6, "Android.ChildProcessBinding.ContentWaivedConnections");
            AbstractC1663pK.e(0, "Android.ChildProcessBinding.WaivableConnections");
            LauncherThread.b.postDelayed(c2065vd.c, Math.round(Math.log(c2065vd.b.nextDouble()) * (-1.0d) * 300000));
        }
    };
}
