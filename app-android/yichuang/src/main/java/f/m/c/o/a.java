package f.m.c.o;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import f.m.c.e;
import f.m.c.f;
import f.m.c.g;
import f.m.c.k.b;
import f.m.c.k.d;
import f.m.c.o.b.c;
import java.util.Map;

/* compiled from: MaxiCodeReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a implements e {
    public static final g[] b = new g[0];
    public final c a = new c();

    public static b b(b bVar) {
        int[] g = bVar.g();
        if (g != null) {
            int i = g[0];
            int i2 = g[1];
            int i3 = g[2];
            int i4 = g[3];
            b bVar2 = new b(30, 33);
            for (int i5 = 0; i5 < 33; i5++) {
                int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
                for (int i7 = 0; i7 < 30; i7++) {
                    if (bVar.e(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                        bVar2.m(i7, i5);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // f.m.c.e
    public f a(f.m.c.b bVar, Map<DecodeHintType, ?> map) {
        if (map != null && map.containsKey(DecodeHintType.PURE_BARCODE)) {
            d b2 = this.a.b(b(bVar.a()), map);
            f fVar = new f(b2.h(), b2.e(), b, BarcodeFormat.MAXICODE);
            String b3 = b2.b();
            if (b3 != null) {
                fVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, b3);
            }
            return fVar;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // f.m.c.e
    public void reset() {
    }
}
