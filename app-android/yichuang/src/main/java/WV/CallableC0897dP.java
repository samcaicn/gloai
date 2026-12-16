package WV;

import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class CallableC0897dP implements Callable {
    public final /* synthetic */ C1221iP a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ CallableC0897dP(C1221iP c1221iP, String str, String[] strArr) {
        this.a = c1221iP;
        this.b = str;
        this.c = strArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1221iP c1221iP = this.a;
        boolean a = c1221iP.a();
        String str = this.b;
        String[] strArr = this.c;
        if (a) {
            return (C1602oN) c1221iP.a.d(new CallableC0897dP(c1221iP, str, strArr));
        }
        return c1221iP.c.b(str, strArr);
    }
}
