package WV;

import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hQ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1157hQ {
    public final ArrayList a;
    public final MotionEvent b;

    public C1157hQ(ArrayList arrayList, MotionEvent motionEvent) {
        this.a = arrayList;
        this.b = motionEvent;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1157hQ) {
                C1157hQ c1157hQ = (C1157hQ) obj;
                if (this.a.equals(c1157hQ.a) && AbstractC1190hx.a(this.b, c1157hQ.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode();
        MotionEvent motionEvent = this.b;
        if (motionEvent != null) {
            return motionEvent.hashCode() + (hashCode * 31);
        }
        return hashCode;
    }

    public final String toString() {
        return AbstractC1915tH.a("AppSourcesRegistrationRequest { ", "RegistrationUris=[" + this.a + "], InputEvent=" + this.b, " }");
    }
}
