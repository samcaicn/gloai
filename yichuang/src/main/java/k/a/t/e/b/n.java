package k.a.t.e.b;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* compiled from: ObservableTake.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class n<T> extends k.a.t.e.b.a<T, T> {
    public final long b;

    /* compiled from: ObservableTake.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T> implements k.a.l<T>, k.a.q.b {
        public final k.a.l<? super T> a;
        public boolean b;
        public k.a.q.b c;
        public long d;

        public a(k.a.l<? super T> lVar, long j2) {
            this.a = lVar;
            this.d = j2;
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
            if (this.b) {
                return;
            }
            this.b = true;
            this.c.dispose();
            this.a.onComplete();
        }

        @Override // k.a.l
        public void onError(Throwable th) {
            if (this.b) {
                k.a.v.a.q(th);
                return;
            }
            this.b = true;
            this.c.dispose();
            this.a.onError(th);
        }

        @Override // k.a.l
        public void onNext(T t2) {
            if (this.b) {
                return;
            }
            long j2 = this.d;
            long j3 = j2 - 1;
            this.d = j3;
            if (j2 > 0) {
                boolean z = j3 == 0;
                this.a.onNext(t2);
                if (z) {
                    onComplete();
                }
            }
        }

        @Override // k.a.l
        public void onSubscribe(k.a.q.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                if (this.d == 0) {
                    this.b = true;
                    bVar.dispose();
                    EmptyDisposable.complete(this.a);
                    return;
                }
                this.a.onSubscribe(this);
            }
        }
    }

    public n(k.a.j<T> jVar, long j2) {
        super(jVar);
        this.b = j2;
    }

    @Override // k.a.g
    public void D(k.a.l<? super T> lVar) {
        this.a.a(new a(lVar, this.b));
    }
}
