package f.m.c.l;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.datamatrix.detector.Detector;
import f.m.c.e;
import f.m.c.f;
import f.m.c.g;
import f.m.c.k.b;
import f.m.c.k.d;
import f.m.c.l.b.c;
import java.util.List;
import java.util.Map;

/* compiled from: DataMatrixReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a implements e {
    public static final g[] b = new g[0];
    public final c a = new c();

    public static b b(b bVar) {
        int[] j = bVar.j();
        int[] f2 = bVar.f();
        if (j != null && f2 != null) {
            int c = c(j, bVar);
            int i = j[1];
            int i2 = f2[1];
            int i3 = j[0];
            int i4 = ((f2[0] - i3) + 1) / c;
            int i5 = ((i2 - i) + 1) / c;
            if (i4 > 0 && i5 > 0) {
                int i6 = c / 2;
                int i7 = i + i6;
                int i8 = i3 + i6;
                b bVar2 = new b(i4, i5);
                for (int i9 = 0; i9 < i5; i9++) {
                    int i10 = (i9 * c) + i7;
                    for (int i11 = 0; i11 < i4; i11++) {
                        if (bVar.e((i11 * c) + i8, i10)) {
                            bVar2.m(i11, i9);
                        }
                    }
                }
                return bVar2;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int c(int[] iArr, b bVar) {
        int k = bVar.k();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < k && bVar.e(i, i2)) {
            i++;
        }
        if (i != k) {
            int i3 = i - iArr[0];
            if (i3 != 0) {
                return i3;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // f.m.c.e
    public f a(f.m.c.b bVar, Map<DecodeHintType, ?> map) {
        g[] b2;
        d dVar;
        if (map != null && map.containsKey(DecodeHintType.PURE_BARCODE)) {
            dVar = this.a.b(b(bVar.a()));
            b2 = b;
        } else {
            f.m.c.k.f c = new Detector(bVar.a()).c();
            d b3 = this.a.b(c.a());
            b2 = c.b();
            dVar = b3;
        }
        f fVar = new f(dVar.h(), dVar.e(), b2, BarcodeFormat.DATA_MATRIX);
        List<byte[]> a = dVar.a();
        if (a != null) {
            fVar.h(ResultMetadataType.BYTE_SEGMENTS, a);
        }
        String b4 = dVar.b();
        if (b4 != null) {
            fVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, b4);
        }
        return fVar;
    }

    @Override // f.m.c.e
    public void reset() {
    }
}
