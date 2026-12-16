package WV;

import java.util.concurrent.Executor;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class AS implements Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ AS(Executor executor, Runnable runnable, int i) {
        this.a = i;
        this.b = executor;
        this.c = runnable;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                this.b.execute(this.c);
                return;
            default:
                this.b.execute(this.c);
                return;
        }
    }
}
