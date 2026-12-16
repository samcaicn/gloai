package WV;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XD implements Executor {
    public final /* synthetic */ Executor a;
    public final /* synthetic */ com.google.common.util.concurrent.p b;

    public XD(Executor executor, com.google.common.util.concurrent.p pVar) {
        this.a = executor;
        this.b = pVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.a.execute(runnable);
        } catch (RejectedExecutionException e) {
            this.b.v(e);
        }
    }
}
