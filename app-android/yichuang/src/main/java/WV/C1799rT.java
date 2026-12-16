package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1799rT {
    public static final C1480mT b = new C1480mT(0);
    public static final C1799rT c = new C1799rT(new C1672pT());
    public final C1672pT a;

    public C1799rT(C1672pT c1672pT) {
        this.a = c1672pT;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1799rT) && ((C1799rT) obj).a.equals(this.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ~this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
