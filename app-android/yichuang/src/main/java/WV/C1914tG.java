package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1914tG implements InterfaceC2256yc {
    public final C0015Ap a;
    public final /* synthetic */ C2042vG b;

    public C1914tG(C2042vG c2042vG, C0015Ap c0015Ap) {
        this.b = c2042vG;
        this.a = c0015Ap;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [WV.Qq, WV.qq] */
    @Override // WV.InterfaceC2256yc
    public final void cancel() {
        C2042vG c2042vG = this.b;
        R3 r3 = c2042vG.b;
        C0015Ap c0015Ap = this.a;
        r3.remove(c0015Ap);
        if (AbstractC1190hx.a(c2042vG.c, c0015Ap)) {
            c0015Ap.a();
            c2042vG.c = null;
        }
        c0015Ap.b.remove(this);
        ?? r4 = c0015Ap.c;
        if (r4 != 0) {
            r4.a();
        }
        c0015Ap.c = null;
    }
}
