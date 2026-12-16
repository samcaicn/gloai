package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Iy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0232Iy {
    public static final void a(GY gy, XM xm, C0569Vy c0569Vy) {
        AutoCloseable autoCloseable;
        HY hy = gy.a;
        if (hy != null) {
            synchronized (hy.a) {
                autoCloseable = (AutoCloseable) hy.b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        NM nm = (NM) autoCloseable;
        if (nm != null && !nm.c) {
            nm.b(c0569Vy, xm);
            EnumC0439Qy enumC0439Qy = c0569Vy.c;
            if (enumC0439Qy != EnumC0439Qy.b && !enumC0439Qy.a(EnumC0439Qy.d)) {
                c0569Vy.a(new C0206Hy(c0569Vy, xm));
            } else {
                xm.d();
            }
        }
    }
}
