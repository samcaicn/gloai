package WV;

import android.os.Trace;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.b7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0750b7 {
    public final WindowAndroid a;
    public final C1747qe b;
    public int c;

    public C0750b7(WindowAndroid windowAndroid) {
        AbstractC1410lN.a("WindowAndroidWrapper.constructor");
        try {
            this.a = windowAndroid;
            this.b = new C1747qe(this, new RunnableC0685a7(windowAndroid));
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }
}
