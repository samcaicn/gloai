package WV;

import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1091gP implements Runnable {
    public final /* synthetic */ MessagePayload a;
    public final /* synthetic */ String b;
    public final /* synthetic */ MessagePort[] c;
    public final /* synthetic */ C1221iP d;

    public RunnableC1091gP(C1221iP c1221iP, MessagePayload messagePayload, String str, MessagePort[] messagePortArr) {
        this.a = messagePayload;
        this.b = str;
        this.c = messagePortArr;
        this.d = c1221iP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.g(this.a, this.b, this.c);
    }
}
