package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bB, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0754bB extends AbstractC1925tR {
    public static final C0008Ai[] v;
    public static final C0008Ai w;
    public C0161Gf b;
    public int c;
    public byte[] d;
    public int[] e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public NI j;
    public boolean k;
    public boolean l;
    public byte[] m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public RR t;
    public K4 u;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(80, 0)};
        v = c0008AiArr;
        w = c0008AiArr[0];
    }

    public C0754bB() {
        super(80);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a3, code lost:
    
        throw new java.lang.RuntimeException("Invalid enum value.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static WV.C0754bB d(WV.C0294Li r8) {
        /*
            if (r8 != 0) goto L4
            r8 = 0
            return r8
        L4:
            r8.b()
            WV.Ai[] r0 = WV.C0754bB.v     // Catch: java.lang.Throwable -> L9c
            r8.c(r0)     // Catch: java.lang.Throwable -> L9c
            WV.bB r0 = new WV.bB     // Catch: java.lang.Throwable -> L9c
            r0.<init>()     // Catch: java.lang.Throwable -> L9c
            r1 = 8
            r2 = 0
            WV.Li r1 = r8.p(r1, r2)     // Catch: java.lang.Throwable -> L9c
            WV.Gf r1 = WV.C0161Gf.d(r1)     // Catch: java.lang.Throwable -> L9c
            r0.b = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 16
            int r1 = r8.l(r1)     // Catch: java.lang.Throwable -> L9c
            r0.c = r1     // Catch: java.lang.Throwable -> L9c
            java.lang.String r3 = "Invalid enum value."
            if (r1 < 0) goto Ldc
            r4 = 2
            if (r1 > r4) goto Ldc
            r0.c = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 20
            boolean r5 = r8.d(r1, r2)     // Catch: java.lang.Throwable -> L9c
            r0.f = r5     // Catch: java.lang.Throwable -> L9c
            r5 = 1
            boolean r6 = r8.d(r1, r5)     // Catch: java.lang.Throwable -> L9c
            r0.g = r6     // Catch: java.lang.Throwable -> L9c
            boolean r6 = r8.d(r1, r4)     // Catch: java.lang.Throwable -> L9c
            r0.h = r6     // Catch: java.lang.Throwable -> L9c
            r6 = 3
            boolean r6 = r8.d(r1, r6)     // Catch: java.lang.Throwable -> L9c
            r0.i = r6     // Catch: java.lang.Throwable -> L9c
            r6 = 4
            boolean r7 = r8.d(r1, r6)     // Catch: java.lang.Throwable -> L9c
            r0.k = r7     // Catch: java.lang.Throwable -> L9c
            r7 = 5
            boolean r7 = r8.d(r1, r7)     // Catch: java.lang.Throwable -> L9c
            r0.l = r7     // Catch: java.lang.Throwable -> L9c
            r7 = 6
            boolean r7 = r8.d(r1, r7)     // Catch: java.lang.Throwable -> L9c
            r0.o = r7     // Catch: java.lang.Throwable -> L9c
            r7 = 7
            boolean r1 = r8.d(r1, r7)     // Catch: java.lang.Throwable -> L9c
            r0.p = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 21
            boolean r7 = r8.d(r1, r2)     // Catch: java.lang.Throwable -> L9c
            r0.q = r7     // Catch: java.lang.Throwable -> L9c
            boolean r7 = r8.d(r1, r5)     // Catch: java.lang.Throwable -> L9c
            r0.r = r7     // Catch: java.lang.Throwable -> L9c
            boolean r1 = r8.d(r1, r4)     // Catch: java.lang.Throwable -> L9c
            r0.s = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 24
            r4 = -1
            byte[] r1 = r8.e(r1, r2, r4)     // Catch: java.lang.Throwable -> L9c
            r0.d = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 32
            int[] r1 = r8.n(r1)     // Catch: java.lang.Throwable -> L9c
            r0.e = r1     // Catch: java.lang.Throwable -> L9c
        L8c:
            int[] r1 = r0.e     // Catch: java.lang.Throwable -> L9c
            int r7 = r1.length     // Catch: java.lang.Throwable -> L9c
            if (r2 >= r7) goto La4
            r7 = r1[r2]     // Catch: java.lang.Throwable -> L9c
            if (r7 < 0) goto L9e
            if (r7 > r6) goto L9e
            r1[r2] = r7     // Catch: java.lang.Throwable -> L9c
            int r2 = r2 + 1
            goto L8c
        L9c:
            r0 = move-exception
            goto Le2
        L9e:
            org.chromium.mojo.bindings.DeserializationException r0 = new org.chromium.mojo.bindings.DeserializationException     // Catch: java.lang.Throwable -> L9c
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            throw r0     // Catch: java.lang.Throwable -> L9c
        La4:
            r1 = 40
            WV.Li r1 = r8.p(r1, r5)     // Catch: java.lang.Throwable -> L9c
            WV.NI r1 = WV.NI.d(r1)     // Catch: java.lang.Throwable -> L9c
            r0.j = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 48
            byte[] r1 = r8.e(r1, r5, r4)     // Catch: java.lang.Throwable -> L9c
            r0.m = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 56
            int r1 = r8.l(r1)     // Catch: java.lang.Throwable -> L9c
            r0.n = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 64
            WV.Li r1 = r8.p(r1, r5)     // Catch: java.lang.Throwable -> L9c
            WV.RR r1 = WV.RR.d(r1)     // Catch: java.lang.Throwable -> L9c
            r0.t = r1     // Catch: java.lang.Throwable -> L9c
            r1 = 72
            WV.Li r1 = r8.p(r1, r5)     // Catch: java.lang.Throwable -> L9c
            WV.K4 r1 = WV.K4.d(r1)     // Catch: java.lang.Throwable -> L9c
            r0.u = r1     // Catch: java.lang.Throwable -> L9c
            r8.a()
            return r0
        Ldc:
            org.chromium.mojo.bindings.DeserializationException r0 = new org.chromium.mojo.bindings.DeserializationException     // Catch: java.lang.Throwable -> L9c
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            throw r0     // Catch: java.lang.Throwable -> L9c
        Le2:
            r8.a()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0754bB.d(WV.Li):WV.bB");
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(w);
        r.i(this.b, 8, false);
        r.b(this.c, 16);
        r.c(20, 0, this.f);
        r.c(20, 1, this.g);
        r.c(20, 2, this.h);
        r.c(20, 3, this.i);
        r.c(20, 4, this.k);
        r.c(20, 5, this.l);
        r.c(20, 6, this.o);
        r.c(20, 7, this.p);
        r.c(21, 0, this.q);
        r.c(21, 1, this.r);
        r.c(21, 2, this.s);
        r.l(this.d, 24, 0, -1);
        r.m(this.e, 32);
        r.i(this.j, 40, true);
        r.l(this.m, 48, 1, -1);
        r.b(this.n, 56);
        r.i(this.t, 64, true);
        r.i(this.u, 72, true);
    }
}
