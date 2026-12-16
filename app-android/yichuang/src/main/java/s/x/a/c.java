package s.x.a;

import io.reactivex.exceptions.CompositeException;
import k.a.l;
import s.r;

/* compiled from: CallExecuteObservable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c<T> extends k.a.g<r<T>> {
    public final s.d<T> a;

    /* compiled from: CallExecuteObservable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a implements k.a.q.b {
        public final s.d<?> a;
        public volatile boolean b;

        public a(s.d<?> dVar) {
            this.a = dVar;
        }

        @Override // k.a.q.b
        public void dispose() {
            this.b = true;
            this.a.cancel();
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.b;
        }
    }

    public c(s.d<T> dVar) {
        this.a = dVar;
    }

    @Override // k.a.g
    public void D(l<? super r<T>> lVar) {
        boolean z;
        s.d<T> clone = this.a.clone();
        a aVar = new a(clone);
        lVar.onSubscribe(aVar);
        try {
            r<T> execute = clone.execute();
            if (!aVar.isDisposed()) {
                lVar.onNext(execute);
            }
            if (aVar.isDisposed()) {
                return;
            }
            try {
                lVar.onComplete();
            } catch (Throwable th) {
                th = th;
                z = true;
                k.a.r.a.b(th);
                if (z) {
                    k.a.v.a.q(th);
                    return;
                }
                if (aVar.isDisposed()) {
                    return;
                }
                try {
                    lVar.onError(th);
                } catch (Throwable th2) {
                    k.a.r.a.b(th2);
                    k.a.v.a.q(new CompositeException(new Throwable[]{th, th2}));
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }
}
