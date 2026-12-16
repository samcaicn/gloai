package WV;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1933tZ implements InterfaceC0756bD {
    public final /* synthetic */ WebMessagePort.WebMessageCallback a;
    public final /* synthetic */ C1997uZ b;

    public C1933tZ(C1997uZ c1997uZ, WebMessagePort.WebMessageCallback webMessageCallback) {
        this.a = webMessageCallback;
        this.b = c1997uZ;
    }

    @Override // WV.InterfaceC0756bD
    public final void a(MessagePayload messagePayload, MessagePort[] messagePortArr) {
        WebMessagePort[] webMessagePortArr;
        messagePayload.a(0);
        if (messagePortArr == null) {
            webMessagePortArr = null;
        } else {
            WebMessagePort[] webMessagePortArr2 = new WebMessagePort[messagePortArr.length];
            for (int i = 0; i < messagePortArr.length; i++) {
                webMessagePortArr2[i] = new C1997uZ(messagePortArr[i]);
            }
            webMessagePortArr = webMessagePortArr2;
        }
        WebMessage webMessage = new WebMessage(messagePayload.b, webMessagePortArr);
        this.a.onMessage(this.b, webMessage);
    }
}
