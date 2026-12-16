package WV;

import android.app.Activity;
import org.chromium.content.browser.ScreenOrientationProviderImpl;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1538nN implements P00 {
    public final ScreenOrientationProviderImpl a;
    public final Q00 b;
    public final boolean c;
    public final byte d;
    public boolean e;

    public C1538nN(ScreenOrientationProviderImpl screenOrientationProviderImpl, Q00 q00, boolean z, byte b) {
        this.a = screenOrientationProviderImpl;
        this.b = q00;
        this.c = z;
        this.d = b;
        q00.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.P00
    public final void l(WindowAndroid windowAndroid) {
        int b;
        if (windowAndroid == null) {
            return;
        }
        boolean z = this.c;
        ScreenOrientationProviderImpl screenOrientationProviderImpl = this.a;
        if (z) {
            screenOrientationProviderImpl.getClass();
            Activity activity = (Activity) windowAndroid.a().get();
            if (activity != null && (b = ScreenOrientationProviderImpl.b(this.d, windowAndroid, activity)) != -1) {
                screenOrientationProviderImpl.c(activity, true, b);
            }
        } else {
            screenOrientationProviderImpl.d(windowAndroid);
        }
        this.b.a.c(this);
        this.e = true;
    }
}
