package s.x.a;

import io.reactivex.exceptions.CompositeException;
import k.a.l;
import retrofit2.adapter.rxjava2.HttpException;
import s.r;

/* compiled from: BodyObservable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a<T> extends k.a.g<T> {
    public final k.a.g<r<T>> a;

    /* compiled from: BodyObservable.java */
    /* renamed from: s.x.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class C0060a<R> implements l<r<R>> {
        public final l<? super R> a;
        public boolean b;

        public C0060a(l<? super R> lVar) {
            this.a = lVar;
        }

        @Override // k.a.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(r<R> rVar) {
            if (rVar.d()) {
                this.a.onNext(rVar.a());
                return;
            }
            this.b = true;
            Throwable httpException = new HttpException(rVar);
            try {
                this.a.onError(httpException);
            } catch (Throwable th) {
                k.a.r.a.b(th);
                k.a.v.a.q(new CompositeException(new Throwable[]{httpException, th}));
            }
        }

        @Override // k.a.l
        public void onComplete() {
            if (this.b) {
                return;
            }
            this.a.onComplete();
        }

        @Override // k.a.l
        public void onError(Throwable th) {
            if (!this.b) {
                this.a.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            k.a.v.a.q(assertionError);
        }

        @Override // k.a.l
        public void onSubscribe(k.a.q.b bVar) {
            this.a.onSubscribe(bVar);
        }
    }

    public a(k.a.g<r<T>> gVar) {
        this.a = gVar;
    }

    @Override // k.a.g
    public void D(l<? super T> lVar) {
        this.a.a(new C0060a(lVar));
    }
}
