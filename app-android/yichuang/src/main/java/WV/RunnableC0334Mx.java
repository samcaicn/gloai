package WV;

import org.chromium.base.JavaHandlerThread;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Mx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0334Mx implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ JavaHandlerThread b;

    public RunnableC0334Mx(JavaHandlerThread javaHandlerThread, long j) {
        this.a = j;
        this.b = javaHandlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.quit();
        J.N.VJ(21, this.a);
    }
}
