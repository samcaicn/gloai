package WV;

import java.util.HashMap;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.StartupJavascriptInfo;
import org.chromium.android_webview.WebMessageListenerInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Z6 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final WebMessageListenerInfo[] h;
    public final StartupJavascriptInfo[] i;

    public Z6(AwContents awContents) {
        this.a = awContents.G;
        this.b = awContents.E;
        this.c = awContents.F;
        this.d = awContents.D;
        this.e = awContents.a0;
        this.f = awContents.b0;
        HashMap hashMap = new HashMap();
        this.g = hashMap;
        if (awContents.j != null) {
            hashMap.putAll(awContents.n().b);
        }
        this.h = (WebMessageListenerInfo[]) J.N.OJO(2, awContents.b, WebMessageListenerInfo.class);
        this.i = (StartupJavascriptInfo[]) J.N.OJO(1, awContents.b, StartupJavascriptInfo.class);
    }
}
