package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0703aP implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1221iP b;
    public final /* synthetic */ String c;

    public /* synthetic */ RunnableC0703aP(C1221iP c1221iP, String str, int i) {
        this.a = i;
        this.b = c1221iP;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.i(this.c);
                return;
            default:
                this.b.h(this.c);
                return;
        }
    }
}
