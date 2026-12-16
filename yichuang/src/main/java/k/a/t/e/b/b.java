package k.a.t.e.b;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: ObservableDoOnEach.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b<T> extends k.a.t.e.b.a<T, T> {
    public final k.a.s.d<? super T> b;
    public final k.a.s.d<? super Throwable> c;
    public final k.a.s.a d;
    public final k.a.s.a e;

    /* compiled from: ObservableDoOnEach.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T> implements k.a.l<T>, k.a.q.b {
        public final k.a.l<? super T> a;
        public final k.a.s.d<? super T> b;
        public final k.a.s.d<? super Throwable> c;
        public final k.a.s.a d;
        public final k.a.s.a e;

        /* renamed from: f, reason: collision with root package name */
        public k.a.q.b f81f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f82g;

        public a(k.a.l<? super T> lVar, k.a.s.d<? super T> dVar, k.a.s.d<? super Throwable> dVar2, k.a.s.a aVar, k.a.s.a aVar2) {
            this.a = lVar;
            this.b = dVar;
            this.c = dVar2;
            this.d = aVar;
            this.e = aVar2;
        }

        @Override // k.a.q.b
        public void dispose() {
            this.f81f.dispose();
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.f81f.isDisposed();
        }

        @Override // k.a.l
        public void onComplete() {
            if (this.f82g) {
                return;
            }
            try {
                this.d.run();
                this.f82g = true;
                this.a.onComplete();
                try {
                    this.e.run();
                } catch (Throwable th) {
                    k.a.r.a.b(th);
                    k.a.v.a.q(th);
                }
            } catch (Throwable th2) {
                k.a.r.a.b(th2);
                onError(th2);
            }
        }

        @Override // k.a.l
        public void onError(Throwable th) {
            if (this.f82g) {
                k.a.v.a.q(th);
                return;
            }
            this.f82g = true;
            try {
                this.c.accept(th);
            } catch (Throwable th2) {
                k.a.r.a.b(th2);
                th = new CompositeException(new Throwable[]{th, th2});
            }
            this.a.onError(th);
            try {
                this.e.run();
            } catch (Throwable th3) {
                k.a.r.a.b(th3);
                k.a.v.a.q(th3);
            }
        }

        @Override // k.a.l
        public void onNext(T t2) {
            if (this.f82g) {
                return;
            }
            try {
                this.b.accept(t2);
                this.a.onNext(t2);
            } catch (Throwable th) {
                k.a.r.a.b(th);
                this.f81f.dispose();
                onError(th);
            }
        }

        @Override // k.a.l
        public void onSubscribe(k.a.q.b bVar) {
            if (DisposableHelper.validate(this.f81f, bVar)) {
                this.f81f = bVar;
                this.a.onSubscribe(this);
            }
        }
    }

    public b(k.a.j<T> jVar, k.a.s.d<? super T> dVar, k.a.s.d<? super Throwable> dVar2, k.a.s.a aVar, k.a.s.a aVar2) {
        super(jVar);
        this.b = dVar;
        this.c = dVar2;
        this.d = aVar;
        this.e = aVar2;
    }

    @Override // k.a.g
    public void D(k.a.l<? super T> lVar) {
        this.a.a(new a(lVar, this.b, this.c, this.d, this.e));
    }
}
