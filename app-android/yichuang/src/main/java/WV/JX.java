package WV;

import android.os.ParcelFileDescriptor;
import java.io.FileOutputStream;
import org.chromium.android_webview.services.AwVariationsSeedFetcher;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JX implements Runnable {
    public final ParcelFileDescriptor a;
    public final long b;
    public final /* synthetic */ KX c;

    public JX(KX kx, ParcelFileDescriptor parcelFileDescriptor, long j) {
        this.c = kx;
        this.a = parcelFileDescriptor;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ParcelFileDescriptor parcelFileDescriptor = this.a;
        KX kx = this.c;
        try {
            kx.getClass();
            boolean z = false;
            AwVariationsSeedFetcher.a(false);
            if (kx.b == null && !kx.c) {
                kx.b = UX.f(UX.e());
                if (kx.b == null) {
                    z = true;
                }
                kx.c = z;
            }
            EX ex = kx.b;
            if (ex != null && this.b < ex.c) {
                UX.b("Writing new seed to app's data directory");
                UX.i(new FileOutputStream(parcelFileDescriptor.getFileDescriptor()), kx.b);
            }
            UX.a(parcelFileDescriptor);
            kx.getClass();
        } catch (Throwable th) {
            UX.a(parcelFileDescriptor);
            kx.getClass();
            throw th;
        }
    }
}
