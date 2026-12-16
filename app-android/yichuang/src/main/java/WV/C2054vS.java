package WV;

import android.os.Handler;
import java.lang.reflect.InvocationHandler;
import org.chromium.base.TraceEvent;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2054vS implements WebMessagePortBoundaryInterface {
    public final MessagePort a;

    public C2054vS(MessagePort messagePort) {
        this.a = messagePort;
    }

    public static InvocationHandler[] a(MessagePort[] messagePortArr) {
        if (messagePortArr == null) {
            return null;
        }
        int length = messagePortArr.length;
        C2054vS[] c2054vSArr = new C2054vS[length];
        for (int i = 0; i < messagePortArr.length; i++) {
            c2054vSArr[i] = new C2054vS(messagePortArr[i]);
        }
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[length];
        for (int i2 = 0; i2 < length; i2++) {
            invocationHandlerArr[i2] = AbstractC0183Hb.c(c2054vSArr[i2]);
        }
        return invocationHandlerArr;
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface
    public final void close() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_MESSAGE_PORT_CLOSE", null);
        try {
            GS.a(34);
            this.a.close();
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

    @Override // org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface
    public final void postMessage(InvocationHandler invocationHandler) {
        MessagePayload messagePayload;
        Object obj;
        MessagePort[] messagePortArr = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_MESSAGE_PORT_POST_MESSAGE", null);
        try {
            GS.a(35);
            WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) AbstractC0183Hb.a(WebMessageBoundaryInterface.class, invocationHandler);
            MessagePort messagePort = this.a;
            if (!AbstractC0183Hb.b("WEB_MESSAGE_ARRAY_BUFFER", webMessageBoundaryInterface.getSupportedFeatures()) || (messagePayload = C1926tS.a(webMessageBoundaryInterface.getMessagePayload())) == null) {
                messagePayload = new MessagePayload(webMessageBoundaryInterface.getData());
            }
            InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
            if (ports != null) {
                MessagePort[] messagePortArr2 = new MessagePort[ports.length];
                for (int i2 = 0; i2 < ports.length; i2++) {
                    InvocationHandler invocationHandler2 = ports[i2];
                    if (invocationHandler2 == null) {
                        obj = null;
                    } else {
                        obj = ((C0157Gb) invocationHandler2).a;
                    }
                    messagePortArr2[i2] = ((C2054vS) obj).a;
                }
                messagePortArr = messagePortArr2;
            }
            messagePort.e(messagePayload, messagePortArr);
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

    /* JADX WARN: Type inference failed for: r2v1, types: [WV.rS, java.lang.Object] */
    @Override // org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface
    public final void setWebMessageCallback(InvocationHandler invocationHandler) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_MESSAGE_PORT_SET_CALLBACK", null);
        try {
            GS.a(36);
            WebMessageCallbackBoundaryInterface webMessageCallbackBoundaryInterface = (WebMessageCallbackBoundaryInterface) AbstractC0183Hb.a(WebMessageCallbackBoundaryInterface.class, invocationHandler);
            ?? obj = new Object();
            obj.a = webMessageCallbackBoundaryInterface;
            this.a.a(new C1990uS(this, obj), null);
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

    /* JADX WARN: Type inference failed for: r1v2, types: [WV.rS, java.lang.Object] */
    @Override // org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface
    public final void setWebMessageCallback(InvocationHandler invocationHandler, Handler handler) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_MESSAGE_PORT_SET_CALLBACK_WITH_HANDLER", null);
        try {
            GS.a(37);
            WebMessageCallbackBoundaryInterface webMessageCallbackBoundaryInterface = (WebMessageCallbackBoundaryInterface) AbstractC0183Hb.a(WebMessageCallbackBoundaryInterface.class, invocationHandler);
            ?? obj = new Object();
            obj.a = webMessageCallbackBoundaryInterface;
            this.a.a(new C1990uS(this, obj), handler);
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
