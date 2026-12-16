package WV;

import android.text.TextUtils;
import java.util.UUID;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class B5 {
    public final LK a;
    public final LK b;
    public final UUID c;

    public B5(LK lk, LK lk2, UUID uuid) {
        this.a = lk;
        this.b = lk2;
        this.c = uuid;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof B5) {
                B5 b5 = (B5) obj;
                if (this.a.equals(b5.a) && this.b.equals(b5.b) && this.c.equals(b5.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        return TextUtils.join(" -> ", this.a);
    }
}
