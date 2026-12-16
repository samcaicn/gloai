package f.m.c.l.b;

import com.google.zxing.ChecksumException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.datamatrix.decoder.DecodedBitStreamParser;

/* compiled from: Decoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c {
    public final f.m.c.k.m.c a = new f.m.c.k.m.c(f.m.c.k.m.a.m);

    public final void a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public f.m.c.k.d b(f.m.c.k.b bVar) {
        a aVar = new a(bVar);
        b[] b = b.b(aVar.c(), aVar.b());
        int i = 0;
        for (b bVar2 : b) {
            i += bVar2.c();
        }
        byte[] bArr = new byte[i];
        int length = b.length;
        for (int i2 = 0; i2 < length; i2++) {
            b bVar3 = b[i2];
            byte[] a = bVar3.a();
            int c = bVar3.c();
            a(a, c);
            for (int i3 = 0; i3 < c; i3++) {
                bArr[(i3 * length) + i2] = a[i3];
            }
        }
        return DecodedBitStreamParser.a(bArr);
    }
}
