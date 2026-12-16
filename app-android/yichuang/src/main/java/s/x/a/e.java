package s.x.a;

import io.reactivex.exceptions.CompositeException;
import k.a.l;
import s.r;

/* compiled from: ResultObservable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e<T> extends k.a.g<d<T>> {
    public final k.a.g<r<T>> a;

    /* compiled from: ResultObservable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a<R> implements l<r<R>> {
        public final l<? super d<R>> a;

        public a(l<? super d<R>> lVar) {
            this.a = lVar;
        }

        @Override // k.a.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(r<R> rVar) {
            this.a.onNext(d.b(rVar));
        }

        @Override // k.a.l
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // k.a.l
        public void onError(Throwable th) {
            try {
                this.a.onNext(d.a(th));
                this.a.onComplete();
            } catch (Throwable th2) {
                try {
                    this.a.onError(th2);
                } catch (Throwable th3) {
                    k.a.r.a.b(th3);
                    k.a.v.a.q(new CompositeException(new Throwable[]{th2, th3}));
                }
            }
        }

        @Override // k.a.l
        public void onSubscribe(k.a.q.b bVar) {
            this.a.onSubscribe(bVar);
        }
    }

    public e(k.a.g<r<T>> gVar) {
        this.a = gVar;
    }

    @Override // k.a.g
    public void D(l<? super d<T>> lVar) {
        this.a.a(new a(lVar));
    }
}
