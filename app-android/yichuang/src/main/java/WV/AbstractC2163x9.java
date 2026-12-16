package WV;

import android.os.Handler;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.x9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2163x9 {
    public static void a(Runnable runnable) {
        new Handler().post(runnable);
    }

    public static void b(Runnable runnable) {
        ThreadUtils.b().post(runnable);
    }
}
