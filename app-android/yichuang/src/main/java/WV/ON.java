package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ON extends AbstractC0088Dk {
    public final String a;
    public final int b;

    public ON(int i, String str) {
        this.a = str;
        this.b = i;
    }

    @Override // WV.AbstractC0088Dk
    public final String d() {
        return this.a;
    }

    @Override // WV.AbstractC0088Dk
    public final boolean j() {
        int i = this.b;
        if (i != 2 && i != 0) {
            return false;
        }
        return true;
    }

    @Override // WV.AbstractC0088Dk
    public final boolean k() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }
}
