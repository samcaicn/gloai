package WV;

import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class R2 {
    public final int a;
    public final D2 b;
    public final InterfaceC2284z2 c;
    public final String d;

    public R2(D2 d2, InterfaceC2284z2 interfaceC2284z2, String str) {
        this.b = d2;
        this.c = interfaceC2284z2;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{d2, interfaceC2284z2, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof R2)) {
            return false;
        }
        R2 r2 = (R2) obj;
        if (!AbstractC1147hG.a(this.b, r2.b) || !AbstractC1147hG.a(this.c, r2.c) || !AbstractC1147hG.a(this.d, r2.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
