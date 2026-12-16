package WV;

import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CallableC1026fP implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1221iP b;

    public /* synthetic */ CallableC1026fP(C1221iP c1221iP, int i) {
        this.a = i;
        this.b = c1221iP;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return this.b.b();
            default:
                return this.b.e();
        }
    }
}
