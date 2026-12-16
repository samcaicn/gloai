package WV;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.l4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1391l4 extends FutureTask {
    public final /* synthetic */ AbstractC1455m4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1391l4(AbstractC1455m4 abstractC1455m4, CallableC1200i4 callableC1200i4) {
        super(callableC1200i4);
        this.a = abstractC1455m4;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        AbstractC1455m4 abstractC1455m4 = this.a;
        try {
            Object obj = get();
            if (!abstractC1455m4.d.get()) {
                abstractC1455m4.h(obj);
            }
        } catch (InterruptedException e) {
            Log.w("cr_AsyncTask", e.toString());
        } catch (CancellationException unused) {
            if (!abstractC1455m4.d.get()) {
                abstractC1455m4.h(null);
            }
        } catch (ExecutionException e2) {
            throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        try {
            TraceEvent i = TraceEvent.i("AsyncTask.run: ".concat(this.a.a.a.getClass().getName()), null);
            try {
                super.run();
                if (i != null) {
                    i.close();
                }
            } catch (Throwable th) {
                if (i != null) {
                    try {
                        i.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } finally {
            Thread.interrupted();
        }
    }
}
