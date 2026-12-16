package k.a.t.e.b;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* compiled from: ObservableError.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d<T> extends k.a.g<T> {
    public final Callable<? extends Throwable> a;

    public d(Callable<? extends Throwable> callable) {
        this.a = callable;
    }

    @Override // k.a.g
    public void D(k.a.l<? super T> lVar) {
        try {
            Throwable call = this.a.call();
            k.a.t.b.b.d(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = call;
        } catch (Throwable th) {
            th = th;
            k.a.r.a.b(th);
        }
        EmptyDisposable.error(th, lVar);
    }
}
