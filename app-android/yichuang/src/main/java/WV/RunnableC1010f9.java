package WV;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.chromium.android_webview.AwSettings;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.f9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1010f9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwSettings b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;

    public /* synthetic */ RunnableC1010f9(AwSettings awSettings, Object obj, Serializable serializable, int i) {
        this.a = i;
        this.b = awSettings;
        this.c = obj;
        this.d = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.getClass();
                AwSettings.b((WebContents) this.c, ((Boolean) this.d).booleanValue());
                return;
            default:
                AwSettings awSettings = this.b;
                awSettings.a();
                ((HashSet) this.d).addAll(Arrays.asList((String[]) J.N.OJO(4, awSettings.x0, (String[]) ((Set) this.c).toArray(new String[0]))));
                return;
        }
    }
}
