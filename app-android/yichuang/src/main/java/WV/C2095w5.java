package WV;

import android.content.Context;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.w5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2095w5 {
    public final Context a;
    public final SR b;

    public C2095w5(Context context, SR sr) {
        this.a = context;
        this.b = sr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2095w5) {
            C2095w5 c2095w5 = (C2095w5) obj;
            if (this.a.equals(c2095w5.a)) {
                SR sr = c2095w5.b;
                SR sr2 = this.b;
                if (sr2 != null ? sr2.equals(sr) : sr == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.a.hashCode() ^ 1000003) * 1000003;
        SR sr = this.b;
        if (sr == null) {
            hashCode = 0;
        } else {
            hashCode = sr.hashCode();
        }
        return hashCode ^ hashCode2;
    }

    public final String toString() {
        return "FlagsContext{context=" + String.valueOf(this.a) + ", hermeticFileOverrides=" + String.valueOf(this.b) + "}";
    }
}
