package WV;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import org.chromium.android_webview.AwBrowserProcess;
import org.chromium.base.PathUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.h6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1137h6 implements Runnable {
    public final /* synthetic */ boolean a;

    public /* synthetic */ RunnableC1137h6(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = AwBrowserProcess.a;
        try {
            Context context = AbstractC0721ah.a;
            C0267Kh c0267Kh = new C0267Kh(new File(PathUtils.b(2)));
            HashMap f = c0267Kh.f();
            File[] g = c0267Kh.g(C0267Kh.c);
            if (g.length != 0) {
                if (!this.a) {
                    AwBrowserProcess.a(g);
                    return;
                }
                Intent intent = new Intent();
                intent.setClassName(AwBrowserProcess.b(), "org.chromium.android_webview.services.CrashReceiverService");
                if (!BO.a(context, intent, new ServiceConnectionC1457m6(g, f, context))) {
                    Log.w("cr_AwBrowserProcess", "Could not bind to Minidump-copying Service ".concat(String.valueOf(intent)));
                }
            }
        } catch (RuntimeException e) {
            Log.e("cr_AwBrowserProcess", "Exception during minidump uploading process!", e);
        }
    }
}
