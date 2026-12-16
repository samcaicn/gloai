package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class UV implements InterfaceC0940e4 {
    public final /* synthetic */ LV a;
    public final /* synthetic */ InterfaceC0940e4 b;

    public UV(LV lv, InterfaceC0940e4 interfaceC0940e4) {
        this.a = lv;
        this.b = interfaceC0940e4;
    }

    @Override // WV.InterfaceC0940e4
    public final InterfaceFutureC1704pz apply(Object obj) {
        LV lv = this.a;
        InterfaceC0940e4 interfaceC0940e4 = this.b;
        GU a = AbstractC1375kq.a();
        a.getClass();
        LV b = AbstractC1375kq.b(a, lv);
        try {
            InterfaceFutureC1704pz apply = interfaceC0940e4.apply(obj);
            if (apply != null) {
                return apply;
            }
            throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
        } finally {
        }
    }

    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
