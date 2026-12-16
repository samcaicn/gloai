package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0204Hw implements InterfaceC0230Iw {
    public final Object a;

    public C0204Hw(InterfaceC1886sq interfaceC1886sq) {
        this.a = interfaceC1886sq;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, WV.sq] */
    @Override // WV.InterfaceC0230Iw
    public final void d(Throwable th) {
        this.a.g(th);
    }

    public final String toString() {
        return "InternalCompletionHandler.UserSupplied[" + this.a.getClass().getSimpleName() + '@' + AbstractC0242Ji.a(this) + ']';
    }
}
