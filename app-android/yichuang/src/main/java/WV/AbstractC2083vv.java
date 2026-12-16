package WV;

import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2083vv {
    public static void a() {
        if (ThreadUtils.f()) {
        } else {
            throw new AssertionError("Should be on UI thread.");
        }
    }
}
