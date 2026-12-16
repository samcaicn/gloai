package ab.yu.ab.Vb;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class h implements ab.yu.ab.Hx.e {
    private int a = 0;
    private int b = 0;
    private long c = 0;
    private long d = 0;
    private long e = 0;
    private final int f;
    private final int g;
    private final ab.yu.ab.Hx.d h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(ab.yu.ab.Hx.d dVar, int i, int i2) {
        this.h = dVar;
        this.f = i2;
        this.g = i;
    }

    private void b(int i) {
        boolean z = true;
        ab.yu.ab.yu.b.a("speed heartbeat:%d", Integer.valueOf(i));
        if (i > 64) {
            z = false;
        }
        e.a(z);
    }

    private void c(int i) {
        int i2;
        int i3;
        int i4 = this.f;
        if (i4 <= 0) {
            i3 = d(i);
        } else {
            if (i <= 0) {
                this.e = 0L;
            } else {
                long j = this.e;
                if (i4 >= i) {
                    if (i4 > i) {
                        if (i4 / i > 1) {
                            i2 = (int) (((i4 * 1.0f) / i) * 2.0f);
                        } else {
                            i2 = (i4 - i) / 10 <= 1 ? 0 : 2;
                        }
                        long j2 = j - i2;
                        j = j2 < 0 ? this.e : j2;
                    }
                } else {
                    j += i / i4 > 1 ? (int) (((i * 1.0f) / i4) * 5.0f) : 3;
                }
                if (j != this.e) {
                    this.e = j;
                }
            }
            i3 = 1;
        }
        ab.yu.ab.yu.b.c("speed:sleep=%d,limit=%d,speed=%d,size=%d", Long.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(i), Integer.valueOf(i3));
        ab.yu.ab.Hx.d dVar = this.h;
        if (dVar != null) {
            dVar.a(i3);
        }
    }

    private int d(int i) {
        if (i <= 128) {
            return 1;
        }
        if (i <= 256) {
            return 2;
        }
        if (i <= 1024) {
            return 3;
        }
        if (i <= 2048) {
            return 4;
        }
        if (i <= 3072) {
            return 5;
        }
        return this.g;
    }

    @Override // ab.yu.ab.Hx.e
    public long a() {
        return this.e;
    }

    @Override // ab.yu.ab.Hx.e
    public void a(int i) {
        long currentTimeMillis = System.currentTimeMillis() - this.c;
        long currentTimeMillis2 = System.currentTimeMillis() - this.d;
        if (this.c == 0) {
            this.c = System.currentTimeMillis();
            this.d = this.c;
            return;
        }
        if (currentTimeMillis2 >= 2000) {
            this.d = System.currentTimeMillis();
            this.b += i;
            this.b = 0;
            b((int) ((this.b / 1.024d) / currentTimeMillis2));
            return;
        }
        if (currentTimeMillis >= 10000) {
            this.c = System.currentTimeMillis();
            this.a += i;
            this.a = 0;
            c((int) ((this.a / 1.024d) / currentTimeMillis));
            return;
        }
        this.a += i;
        this.b += i;
    }
}
