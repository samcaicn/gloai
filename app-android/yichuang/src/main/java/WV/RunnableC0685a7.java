package WV;

import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.a7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0685a7 implements Runnable {
    public final WindowAndroid a;

    public RunnableC0685a7(WindowAndroid windowAndroid) {
        this.a = windowAndroid;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.destroy();
    }
}
