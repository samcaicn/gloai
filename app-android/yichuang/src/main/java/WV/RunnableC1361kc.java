package WV;

import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1361kc implements Runnable {
    public final /* synthetic */ Callback a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC1361kc(Callback callback, Object obj) {
        this.a = callback;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
