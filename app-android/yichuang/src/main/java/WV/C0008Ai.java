package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ai, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0008Ai {
    public final int a;
    public final int b;

    public C0008Ai(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || C0008Ai.class != obj.getClass()) {
            return false;
        }
        C0008Ai c0008Ai = (C0008Ai) obj;
        if (this.b == c0008Ai.b && this.a == c0008Ai.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.b + 31) * 31) + this.a;
    }
}
