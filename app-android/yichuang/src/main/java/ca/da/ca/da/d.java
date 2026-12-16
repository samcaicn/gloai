package ca.da.ca.da;

import org.json.JSONObject;

/* compiled from: RangersEventVerifyHeartBeater.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends a {
    public final String f;
    public final com.apm.applog.a g;
    public final c h;
    public int i;

    public d(c cVar, String str) {
        super(cVar);
        this.i = 0;
        this.f = str;
        this.h = cVar;
        this.g = com.apm.applog.a.a(cVar.f.a());
    }

    @Override // ca.da.ca.da.a
    public boolean c() {
        int i = ca.da.ca.ba.a.a(this.h, (JSONObject) null, this.f) ? 0 : this.i + 1;
        this.i = i;
        if (i > 3) {
            this.g.a(false, this.f);
        }
        return true;
    }

    @Override // ca.da.ca.da.a
    public String d() {
        return "RangersEventVerify";
    }

    @Override // ca.da.ca.da.a
    public long[] e() {
        return new long[]{1000};
    }

    @Override // ca.da.ca.da.a
    public boolean g() {
        return true;
    }

    @Override // ca.da.ca.da.a
    public long h() {
        return 1000L;
    }
}
