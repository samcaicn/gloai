package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0832cP implements Runnable {
    public final /* synthetic */ C1221iP a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ C1862sS d;

    public /* synthetic */ RunnableC0832cP(C1221iP c1221iP, String str, String[] strArr, C1862sS c1862sS) {
        this.a = c1221iP;
        this.b = str;
        this.c = strArr;
        this.d = c1862sS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1862sS c1862sS = this.d;
        C1221iP c1221iP = this.a;
        boolean a = c1221iP.a();
        String str = this.b;
        String[] strArr = this.c;
        if (a) {
            c1221iP.a.a(new RunnableC0832cP(c1221iP, str, strArr, c1862sS));
        } else {
            c1221iP.c.c(str, strArr, c1862sS);
        }
    }
}
