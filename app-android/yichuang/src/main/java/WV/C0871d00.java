package WV;

import android.net.Uri;
import android.webkit.ValueCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.d00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0871d00 implements ValueCallback {
    public boolean a;
    public final /* synthetic */ J9 b;

    public C0871d00(J9 j9) {
        this.b = j9;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String[] strArr;
        Uri uri = (Uri) obj;
        if (!this.a) {
            this.a = true;
            if (uri == null) {
                strArr = null;
            } else {
                strArr = new String[]{uri.toString()};
            }
            this.b.a(strArr);
            return;
        }
        throw new IllegalStateException("showFileChooser result was already called");
    }
}
