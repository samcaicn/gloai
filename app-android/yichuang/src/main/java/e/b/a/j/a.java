package e.b.a.j;

import e.b.a.i.g;

/* compiled from: CongestionController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public static final long[][] h = {new long[]{120000, 0, 12}, new long[]{120000, 5, 1}, new long[]{240000, 5, 1}, new long[]{480000, 4, 1}, new long[]{960000, 2, 1}};
    public String a;
    public g b;

    /* renamed from: c, reason: collision with root package name */
    public int f317c;

    /* renamed from: d, reason: collision with root package name */
    public int f318d;

    /* renamed from: e, reason: collision with root package name */
    public int f319e;

    /* renamed from: f, reason: collision with root package name */
    public long f320f;
    public long g;

    public a(String str, g gVar) {
        this.b = gVar;
        this.a = str;
        this.f317c = 0;
        if (System.currentTimeMillis() - gVar.f295e.getLong(e.a.a.a.a.a(new StringBuilder(), this.a, "downgrade_time"), 0L) < 10800000) {
            this.f317c = this.b.f295e.getInt(this.a + "downgrade_index", 0);
            return;
        }
        this.b.f295e.edit().remove(this.a + "downgrade_time").remove(this.a + "downgrade_index").apply();
    }

    public final boolean a() {
        return this.b.b.J();
    }
}
