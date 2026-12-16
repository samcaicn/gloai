package ca.da.ca.ga;

import ca.da.ca.fa.g;

/* compiled from: CongestionController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static final long[][] h = {new long[]{120000, 0, 12}, new long[]{120000, 5, 1}, new long[]{240000, 5, 1}, new long[]{480000, 4, 1}, new long[]{960000, 2, 1}};

    /* renamed from: a, reason: collision with root package name */
    public String f344a;

    /* renamed from: b, reason: collision with root package name */
    public g f345b;

    /* renamed from: c, reason: collision with root package name */
    public int f346c;
    public int d;
    public int e;
    public long f;
    public long g;

    public a(String str, g gVar) {
        this.f345b = gVar;
        this.f344a = str;
        this.f346c = 0;
        if (System.currentTimeMillis() - gVar.e.getLong(ca.ca.ca.ca.a.a(new StringBuilder(), this.f344a, "downgrade_time"), 0L) < 10800000) {
            this.f346c = this.f345b.e.getInt(this.f344a + "downgrade_index", 0);
            return;
        }
        this.f345b.e.edit().remove(this.f344a + "downgrade_time").remove(this.f344a + "downgrade_index").apply();
    }

    public final boolean a() {
        return this.f345b.f336b.H();
    }
}
