package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BU extends AbstractC2214xy implements InterfaceC0172Gq {
    public static final BU c = new BU(2, 0);
    public static final BU d = new BU(2, 1);
    public static final BU e = new BU(2, 2);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BU(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // WV.InterfaceC0172Gq
    public final Object e(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                return obj;
            case 1:
                AU.a(obj);
                return null;
            default:
                return (FU) obj;
        }
    }
}
