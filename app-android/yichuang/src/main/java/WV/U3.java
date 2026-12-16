package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class U3 extends AbstractC0384Ov {
    public final /* synthetic */ int d;
    public final /* synthetic */ Y3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3(Y3 y3, int i) {
        super(y3.c);
        this.d = i;
        switch (i) {
            case 1:
                this.e = y3;
                super(y3.c);
                return;
            default:
                this.e = y3;
                return;
        }
    }

    @Override // WV.AbstractC0384Ov
    public final Object a(int i) {
        switch (this.d) {
            case 0:
                return this.e.e(i);
            default:
                return this.e.h(i);
        }
    }

    @Override // WV.AbstractC0384Ov
    public final void b(int i) {
        switch (this.d) {
            case 0:
                this.e.f(i);
                return;
            default:
                this.e.f(i);
                return;
        }
    }
}
