package ca.da.ca.da;

import ca.da.ca.ja.r;

/* compiled from: Register.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e extends a {
    public static final long[] f = {60000, 60000, 60000, 120000, 120000, 180000, 180000, 360000, 360000, 540000, 540000};
    public static final long[] g = {180000, 180000, 360000, 360000, 540000, 540000, 720000, 720000};
    public static final long[] h = {10000, 10000, 20000, 20000, 60000, 60000, 120000, 120000, 180000, 180000, 360000, 360000, 540000, 540000};

    public e(c cVar) {
        super(cVar, cVar.f.d.optLong("register_time", 0L));
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0200 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x046b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0476  */
    @Override // ca.da.ca.da.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.ca.da.e.c():boolean");
    }

    @Override // ca.da.ca.da.a
    public String d() {
        return "register";
    }

    @Override // ca.da.ca.da.a
    public long[] e() {
        int e = this.f315a.f.e();
        if (e == 0) {
            return h;
        }
        if (e == 1) {
            return g;
        }
        if (e != 2) {
            r.a((Throwable) null);
            return g;
        }
        return f;
    }

    @Override // ca.da.ca.da.a
    public boolean g() {
        return true;
    }

    @Override // ca.da.ca.da.a
    public long h() {
        long j = this.f315a.f.f.getLong("bd_did_life_time", 0L);
        return j > 0 ? j : this.f315a.j.i ? 21600000L : 43200000L;
    }
}
