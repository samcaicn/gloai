package k.a.t.e.b;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: ObservableOnErrorReturn.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class j<T> extends k.a.t.e.b.a<T, T> {
    public final k.a.s.e<? super Throwable, ? extends T> b;

    /* compiled from: ObservableOnErrorReturn.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T> implements k.a.l<T>, k.a.q.b {
        public final k.a.l<? super T> a;
        public final k.a.s.e<? super Throwable, ? extends T> b;
        public k.a.q.b c;

        public a(k.a.l<? super T> lVar, k.a.s.e<? super Throwable, ? extends T> eVar) {
            this.a = lVar;
            this.b = eVar;
        }

        @Override // k.a.q.b
        public void dispose() {
            this.c.dispose();
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // k.a.l
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // k.a.l
        public void onError(Throwable th) {
            try {
                T apply = this.b.apply(th);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.a.onError(nullPointerException);
                } else {
                    this.a.onNext(apply);
                    this.a.onComplete();
                }
            } catch (Throwable th2) {
                k.a.r.a.b(th2);
                this.a.onError(new CompositeException(new Throwable[]{th, th2}));
            }
        }

        @Override // k.a.l
        public void onNext(T t2) {
            this.a.onNext(t2);
        }

        @Override // k.a.l
        public void onSubscribe(k.a.q.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }
    }

    public j(k.a.j<T> jVar, k.a.s.e<? super Throwable, ? extends T> eVar) {
        super(jVar);
        this.b = eVar;
    }

    @Override // k.a.g
    public void D(k.a.l<? super T> lVar) {
        this.a.a(new a(lVar, this.b));
    }
}
