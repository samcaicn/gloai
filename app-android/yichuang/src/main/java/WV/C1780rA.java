package WV;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1780rA implements InterfaceC0154Fy {
    public static final Charset b = Charset.forName("UTF-8");
    public static final PH c = new PH(KH.a("com.google.android.gms.clearcut.public"), "gms:playlog:service:samplingrules_", "LogSamplingRulesV2__");
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static Boolean e = null;
    public static Long f = null;
    public final Context a;

    public C1780rA(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        if (applicationContext != null && OH.g == null) {
            synchronized (OH.f) {
                try {
                    if (OH.g == null) {
                        OH.c(applicationContext);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
