package WV;

import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.d8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0880d8 {
    public RunnableC0815c8 a;
    public C1747qe b;

    public final void a(String str, boolean z, boolean z2) {
        C1747qe c1747qe;
        RunnableC0815c8 runnableC0815c8 = this.a;
        if (runnableC0815c8 != null && (c1747qe = this.b) != null) {
            runnableC0815c8.d = str;
            runnableC0815c8.b = z;
            runnableC0815c8.c = z2;
            c1747qe.a(2);
            this.b = null;
            this.a = null;
            return;
        }
        Log.w("cr_Geolocation", "Response for this geolocation request has been received. Ignoring subsequent responses");
    }
}
