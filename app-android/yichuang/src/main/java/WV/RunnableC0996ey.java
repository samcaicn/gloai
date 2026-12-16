package WV;

import org.chromium.android_webview.JsReplyProxy;
import org.chromium.content_public.browser.MessagePayload;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ey, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0996ey implements Runnable {
    public final /* synthetic */ JsReplyProxy a;
    public final /* synthetic */ MessagePayload b;

    public /* synthetic */ RunnableC0996ey(JsReplyProxy jsReplyProxy, MessagePayload messagePayload) {
        this.a = jsReplyProxy;
        this.b = messagePayload;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.a.b;
        if (j == 0) {
            return;
        }
        J.N.VJO(30, j, this.b);
    }
}
