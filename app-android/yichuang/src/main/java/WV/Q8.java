package WV;

import org.chromium.android_webview.safe_browsing.AwSafeBrowsingConfigHelper;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class Q8 implements Callback {
    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        boolean equals = Boolean.TRUE.equals((Boolean) obj);
        AwSafeBrowsingConfigHelper.a = true;
        AwSafeBrowsingConfigHelper.c = equals;
    }
}
