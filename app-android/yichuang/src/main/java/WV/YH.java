package WV;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YH implements ComponentCallbacks {
    public final /* synthetic */ ZH a;

    public YH(ZH zh) {
        this.a = zh;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.a.e();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
