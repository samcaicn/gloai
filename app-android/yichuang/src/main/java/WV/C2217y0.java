package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.y0, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2217y0 implements KC {
    public final /* synthetic */ C0 a;

    public /* synthetic */ C2217y0(C0 c0) {
        this.a = c0;
    }

    @Override // WV.KC
    public void b(CC cc, boolean z) {
        if (cc instanceof IR) {
            ((IR) cc).v.j().c(false);
        }
        KC kc = this.a.e;
        if (kc != null) {
            kc.b(cc, z);
        }
    }

    @Override // WV.KC
    public boolean c(CC cc) {
        C0 c0 = this.a;
        if (cc == c0.c) {
            return false;
        }
        ((IR) cc).w.getClass();
        c0.getClass();
        KC kc = c0.e;
        if (kc == null) {
            return false;
        }
        return kc.c(cc);
    }
}
