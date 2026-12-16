package WV;

import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.u6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1968u6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwContents b;

    public /* synthetic */ RunnableC1968u6(AwContents awContents, int i) {
        this.a = i;
        this.b = awContents;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AwContents awContents = this.b;
        switch (this.a) {
            case 0:
                AwContents.a(awContents);
                return;
            case 1:
                String str = AwContents.C0;
                awContents.N();
                return;
            default:
                String str2 = AwContents.C0;
                awContents.k();
                return;
        }
    }
}
