package WV;

import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YU implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ C0838cV b;

    public YU(C0838cV c0838cV, View view) {
        this.a = view;
        this.b = c0838cV;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0838cV c0838cV = this.b;
        c0838cV.b.onWindowFocusChanged(true);
        c0838cV.a.b(this.a);
        AbstractC0774bV.a.post(new XU(this));
    }
}
