package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TV implements InterfaceC0876d4 {
    public final /* synthetic */ LV a;
    public final /* synthetic */ InterfaceC0876d4 b;

    public TV(LV lv, InterfaceC0876d4 interfaceC0876d4) {
        this.a = lv;
        this.b = interfaceC0876d4;
    }

    @Override // WV.InterfaceC0876d4
    public final InterfaceFutureC1704pz call() {
        LV lv = this.a;
        InterfaceC0876d4 interfaceC0876d4 = this.b;
        GU a = AbstractC1375kq.a();
        a.getClass();
        LV b = AbstractC1375kq.b(a, lv);
        try {
            return interfaceC0876d4.call();
        } finally {
        }
    }

    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
