package ca.da.ca.da;

import ca.da.ca.ja.r;
import org.json.JSONException;

/* compiled from: BaseWorker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final c f315a;

    /* renamed from: b, reason: collision with root package name */
    public int f316b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f317c;
    public long d;
    public boolean e;

    public a(c cVar) {
        this.f315a = cVar;
    }

    public final long a() {
        String str;
        long b2 = b();
        if (b2 > System.currentTimeMillis()) {
            return b2;
        }
        try {
            try {
                boolean c2 = c();
                this.d = System.currentTimeMillis();
                if (c2) {
                    this.f316b = 0;
                } else {
                    this.f316b++;
                }
                str = d() + " worked:" + c2;
            } catch (Exception e) {
                r.a(e);
                this.d = System.currentTimeMillis();
                this.f316b++;
                str = d() + " worked:false";
            }
            r.a(str, (Throwable) null);
            return b();
        } catch (Throwable th) {
            this.d = System.currentTimeMillis();
            this.f316b++;
            r.a(d() + " worked:false", (Throwable) null);
            throw th;
        }
    }

    public final long b() {
        g gVar = this.f315a.j;
        if (gVar != null && !gVar.b() && f()) {
            return h() + this.d;
        }
        if (g() && !com.bytedance.apm.common.utility.b.c(this.f315a.f321b)) {
            return 15000 + System.currentTimeMillis();
        }
        long j = 0;
        if (this.f317c) {
            this.d = 0L;
            this.f317c = false;
        } else {
            int i = this.f316b;
            if (i > 0) {
                long[] e = e();
                j = e[(i - 1) % e.length];
            } else {
                j = h();
            }
        }
        return this.d + j;
    }

    public abstract boolean c() throws JSONException;

    public abstract String d();

    public abstract long[] e();

    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public abstract long h();

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends a> T i() {
        StringBuilder a2 = ca.ca.ca.ca.a.a("setImmediately, ");
        a2.append(d());
        r.a(a2.toString());
        this.f317c = true;
        return this;
    }

    public a(c cVar, long j) {
        this.f315a = cVar;
        this.d = j;
    }
}
