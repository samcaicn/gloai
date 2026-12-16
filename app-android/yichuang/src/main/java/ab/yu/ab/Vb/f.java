package ab.yu.ab.Vb;

import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class f implements ab.yu.ab.Hx.c, ab.yu.ab.Hx.d {
    private int a;
    private volatile boolean g;
    final File h;
    final ab.yu.ab.Hx.g i;
    private RandomAccessFile j;
    private Handler k;
    private final String l;
    private final ab.yu.ab.Hx.e n;
    long b = 0;
    private int c = 0;
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private volatile int m = -2;
    private final StringBuffer o = new StringBuffer();
    private final k p = new k();

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(ab.yu.ab.Hx.g gVar, String str) {
        this.l = str;
        this.i = gVar;
        this.a = gVar.f();
        this.n = new h(this, 6, gVar.j());
        this.i.a(this.n);
        this.i.a(this);
        this.h = new File(gVar.g());
    }

    private boolean h() {
        String stringBuffer = this.o.toString();
        if (stringBuffer.contains("No space left on device")) {
            ab.yu.ab.yu.b.e("No space left, no try");
            return false;
        }
        int i = this.c + 1;
        this.c = i;
        if (i > this.i.d()) {
            return false;
        }
        ab.yu.ab.yu.b.d("try download,time:%d,reason:%s", Integer.valueOf(this.c), stringBuffer);
        e(true);
        return true;
    }

    private void i() {
        this.i.n().a(this.d, this.e, this.i.i());
    }

    private void j() {
        this.i.n().b();
    }

    @Override // ab.yu.ab.Hx.c
    public void a() {
        synchronized (this) {
            if (this.m != -2) {
                ab.yu.ab.yu.b.d("state is %d", Integer.valueOf(this.m));
                return;
            }
            this.m = -1;
            Looper.prepare();
            this.k = new Handler(Looper.myLooper());
            ab.yu.ab.yu.b.a("download starting...");
            d(this.m);
            e(false);
            Looper.loop();
            ab.yu.ab.yu.b.c("download quited");
            this.p.b();
            d(this.m);
        }
    }

    @Override // ab.yu.ab.Hx.c
    public boolean b() {
        boolean z;
        synchronized (this) {
            z = this.m == -2;
        }
        return z;
    }

    @Override // ab.yu.ab.Hx.c
    public boolean c() {
        return this.g;
    }

    @Override // ab.yu.ab.Hx.c
    public void d() {
        synchronized (this) {
            this.m = -2;
            ab.yu.ab.yu.b.a("download pending...");
            this.i.n().a();
        }
    }

    @Override // ab.yu.ab.Hx.c
    public String e() {
        return this.l;
    }

    void f() {
        this.i.a(this.h, this.a);
    }

    void g() {
        this.i.n().a(false, 0.0f);
    }

    private void f(boolean z) {
        Boolean[] boolArr = new Boolean[2];
        Arrays.fill((Object[]) boolArr, (Object) false);
        boolean a = this.i.a(boolArr);
        if (a && boolArr[0].booleanValue()) {
            this.d = 0;
            this.e = this.a;
            ab.yu.ab.yu.b.d("file's already exist");
            c(1);
            return;
        }
        if (!a) {
            if (this.h.exists()) {
                ab.yu.ab.yu.b.d("remote file's changed,len=%d,del=%b", Long.valueOf(this.h.length()), Boolean.valueOf(this.h.delete()));
            }
            if (!ab.yu.ab.z.a.a(this.a, this.h.getAbsolutePath())) {
                a("No space left on device");
                return;
            } else {
                f();
                boolArr[1] = true;
            }
        }
        if (boolArr[1].booleanValue()) {
            this.i.a((ab.yu.ab.Hx.f) null);
        }
        b(a);
        d(z);
        this.m = 0;
        this.p.a(this.i);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e(boolean r8) {
        /*
            r7 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r8)
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = "start download,try=%b"
            ab.yu.ab.yu.b.c(r2, r1)
            java.lang.StringBuffer r1 = r7.o
            r1.setLength(r3)
            r1 = 0
            int r2 = r7.a     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L90
            if (r2 != 0) goto L86
            ab.yu.ab.Hx.g r2 = r7.i     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L90
            java.lang.String r2 = r2.h()     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L90
            ab.yu.ab.yu.a r2 = ab.yu.ab.yu.a.a(r2)     // Catch: java.lang.Exception -> L8e java.lang.Throwable -> L90
            ab.yu.ab.Hx.g r1 = r7.i     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            int r1 = r1.a()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r2.a(r1)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            ab.yu.ab.Hx.g r1 = r7.i     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            int r1 = r1.b()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r2.b(r1)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            java.lang.String r1 = "HEAD"
            int r1 = r2.a(r3, r1)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            int r4 = r2.c()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r7.a = r4     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            java.lang.String r4 = "http code=%d,fileLength:%d"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r5[r3] = r6     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            int r6 = r7.a     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r5[r0] = r6     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            ab.yu.ab.yu.b.c(r4, r5)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r4 = 200(0xc8, float:2.8E-43)
            if (r1 == r4) goto L77
            r4 = 206(0xce, float:2.89E-43)
            if (r1 != r4) goto L60
            goto L77
        L60:
            java.lang.Exception r8 = new java.lang.Exception     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r4.<init>()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            java.lang.String r5 = "code "
            r4.append(r5)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r4.append(r1)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            throw r8     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
        L77:
            ab.yu.ab.Hx.g r1 = r7.i     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            int r4 = r7.a     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r1.a(r4)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L83
            r1 = r2
            goto L86
        L80:
            r8 = move-exception
            r1 = r2
            goto Lac
        L83:
            r8 = move-exception
            r1 = r2
            goto L92
        L86:
            r7.f(r8)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            if (r1 == 0) goto Lab
            goto La8
        L8c:
            r8 = move-exception
            goto Lac
        L8e:
            r8 = move-exception
            goto L92
        L90:
            r8 = move-exception
            goto Lac
        L92:
            java.lang.String r2 = "start error:%s"
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L8c
            java.lang.String r4 = r8.toString()     // Catch: java.lang.Throwable -> L8c
            r0[r3] = r4     // Catch: java.lang.Throwable -> L8c
            ab.yu.ab.yu.b.d(r2, r0)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L8c
            r7.a(r8)     // Catch: java.lang.Throwable -> L8c
            if (r1 == 0) goto Lab
        La8:
            r1.a()
        Lab:
            return
        Lac:
            if (r1 == 0) goto Lb1
            r1.a()
        Lb1:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.ab.Vb.f.e(boolean):void");
    }

    void b(boolean z) {
        this.j = new RandomAccessFile(this.h, "rws");
        if (this.a > 0) {
            this.j.setLength(r4 + 1);
        }
    }

    void c(boolean z) {
        int i;
        RandomAccessFile randomAccessFile = this.j;
        if (randomAccessFile != null) {
            if (z && (i = this.a) > 0) {
                randomAccessFile.setLength(i);
            }
            this.j.close();
            this.j = null;
        }
    }

    private void d(boolean z) {
        this.f = this.i.m();
        if (!z) {
            this.e = this.f;
        }
        ab.yu.ab.yu.b.c("read last bytes:%d", Integer.valueOf(this.f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(int i, ab.yu.ab.Hx.f fVar) {
        this.d += i;
        this.f += i;
        this.n.a(i);
        if (System.currentTimeMillis() - this.b > this.i.c()) {
            this.b = System.currentTimeMillis();
            if (this.a > 0) {
                if (fVar != null) {
                    this.i.a(fVar);
                }
                this.i.n().a(this.f, this.a);
                return;
            }
            ab.yu.ab.yu.b.d("single task download bytes=%d", Integer.valueOf(this.f));
        }
    }

    private void d(int i) {
        ab.yu.ab.yu.b.c("notify state=%d", Integer.valueOf(i));
        if (i != -1) {
            if (i == 1) {
                i();
                return;
            } else if (i == 2) {
                j();
                return;
            } else {
                if (i != 3) {
                    return;
                }
                b(this.o.toString());
                return;
            }
        }
        g();
    }

    private void c(int i) {
        this.m = i;
        try {
            c(i == 1);
        } catch (Exception e) {
            ab.yu.ab.yu.b.d(e.toString());
        } finally {
            ab.yu.ab.yu.b.c("download quiting...");
            this.k.getLooper().quit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(int i, String str) {
        this.o.append(str);
        this.p.a(i);
        if (this.p.c()) {
            if (this.o.length() == 0) {
                c(1);
            } else if (2 == this.m) {
                ab.yu.ab.yu.b.d("exception caught when pausing task");
            } else {
                if (h()) {
                    return;
                }
                c(3);
            }
        }
    }

    @Override // ab.yu.ab.Hx.c
    public void a(boolean z) {
        this.g = z;
        ab.yu.ab.yu.b.e("set conflict=%b[%s]", Boolean.valueOf(z), e());
    }

    @Override // ab.yu.ab.Hx.h
    public void a(final int i, final ab.yu.ab.Hx.f fVar) {
        this.k.post(new Runnable() { // from class: ab.yu.ab.Vb.-$$Lambda$f$ADei8yOJHEZzofoIWM4brbdO-Xc
            @Override // java.lang.Runnable
            public final void run() {
                f.this.c(i, fVar);
            }
        });
    }

    @Override // ab.yu.ab.Hx.h
    public void a(final int i, final String str) {
        this.k.post(new Runnable() { // from class: ab.yu.ab.Vb.-$$Lambda$f$6jF8z3KHbbeB6dk8kYhaEVmGmN0
            @Override // java.lang.Runnable
            public final void run() {
                f.this.c(i, str);
            }
        });
    }

    @Override // ab.yu.ab.Hx.h
    public void a(final int i, final boolean z) {
        this.k.post(new Runnable() { // from class: ab.yu.ab.Vb.-$$Lambda$f$JG2Jv7a1_HQWO1wOjI1mElRI70k
            @Override // java.lang.Runnable
            public final void run() {
                f.this.c(i, z);
            }
        });
    }

    @Override // ab.yu.ab.Hx.d
    public void a(final int i) {
        this.k.post(new Runnable() { // from class: ab.yu.ab.Vb.-$$Lambda$f$3gkFil-pT32IQ4aKL1nTE5vdfvw
            @Override // java.lang.Runnable
            public final void run() {
                f.this.e(i);
            }
        });
    }

    private void a(String str) {
        this.o.append(str);
        c(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(int i, boolean z) {
        this.p.a(i);
        if (z) {
            ab.yu.ab.yu.b.d("decreaseThread checking");
            if (this.p.c()) {
                ab.yu.ab.yu.b.d("decreaseThread(no thread),errors=%d", Integer.valueOf(this.o.length()));
                if (this.o.length() > 0) {
                    c(3);
                } else {
                    ab.yu.ab.yu.b.e("unexpected state");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void e(int i) {
        int d;
        if (i > 0 && i != (d = this.p.d())) {
            int i2 = i - d;
            ab.yu.ab.yu.b.b("speedCallback rec=%d,run=%d,diff=%d", Integer.valueOf(i), Integer.valueOf(d), Integer.valueOf(i2));
            if (i2 < 0) {
                this.p.a();
            } else {
                this.p.b(this.i);
            }
        }
    }

    private void b(String str) {
        ab.yu.ab.yu.b.d("download error:%s", str);
        this.i.n().a(str.contains("No space left on device") ? 1 : 0, str, this.d, this.e);
    }
}
