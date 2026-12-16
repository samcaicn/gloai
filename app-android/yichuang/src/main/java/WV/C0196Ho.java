package WV;

import java.util.List;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ho, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0196Ho {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0196Ho)) {
            return false;
        }
        C0196Ho c0196Ho = (C0196Ho) obj;
        if (Objects.equals(this.a, c0196Ho.a) && Objects.equals(this.b, c0196Ho.b) && Objects.equals(this.c, c0196Ho.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
