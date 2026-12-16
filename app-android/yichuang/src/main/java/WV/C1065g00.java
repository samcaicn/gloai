package WV;

import android.webkit.HttpAuthHandler;
import org.chromium.android_webview.AwHttpAuthHandler;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.g00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1065g00 extends HttpAuthHandler {
    public AwHttpAuthHandler a;

    @Override // android.webkit.HttpAuthHandler
    public final void cancel() {
        AwHttpAuthHandler awHttpAuthHandler = this.a;
        awHttpAuthHandler.getClass();
        if (ThreadUtils.f()) {
            long j = awHttpAuthHandler.a;
            if (j != 0) {
                J.N.VJO(11, j, awHttpAuthHandler);
                awHttpAuthHandler.a = 0L;
                return;
            }
            return;
        }
        throw new IllegalStateException("Either proceed(), cancel, or isFirstAttempt() should be called on UI thread");
    }

    @Override // android.webkit.HttpAuthHandler
    public final void proceed(String str, String str2) {
        String str3;
        String str4;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        AwHttpAuthHandler awHttpAuthHandler = this.a;
        awHttpAuthHandler.getClass();
        if (ThreadUtils.f()) {
            long j = awHttpAuthHandler.a;
            if (j != 0) {
                J.N.VJOOO(1, j, awHttpAuthHandler, str3, str4);
                awHttpAuthHandler.a = 0L;
                return;
            }
            return;
        }
        throw new IllegalStateException("Either proceed(), cancel, or isFirstAttempt() should be called on UI thread");
    }

    @Override // android.webkit.HttpAuthHandler
    public final boolean useHttpAuthUsernamePassword() {
        AwHttpAuthHandler awHttpAuthHandler = this.a;
        awHttpAuthHandler.getClass();
        if (ThreadUtils.f()) {
            return awHttpAuthHandler.b;
        }
        throw new IllegalStateException("Either proceed(), cancel, or isFirstAttempt() should be called on UI thread");
    }
}
