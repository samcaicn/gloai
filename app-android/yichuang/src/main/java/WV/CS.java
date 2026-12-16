package WV;

import android.webkit.ValueCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class CS implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ValueCallback b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ CS(ValueCallback valueCallback, Exception exc, int i) {
        this.a = i;
        this.b = valueCallback;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.onReceiveValue(this.c);
                return;
            default:
                this.b.onReceiveValue(this.c);
                return;
        }
    }
}
