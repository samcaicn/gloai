package WV;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AC implements ComponentCallbacks2 {
    public final String a = "Android.MemoryPressureNotification.ChildService";

    public final void a(int i) {
        AbstractC1663pK.h(i, 9, this.a);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        a(8);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i != 5) {
            if (i != 10) {
                if (i != 15) {
                    if (i != 20) {
                        if (i != 40) {
                            if (i != 60) {
                                if (i != 80) {
                                    a(0);
                                    return;
                                } else {
                                    a(1);
                                    return;
                                }
                            }
                            a(2);
                            return;
                        }
                        a(3);
                        return;
                    }
                    a(4);
                    return;
                }
                a(5);
                return;
            }
            a(6);
            return;
        }
        a(7);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
