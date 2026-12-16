package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.content_public.browser.JavaScriptCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.z6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C2288z6 implements JavaScriptCallback {
    public final /* synthetic */ Object a;

    public /* synthetic */ C2288z6(Object obj) {
        this.a = obj;
    }

    @Override // org.chromium.content_public.browser.JavaScriptCallback
    public void a(String str) {
        String str2 = AwContents.C0;
        C1425lc c1425lc = (C1425lc) this.a;
        c1425lc.getClass();
        AbstractC2163x9.a(new RunnableC1361kc(c1425lc, str));
    }
}
