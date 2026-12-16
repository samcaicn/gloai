package WV;

import android.content.res.Resources;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sL, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1855sL {
    public final Resources a;
    public final Resources.Theme b;

    public C1855sL(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1855sL.class == obj.getClass()) {
            C1855sL c1855sL = (C1855sL) obj;
            if (this.a.equals(c1855sL.a) && Objects.equals(this.b, c1855sL.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
