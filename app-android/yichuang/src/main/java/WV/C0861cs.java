package WV;

import com.google.android.gms.common.Feature;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0861cs {
    public final R2 a;
    public final Feature b;

    public C0861cs(R2 r2, Feature feature) {
        this.a = r2;
        this.b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C0861cs)) {
            C0861cs c0861cs = (C0861cs) obj;
            if (AbstractC1147hG.a(this.a, c0861cs.a) && AbstractC1147hG.a(this.b, c0861cs.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        C1017fG c1017fG = new C1017fG(this);
        c1017fG.a(this.a, "key");
        c1017fG.a(this.b, "feature");
        return c1017fG.toString();
    }
}
