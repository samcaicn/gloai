package WV;

import java.lang.reflect.InvocationHandler;
import org.chromium.android_webview.JsReplyProxy;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YR extends AbstractC2021ux implements JsReplyProxyBoundaryInterface {
    public JsReplyProxy a;

    @Override // WV.AbstractC2021ux
    public final AbstractC2099w9 a() {
        return this.a;
    }

    @Override // org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface
    public final void postMessage(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.JS_REPLY_POST_MESSAGE", null);
        try {
            GS.a(14);
            JsReplyProxy jsReplyProxy = this.a;
            MessagePayload messagePayload = new MessagePayload(str);
            if (jsReplyProxy.b != 0) {
                PostTask.d(7, new RunnableC0996ey(jsReplyProxy, messagePayload));
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface
    public final void postMessageWithPayload(InvocationHandler invocationHandler) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.JS_REPLY_POST_MESSAGE_WITH_PAYLOAD", null);
        try {
            GS.a(74);
            JsReplyProxy jsReplyProxy = this.a;
            MessagePayload a = C1926tS.a(invocationHandler);
            if (jsReplyProxy.b != 0) {
                PostTask.d(7, new RunnableC0996ey(jsReplyProxy, a));
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}
