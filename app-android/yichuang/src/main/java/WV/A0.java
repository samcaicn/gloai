package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class A0 extends AbstractViewOnTouchListenerC0637Yo {
    public final /* synthetic */ B0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(B0 b0, B0 b02) {
        super(b02);
        this.j = b0;
    }

    @Override // WV.AbstractViewOnTouchListenerC0637Yo
    public final FC b() {
        C2153x0 c2153x0 = this.j.d.p;
        if (c2153x0 == null) {
            return null;
        }
        return c2153x0.a();
    }

    @Override // WV.AbstractViewOnTouchListenerC0637Yo
    public final boolean c() {
        this.j.d.h();
        return true;
    }

    @Override // WV.AbstractViewOnTouchListenerC0637Yo
    public final boolean d() {
        C0 c0 = this.j.d;
        if (c0.r != null) {
            return false;
        }
        c0.f();
        return true;
    }
}
