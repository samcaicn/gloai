package n.a.a.b.e;

import java.util.Objects;

/* compiled from: PBKDF2Engine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {
    public c a;
    public d b = null;

    public b(c cVar) {
        this.a = cVar;
    }

    public void a(byte[] bArr, int i2, int i3) {
        bArr[i2 + 0] = (byte) (i3 / 16777216);
        bArr[i2 + 1] = (byte) (i3 / 65536);
        bArr[i2 + 2] = (byte) (i3 / 256);
        bArr[i2 + 3] = (byte) i3;
    }

    public byte[] b(d dVar, byte[] bArr, int i2, int i3) {
        byte[] bArr2 = bArr == null ? new byte[0] : bArr;
        int b = dVar.b();
        int e = e(i3, b);
        int i4 = i3 - ((e - 1) * b);
        byte[] bArr3 = new byte[e * b];
        int i5 = 0;
        for (int i6 = 1; i6 <= e; i6++) {
            c(bArr3, i5, dVar, bArr2, i2, i6);
            i5 += b;
        }
        if (i4 >= b) {
            return bArr3;
        }
        byte[] bArr4 = new byte[i3];
        System.arraycopy(bArr3, 0, bArr4, 0, i3);
        return bArr4;
    }

    public void c(byte[] bArr, int i2, d dVar, byte[] bArr2, int i3, int i4) {
        int b = dVar.b();
        byte[] bArr3 = new byte[b];
        byte[] bArr4 = new byte[bArr2.length + 4];
        System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
        a(bArr4, bArr2.length, i4);
        for (int i5 = 0; i5 < i3; i5++) {
            bArr4 = dVar.a(bArr4);
            g(bArr3, bArr4);
        }
        System.arraycopy(bArr3, 0, bArr, i2, b);
    }

    public void d(byte[] bArr) {
        if (this.b == null) {
            this.b = new a(this.a.a());
        }
        this.b.c(bArr);
    }

    public int e(int i2, int i3) {
        return (i2 / i3) + (i2 % i3 > 0 ? 1 : 0);
    }

    public byte[] f(char[] cArr, int i2) {
        Objects.requireNonNull(cArr);
        d(n.a.a.g.d.c(cArr));
        if (i2 == 0) {
            i2 = this.b.b();
        }
        return b(this.b, this.a.c(), this.a.b(), i2);
    }

    public void g(byte[] bArr, byte[] bArr2) {
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2]);
        }
    }
}
