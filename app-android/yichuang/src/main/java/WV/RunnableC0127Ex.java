package WV;

import android.os.Handler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ex, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0127Ex implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0179Gx b;

    public /* synthetic */ RunnableC0127Ex(C0179Gx c0179Gx, int i) {
        this.a = i;
        this.b = c0179Gx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a.getClass();
                return;
            default:
                C0205Hx c0205Hx = C0205Hx.c;
                C0179Gx c0179Gx = this.b;
                c0179Gx.getClass();
                Handler handler = AbstractC0153Fx.a;
                handler.post(new RunnableC0101Dx(c0179Gx.a, c0205Hx, false, handler, null));
                if (c0179Gx.c.get()) {
                    handler.post(new RunnableC0101Dx(c0179Gx.a, c0205Hx, true, handler, null));
                    handler.postDelayed(c0179Gx.b, 5000L);
                    return;
                }
                return;
        }
    }
}
