package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MI extends ZG {
    public final Object a;

    public MI(Object obj) {
        this.a = obj;
    }

    @Override // WV.ZG
    public final Object a() {
        return this.a;
    }

    @Override // WV.ZG
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MI) {
            return this.a.equals(((MI) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return AbstractC1915tH.a("Optional.of(", String.valueOf(this.a), ")");
    }
}
