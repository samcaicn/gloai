package WV;

import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0173Gr {
    public final String a;
    public final boolean b;

    public C0173Gr(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0173Gr) {
                C0173Gr c0173Gr = (C0173Gr) obj;
                if (AbstractC1147hG.a(this.a, c0173Gr.a) && AbstractC1147hG.a("com.google.android.gms", "com.google.android.gms") && AbstractC1147hG.a(null, null) && this.b == c0173Gr.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, "com.google.android.gms", null, 4225, Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String str = this.a;
        str.getClass();
        return str;
    }
}
