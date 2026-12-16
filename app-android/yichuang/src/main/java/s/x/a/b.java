package s.x.a;

import io.reactivex.exceptions.CompositeException;
import k.a.l;
import s.r;

/* compiled from: CallEnqueueObservable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b<T> extends k.a.g<r<T>> {
    public final s.d<T> a;

    /* compiled from: CallEnqueueObservable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T> implements k.a.q.b, s.f<T> {
        public final s.d<?> a;
        public final l<? super r<T>> b;
        public volatile boolean c;
        public boolean d = false;

        public a(s.d<?> dVar, l<? super r<T>> lVar) {
            this.a = dVar;
            this.b = lVar;
        }

        @Override // s.f
        public void a(s.d<T> dVar, Throwable th) {
            if (dVar.T()) {
                return;
            }
            try {
                this.b.onError(th);
            } catch (Throwable th2) {
                k.a.r.a.b(th2);
                k.a.v.a.q(new CompositeException(new Throwable[]{th, th2}));
            }
        }

        @Override // s.f
        public void b(s.d<T> dVar, r<T> rVar) {
            if (this.c) {
                return;
            }
            try {
                this.b.onNext(rVar);
                if (this.c) {
                    return;
                }
                this.d = true;
                this.b.onComplete();
            } catch (Throwable th) {
                if (this.d) {
                    k.a.v.a.q(th);
                    return;
                }
                if (this.c) {
                    return;
                }
                try {
                    this.b.onError(th);
                } catch (Throwable th2) {
                    k.a.r.a.b(th2);
                    k.a.v.a.q(new CompositeException(new Throwable[]{th, th2}));
                }
            }
        }

        @Override // k.a.q.b
        public void dispose() {
            this.c = true;
            this.a.cancel();
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.c;
        }
    }

    public b(s.d<T> dVar) {
        this.a = dVar;
    }

    @Override // k.a.g
    public void D(l<? super r<T>> lVar) {
        s.d<T> clone = this.a.clone();
        a aVar = new a(clone, lVar);
        lVar.onSubscribe(aVar);
        clone.a(aVar);
    }
}
