package q.a.b.j;

import java.util.List;

/* compiled from: Query.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e<T> extends c<T> {

    /* compiled from: Query.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b<T2> extends q.a.b.j.b<T2, e<T2>> {
        public final int e;

        /* renamed from: f, reason: collision with root package name */
        public final int f504f;

        public b(q.a.b.a<T2, ?> aVar, String str, String[] strArr, int i2, int i3) {
            super(aVar, str, strArr);
            this.e = i2;
            this.f504f = i3;
        }

        @Override // q.a.b.j.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public e<T2> a() {
            return new e<>(this, this.b, this.a, (String[]) this.c.clone(), this.e, this.f504f);
        }
    }

    public static <T2> e<T2> c(q.a.b.a<T2, ?> aVar, String str, Object[] objArr, int i2, int i3) {
        return new b(aVar, str, q.a.b.j.a.b(objArr), i2, i3).b();
    }

    public List<T> d() {
        a();
        return this.b.a(this.a.q().f(this.c, this.d));
    }

    public T e() {
        a();
        return this.b.b(this.a.q().f(this.c, this.d));
    }

    public e(b<T> bVar, q.a.b.a<T, ?> aVar, String str, String[] strArr, int i2, int i3) {
        super(aVar, str, strArr, i2, i3);
    }
}
