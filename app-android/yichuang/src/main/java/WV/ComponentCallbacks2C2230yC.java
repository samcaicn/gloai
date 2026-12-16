package WV;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Build;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ComponentCallbacks2C2230yC implements ComponentCallbacks2 {
    public final /* synthetic */ C2294zC a;

    public ComponentCallbacks2C2230yC(C2294zC c2294zC) {
        this.a = c2294zC;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        PostTask.d(7, new RunnableC2102wC(2, this));
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        Integer a = C2294zC.a(i);
        if (a != null) {
            PostTask.d(7, new RunnableC2166xC(this, a, 1));
        }
        if (i == 40 && Build.VERSION.SDK_INT >= 34 && C0284Ky.i.e()) {
            J.N.V(10);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
