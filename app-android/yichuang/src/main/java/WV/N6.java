package WV;

import android.content.Context;
import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class N6 implements Runnable {
    public final long a;
    public final C0750b7 b;

    public N6(long j, C0750b7 c0750b7) {
        this.a = j;
        this.b = c0750b7;
        c0750b7.c++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        J.N.VJ(3, this.a);
        C0750b7 c0750b7 = this.b;
        int i = c0750b7.c - 1;
        c0750b7.c = i;
        if (i == 0) {
            Context context = (Context) c0750b7.a.d.get();
            if (context == null || AwContents.I0.get(context) == c0750b7) {
                c0750b7.b.a(2);
                if (context != null) {
                    AwContents.I0.remove(context);
                }
            }
        }
    }
}
