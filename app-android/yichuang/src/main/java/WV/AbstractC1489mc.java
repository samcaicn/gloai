package WV;

import android.webkit.ValueCallback;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1489mc {
    /* JADX WARN: Type inference failed for: r0v0, types: [WV.lc] */
    public static C1425lc a(final ValueCallback valueCallback) {
        if (valueCallback == null) {
            return null;
        }
        return new Callback() { // from class: WV.lc
            @Override // org.chromium.base.Callback
            public final void onResult(Object obj) {
                valueCallback.onReceiveValue(obj);
            }
        };
    }
}
