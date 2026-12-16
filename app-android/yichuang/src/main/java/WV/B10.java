package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class B10 implements InterfaceC0940e4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ B10(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // WV.InterfaceC0940e4
    public final InterfaceFutureC1704pz apply(Object obj) {
        switch (this.a) {
            case 0:
                return ((C1917tJ) this.b).f.a();
            case 1:
                return ((C1917tJ) this.b).c.a();
            default:
                return AbstractC0587Wq.b(((C1181ho) this.b).apply(obj));
        }
    }
}
