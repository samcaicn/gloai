package k.a.t.e.b;

import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: ObservableSkip.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class m<T> extends k.a.t.e.b.a<T, T> {
    public final long b;

    /* compiled from: ObservableSkip.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T> implements k.a.l<T>, k.a.q.b {
        public final k.a.l<? super T> a;
        public long b;
        public k.a.q.b c;

        public a(k.a.l<? super T> lVar, long j2) {
            this.a = lVar;
            this.b = j2;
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
            this.a.onError(th);
        }

        @Override // k.a.l
        public void onNext(T t2) {
            long j2 = this.b;
            if (j2 != 0) {
                this.b = j2 - 1;
            } else {
                this.a.onNext(t2);
            }
        }

        @Override // k.a.l
        public void onSubscribe(k.a.q.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }
    }

    public m(k.a.j<T> jVar, long j2) {
        super(jVar);
        this.b = j2;
    }

    @Override // k.a.g
    public void D(k.a.l<? super T> lVar) {
        this.a.a(new a(lVar, this.b));
    }
}
