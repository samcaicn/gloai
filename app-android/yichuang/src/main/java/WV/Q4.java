package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class Q4 implements M4, InterfaceC1957tx {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Q4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // WV.InterfaceC1957tx
    public void a(boolean z) {
        switch (this.a) {
            case 1:
                ((Q4) this.b).b(z);
                return;
            default:
                ((C0748b5) this.b).b(z);
                return;
        }
    }

    @Override // WV.M4
    public void b(boolean z) {
        AbstractC1663pK.c("WebAuthentication.IsUVPlatformAuthenticatorAvailable2", z);
        ((M4) this.b).b(z);
    }
}
