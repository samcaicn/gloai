package cn.sharesdk.framework.a.b;

import android.text.TextUtils;

/* compiled from: ExitEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g extends e {
    private static int b;

    /* renamed from: c, reason: collision with root package name */
    private static long f101c;
    public long a;

    @Override // cn.sharesdk.framework.a.b.e
    public String a() {
        return "[EXT]";
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void a(long j) {
        f101c = j;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public int c() {
        return 5;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public long d() {
        return b;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public long e() {
        return f101c;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void f() {
        b++;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public boolean g() {
        cn.sharesdk.framework.a.a.e a = cn.sharesdk.framework.a.a.e.a();
        b = a.k("insertExitEventCount");
        f101c = a.j("lastInsertExitEventTime");
        return super.g();
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void h() {
        super.h();
        cn.sharesdk.framework.a.a.e a = cn.sharesdk.framework.a.a.e.a();
        a.a("lastInsertExitEventTime", Long.valueOf(f101c));
        a.a("insertExitEventCount", b);
    }

    @Override // cn.sharesdk.framework.a.b.e
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('|');
        if (!TextUtils.isEmpty(this.l)) {
            sb.append(this.l);
        }
        sb.append('|');
        sb.append(Math.round(((float) this.a) / 1000.0f));
        return sb.toString();
    }
}
