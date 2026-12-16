package WV;

import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.u1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1963u1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC1963u1(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [WV.tR, WV.A1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [WV.F1, WV.tR] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                B1 b1 = (B1) this.b;
                HashMap hashMap = (HashMap) this.c;
                ?? abstractC1925tR = new AbstractC1925tR(16);
                abstractC1925tR.b = hashMap;
                b1.b.R(abstractC1925tR.c(b1.a, new PC(2, 2, b1.c)));
                return;
            default:
                B1 b12 = (B1) this.b;
                C1343kK c1343kK = (C1343kK) this.c;
                b12.getClass();
                ?? abstractC1925tR2 = new AbstractC1925tR(16);
                abstractC1925tR2.b = c1343kK;
                b12.b.R(abstractC1925tR2.c(b12.a, new PC(1, 6, b12.c)));
                return;
        }
    }
}
