package WV;

import org.chromium.base.MemoryPressureListener;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ed, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0975ed implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0911dd b;

    public /* synthetic */ RunnableC0975ed(C0911dd c0911dd, int i) {
        this.a = i;
        this.b = c0911dd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                C0911dd c0911dd = this.b;
                if (MemoryPressureListener.a == null) {
                    MemoryPressureListener.a = new C1403lG();
                }
                MemoryPressureListener.a.b(c0911dd);
                return;
            default:
                C1403lG c1403lG = MemoryPressureListener.a;
                if (c1403lG != null) {
                    c1403lG.c(this.b);
                    return;
                }
                return;
        }
    }
}
