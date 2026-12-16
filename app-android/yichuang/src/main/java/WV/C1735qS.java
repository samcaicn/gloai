package WV;

import java.lang.reflect.InvocationHandler;
import org.chromium.base.TraceEvent;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1735qS implements WebMessageBoundaryInterface {
    public final MessagePayload a;
    public final MessagePort[] b;

    public C1735qS(MessagePayload messagePayload, MessagePort[] messagePortArr) {
        this.a = messagePayload;
        this.b = messagePortArr;
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public final String getData() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_MESSAGE_GET_DATA", null);
        try {
            GS.a(32);
            MessagePayload messagePayload = this.a;
            messagePayload.a(0);
            String str = messagePayload.b;
            if (i != null) {
                i.close();
            }
            return str;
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

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public final InvocationHandler getMessagePayload() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_MESSAGE_GET_MESSAGE_PAYLOAD", null);
        try {
            GS.a(64);
            C0157Gb c = AbstractC0183Hb.c(new C1926tS(this.a));
            if (i != null) {
                i.close();
            }
            return c;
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

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public final InvocationHandler[] getPorts() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_MESSAGE_GET_PORTS", null);
        try {
            GS.a(33);
            InvocationHandler[] a = C2054vS.a(this.b);
            if (i != null) {
                i.close();
            }
            return a;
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

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_ARRAY_BUFFER"};
    }
}
