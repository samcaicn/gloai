package f.a0.a.m$b;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public int a;
    public boolean b;
    public b c;
    public int[] d;

    /* renamed from: f, reason: collision with root package name */
    public f f44f;
    public boolean e = false;

    /* renamed from: g, reason: collision with root package name */
    public final c f45g = new c();

    /* renamed from: h, reason: collision with root package name */
    public int f46h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f47i = 1;

    /* renamed from: j, reason: collision with root package name */
    public int f48j = 2;

    /* renamed from: k, reason: collision with root package name */
    public int f49k = 3;

    /* renamed from: l, reason: collision with root package name */
    public int f50l = 4;

    public a() {
        f();
    }

    public final String a(int i2) {
        int i3 = this.d[h(i2) + 1];
        return i3 == -1 ? "" : this.f44f.b(i3);
    }

    public final void b() {
        if (this.e) {
            this.e = false;
            b bVar = this.c;
            InputStream inputStream = bVar.a;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                bVar.b(null);
            }
            this.f44f = null;
            this.c = null;
            c cVar = this.f45g;
            cVar.b = 0;
            cVar.c = 0;
            f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0221, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r1 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0108, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r1 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int c() {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a0.a.m$b.a.c():int");
    }

    public final int d(int i2) {
        return this.d[h(i2) + 3];
    }

    public final int e(int i2) {
        return this.d[h(i2) + 4];
    }

    public final void f() {
        this.d = null;
        this.a = -1;
    }

    public final String g(int i2) {
        int h2 = h(i2);
        int[] iArr = this.d;
        if (iArr[h2 + 3] != 3) {
            return "";
        }
        return this.f44f.b(iArr[h2 + 2]);
    }

    public final int h(int i2) {
        if (this.a == 2) {
            int i3 = i2 * 5;
            if (i3 < this.d.length) {
                return i3;
            }
            throw new IndexOutOfBoundsException("Invalid attribute index (" + i2 + ").");
        }
        throw new IndexOutOfBoundsException("Current event is not START_TAG.");
    }
}
