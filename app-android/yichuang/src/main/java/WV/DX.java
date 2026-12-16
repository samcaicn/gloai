package WV;

import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DX {
    public String a;
    public String b;
    public boolean c;

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == DX.class && (obj instanceof DX)) {
            DX dx = (DX) obj;
            if (this.c == dx.c && Objects.equals(this.a, dx.a) && this.b.equals(dx.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(1, null, this.a, this.b, Boolean.valueOf(this.c));
    }
}
