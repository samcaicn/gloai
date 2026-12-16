package WV;

import android.webkit.ValueCallback;
import com.android.webview.chromium.C2345b;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2143wr implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2345b b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC2143wr(C2345b c2345b, Object obj, int i) {
        this.a = i;
        this.b = c2345b;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.b.a((String) this.c);
                return;
            case 1:
                C0944e8 c0944e8 = this.b.b;
                c0944e8.getClass();
                String c = C0944e8.c((String) this.c);
                if (c != null) {
                    c0944e8.a.edit().remove(c).apply();
                    return;
                }
                return;
            default:
                this.b.b.d(AbstractC1489mc.a((ValueCallback) this.c));
                return;
        }
    }
}
