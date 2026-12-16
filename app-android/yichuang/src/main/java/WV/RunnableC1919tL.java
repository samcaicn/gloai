package WV;

import android.graphics.Typeface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tL, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1919tL implements Runnable {
    public final /* synthetic */ C0875d3 a;
    public final /* synthetic */ Typeface b;

    public /* synthetic */ RunnableC1919tL(C0875d3 c0875d3, Typeface typeface) {
        this.a = c0875d3;
        this.b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
