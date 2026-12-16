package WV;

import android.util.Log;
import java.lang.ref.WeakReference;
import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.t6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1904t6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC1904t6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                String str = AwContents.C0;
                AwContents awContents = (AwContents) ((WeakReference) obj).get();
                if (awContents != null) {
                    awContents.P = false;
                    awContents.d();
                    return;
                }
                return;
            default:
                Log.e("cr_AwContents", "The following exception was raised by scrollContainerViewTo:");
                throw ((Throwable) obj);
        }
    }
}
