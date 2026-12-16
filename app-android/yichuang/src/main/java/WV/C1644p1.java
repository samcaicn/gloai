package WV;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.p1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1644p1 {
    public final Context a;

    public C1644p1(Context context) {
        boolean z;
        new ConcurrentHashMap();
        if (context != null) {
            z = true;
        } else {
            z = false;
        }
        HI.a(z, "Context cannot be null", new Object[0]);
        this.a = context.getApplicationContext();
    }
}
