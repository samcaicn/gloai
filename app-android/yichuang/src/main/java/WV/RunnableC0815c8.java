package WV;

import java.lang.ref.WeakReference;
import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.c8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0815c8 implements Runnable {
    public WeakReference a;
    public boolean b;
    public boolean c;
    public String d;

    @Override // java.lang.Runnable
    public final void run() {
        AwContents awContents = (AwContents) this.a.get();
        if (awContents != null) {
            if (this.c) {
                if (this.b) {
                    awContents.c.b().a(this.d);
                } else {
                    C0944e8 b = awContents.c.b();
                    String str = this.d;
                    b.getClass();
                    String c = C0944e8.c(str);
                    if (c != null) {
                        b.a.edit().putBoolean(c, false).apply();
                    }
                }
            }
            boolean z = this.b;
            String str2 = this.d;
            if (awContents.p(0)) {
                return;
            }
            J.N.VJOZ(0, awContents.b, str2, z);
        }
    }
}
