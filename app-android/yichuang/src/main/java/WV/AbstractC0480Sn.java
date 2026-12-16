package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Sn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0480Sn {
    public abstract C0662Zn a(C0662Zn c0662Zn, ZG zg);

    public final C0662Zn b(C0662Zn c0662Zn, ZG zg) {
        try {
            a(c0662Zn, zg);
            if (AbstractC2244yQ.b(c0662Zn.a(EnumC0454Rn.h).b, 1)) {
                C0636Yn c0636Yn = new C0636Yn(c0662Zn);
                c0636Yn.b(this, 3);
                return c0636Yn.a();
            }
            return c0662Zn;
        } catch (RuntimeException e) {
            AbstractC0348Nl.a(e, c0662Zn, "AppDoctorSafeMode".substring(0, Math.min(17, 23)));
            C0636Yn c0636Yn2 = new C0636Yn(c0662Zn);
            c0636Yn2.b(this, 5);
            return c0636Yn2.a();
        }
    }
}
