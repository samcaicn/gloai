package WV;

import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0205Hx {
    public static final C0205Hx c = new C0205Hx(1, -1);
    public static final C0205Hx d = new C0205Hx(11, -1);
    public final int a;
    public final long b;

    public C0205Hx(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C0205Hx)) {
            C0205Hx c0205Hx = (C0205Hx) obj;
            if (this.a == c0205Hx.a && this.b == c0205Hx.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b));
    }
}
