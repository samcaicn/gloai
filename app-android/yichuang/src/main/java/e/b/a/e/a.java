package e.b.a.e;

import com.bytedance.apm.common.utility.NetworkUtils;
import e.b.a.m.r;

/* compiled from: BaseWorker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class a {
    public final b a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f273c;

    /* renamed from: d, reason: collision with root package name */
    public long f274d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f275e;

    public a(b bVar) {
        this.a = bVar;
    }

    public final long a() {
        String str;
        long b = b();
        if (b > System.currentTimeMillis()) {
            return b;
        }
        try {
            try {
                boolean c2 = c();
                this.f274d = System.currentTimeMillis();
                if (c2) {
                    this.b = 0;
                } else {
                    this.b++;
                }
                str = d() + " worked:" + c2;
            } catch (Exception e2) {
                r.d(e2);
                this.f274d = System.currentTimeMillis();
                this.b++;
                str = d() + " worked:false";
            }
            r.c(str, null);
            return b();
        } catch (Throwable th) {
            this.f274d = System.currentTimeMillis();
            this.b++;
            r.c(d() + " worked:false", null);
            throw th;
        }
    }

    public final long b() {
        f fVar = this.a.j;
        if (fVar != null && !fVar.f() && f()) {
            return h() + this.f274d;
        }
        if (g() && !NetworkUtils.i(this.a.b)) {
            return 15000 + System.currentTimeMillis();
        }
        long j = 0;
        if (this.f273c) {
            this.f274d = 0L;
            this.f273c = false;
        } else {
            int i = this.b;
            if (i > 0) {
                long[] e2 = e();
                j = e2[(i - 1) % e2.length];
            } else {
                j = h();
            }
        }
        return this.f274d + j;
    }

    public abstract boolean c();

    public abstract String d();

    public abstract long[] e();

    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public abstract long h();

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends a> T i() {
        StringBuilder b = e.a.a.a.a_.b("setImmediately, ");
        b.append(d());
        r.b(b.toString());
        this.f273c = true;
        return this;
    }

    public a(b bVar, long j) {
        this.a = bVar;
        this.f274d = j;
    }
}
