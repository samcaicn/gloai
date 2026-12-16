package k.a.u;

import io.reactivex.internal.operators.observable.ObservableRefCount;
import k.a.g;
import k.a.q.b;
import k.a.s.d;

/* compiled from: ConnectableObservable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class a<T> extends g<T> {
    public abstract void K(d<? super b> dVar);

    public g<T> L() {
        return k.a.v.a.m(new ObservableRefCount(this));
    }
}
