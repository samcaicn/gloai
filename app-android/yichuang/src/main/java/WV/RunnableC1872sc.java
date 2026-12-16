package WV;

import android.graphics.Typeface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1872sc implements Runnable {
    public final /* synthetic */ C2122wW a;
    public final /* synthetic */ Typeface b;

    public RunnableC1872sc(C2122wW c2122wW, Typeface typeface) {
        this.a = c2122wW;
        this.b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0875d3 c0875d3 = this.a.a;
        if (c0875d3 != null) {
            c0875d3.b(this.b);
        }
    }
}
