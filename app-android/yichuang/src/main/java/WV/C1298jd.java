package WV;

import android.content.Context;
import android.content.Intent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1298jd {
    public final /* synthetic */ Context a;
    public final /* synthetic */ C1809rd b;

    public C1298jd(C1809rd c1809rd, Context context) {
        this.a = context;
        this.b = c1809rd;
    }

    public final ServiceConnectionC0418Qd a(Intent intent, int i, C1426ld c1426ld, String str) {
        C1809rd c1809rd = this.b;
        return new ServiceConnectionC0418Qd(this.a, intent, i, c1809rd.b, c1809rd.c, c1426ld, str);
    }
}
