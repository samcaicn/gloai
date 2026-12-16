package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.m7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1458m7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1522n7 b;

    public /* synthetic */ RunnableC1458m7(C1522n7 c1522n7, int i) {
        this.a = i;
        this.b = c1522n7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                C1522n7 c1522n7 = this.b;
                if (!c1522n7.d) {
                    c1522n7.d = true;
                    C0160Ge c0160Ge = c1522n7.e.d;
                    c0160Ge.getClass();
                    String a = C0160Ge.a(c1522n7.c, c1522n7.b);
                    c0160Ge.a.remove(a);
                    c0160Ge.b.add(a);
                    c1522n7.a(null, null);
                    return;
                }
                throw new IllegalStateException("The callback was already called.");
            default:
                C1522n7 c1522n72 = this.b;
                if (!c1522n72.d) {
                    c1522n72.d = true;
                    c1522n72.a(null, null);
                    return;
                }
                throw new IllegalStateException("The callback was already called.");
        }
    }
}
