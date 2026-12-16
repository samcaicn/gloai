package f.m.c.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* compiled from: EAN13Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e extends p {
    public static final int[] i = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public final int[] h = new int[4];

    public static void q(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < 10; i3++) {
            if (i2 == i[i3]) {
                sb.insert(0, (char) (i3 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // f.m.c.p.p
    public int k(f.m.c.k.a aVar, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int l = aVar.l();
        int i2 = iArr[1];
        int i3 = 0;
        for (int i4 = 0; i4 < 6 && i2 < l; i4++) {
            int i5 = p.i(aVar, iArr2, i2, p.g);
            sb.append((char) ((i5 % 10) + 48));
            for (int i6 : iArr2) {
                i2 += i6;
            }
            if (i5 >= 10) {
                i3 |= 1 << (5 - i4);
            }
        }
        q(sb, i3);
        int i7 = p.m(aVar, i2, true, p.e)[1];
        for (int i8 = 0; i8 < 6 && i7 < l; i8++) {
            sb.append((char) (p.i(aVar, iArr2, i7, p.f332f) + 48));
            for (int i9 : iArr2) {
                i7 += i9;
            }
        }
        return i7;
    }

    @Override // f.m.c.p.p
    public BarcodeFormat p() {
        return BarcodeFormat.EAN_13;
    }
}
