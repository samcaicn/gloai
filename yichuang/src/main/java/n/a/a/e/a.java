package n.a.a.e;

/* compiled from: ProgressMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {
    public int a;
    public long b;
    public long c;
    public int d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f210f;

    public a() {
        g();
        this.d = 0;
    }

    public void a() {
        this.e = true;
    }

    public void b(Throwable th) {
        g();
    }

    public void c() {
        g();
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.a;
    }

    public boolean f() {
        return this.e;
    }

    public void g() {
        this.a = 0;
        this.b = 0L;
        this.c = 0L;
    }

    public void h(int i2) {
    }

    public void i(String str) {
    }

    public void j(int i2) {
    }

    public void k(int i2) {
        this.a = i2;
    }

    public void l(long j2) {
        this.b = j2;
    }

    public void m(long j2) {
        long j3 = this.c + j2;
        this.c = j3;
        int i2 = (int) ((j3 * 100) / this.b);
        this.d = i2;
        if (i2 > 100) {
            this.d = 100;
        }
        while (this.f210f) {
            try {
                Thread.sleep(150L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
