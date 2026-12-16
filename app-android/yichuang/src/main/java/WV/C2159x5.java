package WV;

import android.net.Uri;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.x5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2159x5 {
    public final Uri a;
    public final C1051fo b;
    public final LK c;

    public C2159x5(Uri uri, C1051fo c1051fo, LK lk) {
        this.a = uri;
        this.b = c1051fo;
        this.c = lk;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2159x5) {
            C2159x5 c2159x5 = (C2159x5) obj;
            if (this.a.equals(c2159x5.a) && this.b.equals(c2159x5.b) && this.c.equals(c2159x5.c)) {
                Object obj2 = C2307zP.a;
                if (obj2.equals(obj2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        C1051fo c1051fo = this.b;
        if (c1051fo.k()) {
            i = c1051fo.f();
        } else {
            if (c1051fo.a == 0) {
                c1051fo.a = c1051fo.f();
            }
            i = c1051fo.a;
        }
        return ((((((this.c.hashCode() ^ ((((hashCode ^ i) * 1000003) ^ 2040732332) * 1000003)) * 1000003) ^ C2307zP.a.hashCode()) * 1000003) ^ 1231) * 1000003) ^ 1237;
    }

    public final String toString() {
        return "ProtoDataStoreConfig{uri=" + String.valueOf(this.a) + ", schema=" + String.valueOf(this.b) + ", handler=" + String.valueOf(C0740b.a) + ", migrations=" + String.valueOf(this.c) + ", variantConfig=" + String.valueOf(C2307zP.a) + ", useGeneratedExtensionRegistry=true, enableTracing=false}";
    }
}
