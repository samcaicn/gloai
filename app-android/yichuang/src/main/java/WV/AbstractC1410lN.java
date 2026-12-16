package WV;

import android.os.Trace;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1410lN implements AutoCloseable {
    public static void a(String str) {
        if (str.length() > 127) {
            str = AbstractC1960u.a(str.substring(0, 124), "...");
        }
        Trace.beginSection(str);
    }
}
