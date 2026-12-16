package WV;

import android.content.Context;
import org.chromium.content.browser.BrowserStartupControllerImpl;
import org.chromium.content.browser.TracingControllerAndroidImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0338Nb {
    public final /* synthetic */ RunnableC0364Ob a;

    public C0338Nb(RunnableC0364Ob runnableC0364Ob) {
        this.a = runnableC0364Ob;
    }

    public final void a() {
        Context context = AbstractC0721ah.a;
        RunnableC0364Ob runnableC0364Ob = this.a;
        TracingControllerAndroidImpl tracingControllerAndroidImpl = new TracingControllerAndroidImpl(context);
        BrowserStartupControllerImpl browserStartupControllerImpl = runnableC0364Ob.a;
        browserStartupControllerImpl.h = tracingControllerAndroidImpl;
        TracingControllerAndroidImpl tracingControllerAndroidImpl2 = browserStartupControllerImpl.h;
        context.registerReceiver(tracingControllerAndroidImpl2.b, tracingControllerAndroidImpl2.c, null, null, 2);
    }
}
