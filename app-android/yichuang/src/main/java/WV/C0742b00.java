package WV;

import android.webkit.SslErrorHandler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.b00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0742b00 extends SslErrorHandler {
    public final /* synthetic */ C1138h7 a;

    public C0742b00(C1138h7 c1138h7) {
        this.a = c1138h7;
    }

    @Override // android.webkit.SslErrorHandler
    public final void cancel() {
        this.a.a(Boolean.FALSE);
    }

    @Override // android.webkit.SslErrorHandler
    public final void proceed() {
        this.a.a(Boolean.TRUE);
    }
}
