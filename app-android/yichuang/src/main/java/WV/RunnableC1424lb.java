package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1424lb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1680pb b;

    public /* synthetic */ RunnableC1424lb(C1680pb c1680pb, int i) {
        this.a = i;
        this.b = c1680pb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C1680pb c1680pb = this.b;
        switch (i) {
            case 0:
                AbstractC0721ah.a.unregisterReceiver(c1680pb.c);
                c1680pb.e = false;
                return;
            default:
                if (AbstractC0721ah.c(AbstractC0721ah.a, c1680pb.c, c1680pb.b) != null) {
                    c1680pb.e = true;
                    return;
                }
                return;
        }
    }
}
