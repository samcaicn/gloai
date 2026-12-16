package WV;

import android.net.Uri;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class BP implements InterfaceC0876d4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ GP b;

    public /* synthetic */ BP(GP gp, int i) {
        this.a = i;
        this.b = gp;
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [WV.pz, java.lang.Object, com.google.common.util.concurrent.m] */
    @Override // WV.InterfaceC0876d4
    public final InterfaceFutureC1704pz call() {
        switch (this.a) {
            case 0:
                GP gp = this.b;
                return AbstractC0587Wq.c(AbstractC0587Wq.d(gp.b, VV.b(new CP(gp, 0)), gp.d));
            default:
                GP gp2 = this.b;
                try {
                    return AbstractC0587Wq.b(gp2.b((Uri) AbstractC0587Wq.a(gp2.b)));
                } catch (IOException e) {
                    gp2.f.getClass();
                    ?? obj = new Object();
                    obj.v(e);
                    return obj;
                }
        }
    }
}
