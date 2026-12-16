package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0262Kc implements Runnable {
    public final /* synthetic */ C0313Mc a;
    public final /* synthetic */ EC b;
    public final /* synthetic */ CC c;
    public final /* synthetic */ C0288Lc d;

    public RunnableC0262Kc(C0288Lc c0288Lc, C0313Mc c0313Mc, EC ec, CC cc) {
        this.d = c0288Lc;
        this.a = c0313Mc;
        this.b = ec;
        this.c = cc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0313Mc c0313Mc = this.a;
        if (c0313Mc != null) {
            C0288Lc c0288Lc = this.d;
            c0288Lc.a.z = true;
            c0313Mc.b.c(false);
            c0288Lc.a.z = false;
        }
        EC ec = this.b;
        if (ec.isEnabled() && ec.hasSubMenu()) {
            this.c.p(ec, null, 4);
        }
    }
}
