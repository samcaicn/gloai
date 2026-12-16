package f.m.c.q.d;

import com.google.zxing.NotFoundException;

/* compiled from: BoundingBox.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c {
    public f.m.c.k.b a;
    public f.m.c.g b;
    public f.m.c.g c;
    public f.m.c.g d;
    public f.m.c.g e;

    /* renamed from: f, reason: collision with root package name */
    public int f334f;
    public int g;
    public int h;
    public int i;

    public c(f.m.c.k.b bVar, f.m.c.g gVar, f.m.c.g gVar2, f.m.c.g gVar3, f.m.c.g gVar4) {
        if ((gVar == null && gVar3 == null) || ((gVar2 == null && gVar4 == null) || ((gVar != null && gVar2 == null) || (gVar3 != null && gVar4 == null)))) {
            throw NotFoundException.getNotFoundInstance();
        }
        k(bVar, gVar, gVar2, gVar3, gVar4);
    }

    public static c l(c cVar, c cVar2) {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.a, cVar.b, cVar.c, cVar2.d, cVar2.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f.m.c.q.d.c a(int r13, int r14, boolean r15) {
        /*
            r12 = this;
            f.m.c.g r0 = r12.b
            f.m.c.g r1 = r12.c
            f.m.c.g r2 = r12.d
            f.m.c.g r3 = r12.e
            if (r13 <= 0) goto L29
            if (r15 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r2
        Lf:
            float r5 = r4.d()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L18
            r5 = 0
        L18:
            f.m.c.g r13 = new f.m.c.g
            float r4 = r4.c()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L26
            r8 = r13
            goto L2a
        L26:
            r10 = r13
            r8 = r0
            goto L2b
        L29:
            r8 = r0
        L2a:
            r10 = r2
        L2b:
            if (r14 <= 0) goto L5b
            if (r15 == 0) goto L32
            f.m.c.g r13 = r12.c
            goto L34
        L32:
            f.m.c.g r13 = r12.e
        L34:
            float r0 = r13.d()
            int r0 = (int) r0
            int r0 = r0 + r14
            f.m.c.k.b r14 = r12.a
            int r14 = r14.h()
            if (r0 < r14) goto L4a
            f.m.c.k.b r14 = r12.a
            int r14 = r14.h()
            int r0 = r14 + (-1)
        L4a:
            f.m.c.g r14 = new f.m.c.g
            float r13 = r13.c()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L58
            r9 = r14
            goto L5c
        L58:
            r11 = r14
            r9 = r1
            goto L5d
        L5b:
            r9 = r1
        L5c:
            r11 = r3
        L5d:
            r12.b()
            f.m.c.q.d.c r13 = new f.m.c.q.d.c
            f.m.c.k.b r7 = r12.a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: f.m.c.q.d.c.a(int, int, boolean):f.m.c.q.d.c");
    }

    public final void b() {
        if (this.b == null) {
            this.b = new f.m.c.g(0.0f, this.d.d());
            this.c = new f.m.c.g(0.0f, this.e.d());
        } else if (this.d == null) {
            this.d = new f.m.c.g(this.a.k() - 1, this.b.d());
            this.e = new f.m.c.g(this.a.k() - 1, this.c.d());
        }
        this.f334f = (int) Math.min(this.b.c(), this.c.c());
        this.g = (int) Math.max(this.d.c(), this.e.c());
        this.h = (int) Math.min(this.b.d(), this.d.d());
        this.i = (int) Math.max(this.c.d(), this.e.d());
    }

    public f.m.c.g c() {
        return this.c;
    }

    public f.m.c.g d() {
        return this.e;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return this.i;
    }

    public int g() {
        return this.f334f;
    }

    public int h() {
        return this.h;
    }

    public f.m.c.g i() {
        return this.b;
    }

    public f.m.c.g j() {
        return this.d;
    }

    public final void k(f.m.c.k.b bVar, f.m.c.g gVar, f.m.c.g gVar2, f.m.c.g gVar3, f.m.c.g gVar4) {
        this.a = bVar;
        this.b = gVar;
        this.c = gVar2;
        this.d = gVar3;
        this.e = gVar4;
        b();
    }

    public c(c cVar) {
        k(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e);
    }
}
