package l.n;

/* compiled from: Ranges.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c extends l.n.a {

    /* renamed from: f, reason: collision with root package name */
    public static final a f113f = new a(null);
    public static final c e = new c(1, 0);

    /* compiled from: Ranges.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {
        public a() {
        }

        public final c a() {
            return c.e;
        }

        public /* synthetic */ a(l.m.b.d dVar) {
            this();
        }
    }

    public c(int i2, int i3) {
        super(i2, i3, 1);
    }

    @Override // l.n.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (a() != cVar.a() || b() != cVar.b()) {
                }
            }
            return true;
        }
        return false;
    }

    public Integer f() {
        return Integer.valueOf(b());
    }

    public Integer g() {
        return Integer.valueOf(a());
    }

    @Override // l.n.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + b();
    }

    @Override // l.n.a
    public boolean isEmpty() {
        return a() > b();
    }

    @Override // l.n.a
    public String toString() {
        return a() + ".." + b();
    }
}
