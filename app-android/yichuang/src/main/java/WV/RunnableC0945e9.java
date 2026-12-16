package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwSettings;
import org.chromium.content.browser.GestureListenerManagerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.e9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0945e9 implements Runnable {
    public final /* synthetic */ AwSettings a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ RunnableC0945e9(AwSettings awSettings, boolean z, boolean z2) {
        this.a = awSettings;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AwSettings awSettings = this.a;
        boolean z = this.b;
        boolean z2 = this.c;
        synchronized (awSettings.j) {
            C2288z6 c2288z6 = awSettings.h;
            if (c2288z6 != null) {
                String str = AwContents.C0;
                AwContents awContents = (AwContents) c2288z6.a;
                if (!awContents.p(0)) {
                    GestureListenerManagerImpl c = GestureListenerManagerImpl.c(awContents.j);
                    long j = c.j;
                    if (j != 0) {
                        J.N.VJOZ(12, j, c, z);
                    }
                    long j2 = c.j;
                    if (j2 != 0) {
                        J.N.VJOZ(13, j2, c, z2);
                    }
                }
            }
        }
    }
}
