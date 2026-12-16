package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1228iW extends AbstractRunnableC1125gx {
    public final InterfaceC0876d4 c;
    public final /* synthetic */ RunnableFutureC1291jW d;

    public C1228iW(RunnableFutureC1291jW runnableFutureC1291jW, InterfaceC0876d4 interfaceC0876d4) {
        this.d = runnableFutureC1291jW;
        this.c = interfaceC0876d4;
    }

    @Override // WV.AbstractRunnableC1125gx
    public final void a(Throwable th) {
        this.d.v(th);
    }

    @Override // WV.AbstractRunnableC1125gx
    public final void b(Object obj) {
        this.d.w((InterfaceFutureC1704pz) obj);
    }

    @Override // WV.AbstractRunnableC1125gx
    public final boolean d() {
        return this.d.isDone();
    }

    @Override // WV.AbstractRunnableC1125gx
    public final Object e() {
        return this.c.call();
    }

    @Override // WV.AbstractRunnableC1125gx
    public final String f() {
        return this.c.toString();
    }
}
