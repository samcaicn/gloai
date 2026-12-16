package e.b.a.e;

import e.b.a.m.r;

/* compiled from: Register.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d extends a {

    /* renamed from: f, reason: collision with root package name */
    public static final long[] f281f = {60000, 60000, 60000, 120000, 120000, 180000, 180000, 360000, 360000, 540000, 540000};
    public static final long[] g = {180000, 180000, 360000, 360000, 540000, 540000, 720000, 720000};
    public static final long[] h = {10000, 10000, 20000, 20000, 60000, 60000, 120000, 120000, 180000, 180000, 360000, 360000, 540000, 540000};

    public d(b bVar) {
        super(bVar, bVar.f279f.f298d.optLong("register_time", 0L));
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0436 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0443  */
    @Override // e.b.a.e.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c() {
        /*
            Method dump skipped, instructions count: 1183
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.e.d.c():boolean");
    }

    @Override // e.b.a.e.a
    public String d() {
        return "register";
    }

    @Override // e.b.a.e.a
    public long[] e() {
        int j = this.a.f279f.j();
        if (j == 0) {
            return h;
        }
        if (j == 1) {
            return g;
        }
        if (j != 2) {
            r.d(null);
            return g;
        }
        return f281f;
    }

    @Override // e.b.a.e.a
    public boolean g() {
        return true;
    }

    @Override // e.b.a.e.a
    public long h() {
        long j = this.a.f279f.f300f.getLong("bd_did_life_time", 0L);
        return j > 0 ? j : this.a.j.i ? 21600000L : 43200000L;
    }
}
