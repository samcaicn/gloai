package e.b.a.e;

/* compiled from: RangersEventVerifyHeartBeater.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c extends a {

    /* renamed from: f, reason: collision with root package name */
    public final String f280f;
    public final f.d.a.a g;
    public final b h;
    public int i;

    public c(b bVar, String str) {
        super(bVar);
        this.i = 0;
        this.f280f = str;
        this.h = bVar;
        this.g = f.d.a.a.i(bVar.f279f.a());
    }

    @Override // e.b.a.e.a
    public boolean c() {
        int i = e.b.a.b.a.g(this.h, null, this.f280f) ? 0 : this.i + 1;
        this.i = i;
        if (i > 3) {
            this.g.z(false, this.f280f);
        }
        return true;
    }

    @Override // e.b.a.e.a
    public String d() {
        return "RangersEventVerify";
    }

    @Override // e.b.a.e.a
    public long[] e() {
        return new long[]{1000};
    }

    @Override // e.b.a.e.a
    public boolean g() {
        return true;
    }

    @Override // e.b.a.e.a
    public long h() {
        return 1000L;
    }
}
