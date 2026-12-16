package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0421Qg extends AbstractC0694aG {
    public final long[] j;

    public C0421Qg(C1053fq c1053fq, long[] jArr, C1597oI c1597oI) {
        super(c1053fq, c1597oI);
        this.j = jArr;
    }

    @Override // WV.AbstractC0694aG
    public final void m() {
        AbstractC0694aG.k("ContentRemovedTask.removeContent");
        C1533nI i = i();
        if (i == null) {
            return;
        }
        C1019fI a = C1019fI.a();
        C1533nI c1533nI = this.h.a;
        a.getClass();
        i.a.notifyViewsDisappeared(c1533nI.b, this.j);
    }
}
