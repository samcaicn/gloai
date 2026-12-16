package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class A5 {
    public final String a;
    public final RK b;

    public A5(String str, RK rk) {
        this.a = str;
        this.b = rk;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof A5) {
                A5 a5 = (A5) obj;
                String str = this.a;
                if (str == null) {
                    if (a5.a != null) {
                        return false;
                    }
                } else if (!str.equals(a5.a)) {
                    return false;
                }
                if (this.b.equals(a5.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.b.e ^ ((hashCode ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "StandardIntegrityTokenRequest{requestHash=" + this.a + ", verdictOptOut=" + String.valueOf(this.b) + "}";
    }
}
