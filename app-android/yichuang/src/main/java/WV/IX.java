package WV;

import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IX implements Runnable {
    public final EX a;
    public final RunnableC2291z9 b;
    public final /* synthetic */ KX c;

    public IX(KX kx, EX ex, RunnableC2291z9 runnableC2291z9) {
        this.c = kx;
        this.a = ex;
        this.b = runnableC2291z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File d;
        KX kx = this.c;
        RunnableC2291z9 runnableC2291z9 = this.b;
        try {
            kx.b = this.a;
            d = UX.d();
            if (!UX.i(new FileOutputStream(d), kx.b)) {
                Log.e("cr_VariationsSeedHolder", "Failed to write seed file " + String.valueOf(d) + " for update");
                return;
            }
            UX.g();
            kx.c = false;
            HX hx = kx.d;
            while (true) {
                Runnable runnable = (Runnable) hx.a.poll();
                if (runnable != null) {
                    runnable.run();
                } else {
                    return;
                }
            }
        } catch (FileNotFoundException unused) {
            Log.e("cr_VariationsSeedHolder", "Failed to open seed file " + String.valueOf(d) + " for update");
        } finally {
            runnableC2291z9.run();
        }
    }
}
