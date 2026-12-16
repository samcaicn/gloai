package k.a.t.e.b;

/* compiled from: ObservableFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e<T> extends k.a.t.e.b.a<T, T> {
    public final k.a.s.f<? super T> b;

    /* compiled from: ObservableFilter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T> extends k.a.t.d.a<T, T> {

        /* renamed from: f, reason: collision with root package name */
        public final k.a.s.f<? super T> f83f;

        public a(k.a.l<? super T> lVar, k.a.s.f<? super T> fVar) {
            super(lVar);
            this.f83f = fVar;
        }

        @Override // k.a.l
        public void onNext(T t2) {
            if (this.e == 0) {
                try {
                    if (this.f83f.test(t2)) {
                        this.a.onNext(t2);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    c(th);
                    return;
                }
            }
            this.a.onNext(null);
        }

        @Override // k.a.t.c.e
        public T poll() {
            T poll;
            do {
                poll = this.c.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f83f.test(poll));
            return poll;
        }

        @Override // k.a.t.c.b
        public int requestFusion(int i2) {
            return d(i2);
        }
    }

    public e(k.a.j<T> jVar, k.a.s.f<? super T> fVar) {
        super(jVar);
        this.b = fVar;
    }

    @Override // k.a.g
    public void D(k.a.l<? super T> lVar) {
        this.a.a(new a(lVar, this.b));
    }
}
