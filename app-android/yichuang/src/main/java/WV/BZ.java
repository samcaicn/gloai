package WV;

import android.net.Uri;
import android.view.MotionEvent;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BZ {
    public final List a;
    public final Uri b;
    public final MotionEvent c;

    public BZ(List list, Uri uri, MotionEvent motionEvent) {
        this.a = list;
        this.b = uri;
        this.c = motionEvent;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BZ) {
                BZ bz = (BZ) obj;
                if (AbstractC1190hx.a(this.a, bz.a) && AbstractC1190hx.a(this.b, bz.b) && AbstractC1190hx.a(this.c, bz.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        int hashCode2 = uri.hashCode() + hashCode;
        MotionEvent motionEvent = this.c;
        if (motionEvent != null) {
            hashCode2 = (hashCode2 * 31) + motionEvent.hashCode();
        }
        int hashCode3 = uri.hashCode() + (hashCode2 * 31);
        if (motionEvent != null) {
            return (hashCode3 * 31) + motionEvent.hashCode();
        }
        return hashCode3;
    }

    public final String toString() {
        return AbstractC1915tH.a("WebSourceRegistrationRequest { ", "WebSourceParams=[" + this.a + "], TopOriginUri=" + this.b + ", InputEvent=" + this.c + ", AppDestination=null, WebDestination=null, VerifiedDestination=null", " }");
    }
}
