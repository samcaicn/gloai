package k.a.t.e.b;

/* compiled from: ObservableMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class i<T, U> extends k.a.t.e.b.a<T, U> {
    public final k.a.s.e<? super T, ? extends U> b;

    /* compiled from: ObservableMap.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T, U> extends k.a.t.d.a<T, U> {

        /* renamed from: f, reason: collision with root package name */
        public final k.a.s.e<? super T, ? extends U> f84f;

        public a(k.a.l<? super U> lVar, k.a.s.e<? super T, ? extends U> eVar) {
            super(lVar);
            this.f84f = eVar;
        }

        @Override // k.a.l
        public void onNext(T t2) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                U apply = this.f84f.apply(t2);
                k.a.t.b.b.d(apply, "The mapper function returned a null value.");
                this.a.onNext(apply);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // k.a.t.c.e
        public U poll() {
            T poll = this.c.poll();
            if (poll == null) {
                return null;
            }
            U apply = this.f84f.apply(poll);
            k.a.t.b.b.d(apply, "The mapper function returned a null value.");
            return apply;
        }

        @Override // k.a.t.c.b
        public int requestFusion(int i2) {
            return d(i2);
        }
    }

    public i(k.a.j<T> jVar, k.a.s.e<? super T, ? extends U> eVar) {
        super(jVar);
        this.b = eVar;
    }

    @Override // k.a.g
    public void D(k.a.l<? super U> lVar) {
        this.a.a(new a(lVar, this.b));
    }
}
