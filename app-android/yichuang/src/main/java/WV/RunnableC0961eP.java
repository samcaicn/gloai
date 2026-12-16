package WV;

import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0961eP implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ AwContents.VisualStateCallback b;
    public final /* synthetic */ C1221iP c;

    public RunnableC0961eP(C1221iP c1221iP, long j, AwContents.VisualStateCallback visualStateCallback) {
        this.a = j;
        this.b = visualStateCallback;
        this.c = c1221iP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.a;
        this.c.f(this.b, j);
    }
}
