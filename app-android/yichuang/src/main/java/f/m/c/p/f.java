package f.m.c.p;

import com.google.zxing.BarcodeFormat;

/* compiled from: EAN8Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class f extends p {
    public final int[] h = new int[4];

    @Override // f.m.c.p.p
    public int k(f.m.c.k.a aVar, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int l = aVar.l();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < l; i2++) {
            sb.append((char) (p.i(aVar, iArr2, i, p.f332f) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = p.m(aVar, i, true, p.e)[1];
        for (int i5 = 0; i5 < 4 && i4 < l; i5++) {
            sb.append((char) (p.i(aVar, iArr2, i4, p.f332f) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // f.m.c.p.p
    public BarcodeFormat p() {
        return BarcodeFormat.EAN_8;
    }
}
