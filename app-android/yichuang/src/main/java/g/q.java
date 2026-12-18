package g;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SegmentedByteString.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class q extends f {

    /* renamed from: f, reason: collision with root package name */
    final transient byte[][] f1634f;

    /* renamed from: g, reason: collision with root package name */
    final transient int[] f1635g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(c cVar, int i) {
        super(null);
        u.a(cVar.b, 0L, i);
        o oVar = cVar.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (oVar.c == oVar.b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += oVar.c - oVar.b;
            i4++;
            oVar = oVar.f1632f;
        }
        this.f1634f = new byte[i4];
        this.f1635g = new int[i4 * 2];
        o oVar2 = cVar.a;
        int i5 = 0;
        while (i2 < i) {
            this.f1634f[i5] = oVar2.a;
            i2 += oVar2.c - oVar2.b;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.f1635g;
            iArr[i5] = i2;
            iArr[this.f1634f.length + i5] = oVar2.b;
            oVar2.f1630d = true;
            i5++;
            oVar2 = oVar2.f1632f;
        }
    }

    @Override // g.f
    public String a() {
        return i().a();
    }

    @Override // g.f
    public String b() {
        return i().b();
    }

    @Override // g.f
    public String e() {
        return i().e();
    }

    @Override // g.f
    public f f() {
        return i().f();
    }

    @Override // g.f
    public f c() {
        return i().c();
    }

    @Override // g.f
    public f d() {
        return i().d();
    }

    @Override // g.f
    public f a(int i, int i2) {
        return i().a(i, i2);
    }

    @Override // g.f
    public byte a(int i) {
        u.a(this.f1635g[this.f1634f.length - 1], i, 1L);
        int b = b(i);
        int i2 = b == 0 ? 0 : this.f1635g[b - 1];
        int[] iArr = this.f1635g;
        byte[][] bArr = this.f1634f;
        return bArr[b][(i - i2) + iArr[bArr.length + b]];
    }

    private int b(int i) {
        int binarySearch = Arrays.binarySearch(this.f1635g, 0, this.f1634f.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // g.f
    public int g() {
        return this.f1635g[this.f1634f.length - 1];
    }

    @Override // g.f
    public byte[] h() {
        int[] iArr = this.f1635g;
        byte[][] bArr = this.f1634f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.f1635g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f1634f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // g.f
    public void a(c cVar) {
        int length = this.f1634f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.f1635g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            o oVar = new o(this.f1634f[i], i3, (i3 + i4) - i2, true, false);
            if (cVar.a == null) {
                oVar.f1633g = oVar;
                oVar.f1632f = oVar;
                cVar.a = oVar;
            } else {
                cVar.a.f1633g.a(oVar);
            }
            i++;
            i2 = i4;
        }
        cVar.b += i2;
    }

    @Override // g.f
    public boolean a(int i, f fVar, int i2, int i3) {
        if (i < 0 || i > g() - i3) {
            return false;
        }
        int b = b(i);
        while (i3 > 0) {
            int i4 = b == 0 ? 0 : this.f1635g[b - 1];
            int min = Math.min(i3, ((this.f1635g[b] - i4) + i4) - i);
            int[] iArr = this.f1635g;
            byte[][] bArr = this.f1634f;
            if (!fVar.a(i2, bArr[b], (i - i4) + iArr[bArr.length + b], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            b++;
        }
        return true;
    }

    @Override // g.f
    public boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > g() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int b = b(i);
        while (i3 > 0) {
            int i4 = b == 0 ? 0 : this.f1635g[b - 1];
            int min = Math.min(i3, ((this.f1635g[b] - i4) + i4) - i);
            int[] iArr = this.f1635g;
            byte[][] bArr2 = this.f1634f;
            if (!u.a(bArr2[b], (i - i4) + iArr[bArr2.length + b], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            b++;
        }
        return true;
    }

    private f i() {
        return new f(h());
    }

    @Override // g.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(obj, glide.class) && ((f) ZeusTransformUtils.preCheckCast(obj, glide.class, "com.byted.broadcast.lite")).g() == g() && a(0, (f) ZeusTransformUtils.preCheckCast(obj, glide.class, "com.byted.broadcast.lite"), 0, g());
    }

    @Override // g.f
    public int hashCode() {
        int i = this.f1625d;
        if (i != 0) {
            return i;
        }
        int length = this.f1634f.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.f1634f[i2];
            int[] iArr = this.f1635g;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.f1625d = i4;
        return i4;
    }

    @Override // g.f
    public String toString() {
        return i().toString();
    }
}
