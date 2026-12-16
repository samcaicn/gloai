package org.chromium.android_webview;

import WV.AbstractC2163x9;
import WV.C1862sS;
import android.net.Uri;
import android.util.Log;
import org.chromium.android_webview.WebMessageListenerHolder;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WebMessageListenerHolder {
    public final C1862sS a;

    public WebMessageListenerHolder(C1862sS c1862sS) {
        this.a = c1862sS;
    }

    public final void onPostMessage(final MessagePayload messagePayload, final String str, final String str2, final boolean z, final MessagePort[] messagePortArr, final JsReplyProxy jsReplyProxy) {
        AbstractC2163x9.a(new Runnable() { // from class: WV.sZ
            /* JADX WARN: Type inference failed for: r1v5, types: [WV.YR, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                WebMessageListenerHolder webMessageListenerHolder = WebMessageListenerHolder.this;
                Uri.parse(str);
                Uri parse = Uri.parse(str2);
                C1862sS c1862sS = webMessageListenerHolder.a;
                String[] strArr = c1862sS.c;
                if (!AbstractC0183Hb.b("WEB_MESSAGE_LISTENER", strArr)) {
                    Log.e("cr_WebMsgLtrAdptr", "The AndroidX doesn't have feature: WEB_MESSAGE_LISTENER");
                    return;
                }
                MessagePayload messagePayload2 = messagePayload;
                int i = messagePayload2.a;
                if (i != 0 && (i != 1 || !AbstractC0183Hb.b("WEB_MESSAGE_ARRAY_BUFFER", strArr))) {
                    Log.e("cr_WebMsgLtrAdptr", "The AndroidX doesn't support payload type: ".concat(MessagePayload.b(messagePayload2.a)));
                    return;
                }
                C0157Gb c = AbstractC0183Hb.c(new C1735qS(messagePayload2, messagePortArr));
                ?? obj = new Object();
                obj.a = jsReplyProxy;
                C0157Gb c2 = AbstractC0183Hb.c(obj);
                c1862sS.b.onPostMessage(c1862sS.a, c, parse, z, c2);
            }
        });
    }
}
