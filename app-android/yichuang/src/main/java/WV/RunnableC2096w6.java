package WV;

import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.w6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2096w6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwContents b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC2096w6(AwContents awContents, Object obj, int i) {
        this.a = i;
        this.b = awContents;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.c;
        AwContents awContents = this.b;
        switch (this.a) {
            case 0:
                String str = AwContents.C0;
                if (!awContents.p(0)) {
                    J.N.VJO(1, awContents.b, (String[]) obj);
                    return;
                }
                return;
            default:
                String str2 = AwContents.C0;
                awContents.s((C0051Bz) obj);
                return;
        }
    }
}
