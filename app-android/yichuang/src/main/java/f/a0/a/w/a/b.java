package f.a0.a.w.a;

import java.io.IOException;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public final h a;
    public final byte[] b;
    public g e;

    /* renamed from: g, reason: collision with root package name */
    public int[] f57g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f59i;

    /* renamed from: j, reason: collision with root package name */
    public int f60j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f61k;

    /* renamed from: l, reason: collision with root package name */
    public int f62l;
    public HashMap<Integer, Integer> c = new HashMap<>();
    public boolean d = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f56f = false;

    /* renamed from: h, reason: collision with root package name */
    public final a f58h = new a();

    /* renamed from: m, reason: collision with root package name */
    public int f63m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f64n = 1;

    /* renamed from: o, reason: collision with root package name */
    public int f65o = 2;

    /* renamed from: p, reason: collision with root package name */
    public int f66p = 3;

    /* renamed from: q, reason: collision with root package name */
    public int f67q = 4;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {
        public int[] a = new int[32];
        public int b;
        public int c;

        public final void a() {
            b();
            int i2 = this.b;
            int[] iArr = this.a;
            iArr[i2] = 0;
            iArr[i2 + 1] = 0;
            this.b = i2 + 2;
            this.c++;
        }

        public final void b() {
            int[] iArr = this.a;
            int length = iArr.length;
            int i2 = this.b;
            int i3 = length - i2;
            if (i3 > 2) {
                return;
            }
            int[] iArr2 = new int[(iArr.length + i3) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.a = iArr2;
        }
    }

    public b(byte[] bArr, h hVar) {
        this.a = hVar;
        this.b = bArr;
        c();
    }

    public final void a() {
        if (this.f56f) {
            this.f56f = false;
            this.e = null;
            this.f57g = null;
            a aVar = this.f58h;
            aVar.b = 0;
            aVar.c = 0;
            c();
        }
    }

    public final int b() {
        if (this.e != null) {
            try {
                d();
                return this.f60j;
            } catch (IOException e) {
                a();
                throw e;
            }
        }
        throw new RuntimeException("Parser is not opened.");
    }

    public final void c() {
        this.f60j = -1;
        this.f61k = null;
        this.f62l = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0296, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r6 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x012b, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r6 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a0.a.w.a.b.d():void");
    }
}
