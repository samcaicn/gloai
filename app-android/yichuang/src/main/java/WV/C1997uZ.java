package WV;

import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.uZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1997uZ extends WebMessagePort {
    public static final /* synthetic */ int b = 0;
    public final MessagePort a;

    public C1997uZ(MessagePort messagePort) {
        this.a = messagePort;
    }

    @Override // android.webkit.WebMessagePort
    public final void close() {
        this.a.close();
    }

    @Override // android.webkit.WebMessagePort
    public final void postMessage(WebMessage webMessage) {
        MessagePort[] messagePortArr;
        MessagePayload messagePayload = new MessagePayload(webMessage.getData());
        WebMessagePort[] ports = webMessage.getPorts();
        if (ports == null) {
            messagePortArr = null;
        } else {
            MessagePort[] messagePortArr2 = new MessagePort[ports.length];
            for (int i = 0; i < ports.length; i++) {
                messagePortArr2[i] = ((C1997uZ) ports[i]).a;
            }
            messagePortArr = messagePortArr2;
        }
        this.a.e(messagePayload, messagePortArr);
    }

    @Override // android.webkit.WebMessagePort
    public final void setWebMessageCallback(WebMessagePort.WebMessageCallback webMessageCallback) {
        setWebMessageCallback(webMessageCallback, null);
    }

    @Override // android.webkit.WebMessagePort
    public final void setWebMessageCallback(WebMessagePort.WebMessageCallback webMessageCallback, Handler handler) {
        this.a.a(new C1933tZ(this, webMessageCallback), handler);
    }
}
