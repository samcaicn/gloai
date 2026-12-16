package k.a.t.d;

import io.reactivex.internal.disposables.DisposableHelper;
import k.a.l;
import k.a.q.b;

/* compiled from: BasicFuseableObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class a<T, R> implements l<T>, k.a.t.c.a<R> {
    public final l<? super R> a;
    public b b;
    public k.a.t.c.a<T> c;
    public boolean d;
    public int e;

    public a(l<? super R> lVar) {
        this.a = lVar;
    }

    public void a() {
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable th) {
        k.a.r.a.b(th);
        this.b.dispose();
        onError(th);
    }

    @Override // k.a.t.c.e
    public void clear() {
        this.c.clear();
    }

    public final int d(int i2) {
        k.a.t.c.a<T> aVar = this.c;
        if (aVar == null || (i2 & 4) != 0) {
            return 0;
        }
        int requestFusion = aVar.requestFusion(i2);
        if (requestFusion != 0) {
            this.e = requestFusion;
        }
        return requestFusion;
    }

    @Override // k.a.q.b
    public void dispose() {
        this.b.dispose();
    }

    @Override // k.a.q.b
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // k.a.t.c.e
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // k.a.t.c.e
    public final boolean offer(R r2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // k.a.l
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // k.a.l
    public void onError(Throwable th) {
        if (this.d) {
            k.a.v.a.q(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // k.a.l
    public final void onSubscribe(b bVar) {
        if (DisposableHelper.validate(this.b, bVar)) {
            this.b = bVar;
            if (bVar instanceof k.a.t.c.a) {
                this.c = (k.a.t.c.a) bVar;
            }
            if (b()) {
                this.a.onSubscribe(this);
                a();
            }
        }
    }
}
