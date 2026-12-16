package k.a.t.e.b;

import io.reactivex.internal.operators.observable.ObservableScalarXMap;

/* compiled from: ObservableJust.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class h<T> extends k.a.g<T> implements k.a.t.c.c<T> {
    public final T a;

    public h(T t2) {
        this.a = t2;
    }

    @Override // k.a.g
    public void D(k.a.l<? super T> lVar) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(lVar, this.a);
        lVar.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    @Override // k.a.t.c.c, java.util.concurrent.Callable
    public T call() {
        return this.a;
    }
}
