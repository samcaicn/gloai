package glide.m_.c.r;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import glide.m_.c.e;
import glide.m_.c.f;
import glide.m_.c.g;
import glide.m_.c.r.c.d;
import glide.m_.c.r.d.c;
import java.util.List;
import java.util.Map;

/* compiled from: QRCodeReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a implements e {
    public static final g[] b = new g[0];
    public final d a = new d();

    public static glide.m_.c.k.b b(glide.m_.c.k.b bVar) {
        int[] j = bVar.j();
        int[] f2 = bVar.f();
        if (j != null && f2 != null) {
            float c = c(j, bVar);
            int i = j[1];
            int i2 = f2[1];
            int i3 = j[0];
            int i4 = f2[0];
            if (i3 < i4 && i < i2) {
                int i5 = i2 - i;
                if (i5 != i4 - i3 && (i4 = i3 + i5) >= bVar.k()) {
                    throw NotFoundException.getNotFoundInstance();
                }
                int round = Math.round(((i4 - i3) + 1) / c);
                int round2 = Math.round((i5 + 1) / c);
                if (round <= 0 || round2 <= 0) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (round2 == round) {
                    int i6 = (int) (c / 2.0f);
                    int i7 = i + i6;
                    int i8 = i3 + i6;
                    int i9 = (((int) ((round - 1) * c)) + i8) - i4;
                    if (i9 > 0) {
                        if (i9 > i6) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        i8 -= i9;
                    }
                    int i10 = (((int) ((round2 - 1) * c)) + i7) - i2;
                    if (i10 > 0) {
                        if (i10 > i6) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        i7 -= i10;
                    }
                    glide.m_.c.k.b bVar2 = new glide.m_.c.k.b(round, round2);
                    for (int i11 = 0; i11 < round2; i11++) {
                        int i12 = ((int) (i11 * c)) + i7;
                        for (int i13 = 0; i13 < round; i13++) {
                            if (bVar.e(((int) (i13 * c)) + i8, i12)) {
                                bVar2.m(i13, i11);
                            }
                        }
                    }
                    return bVar2;
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static float c(int[] iArr, glide.m_.c.k.b bVar) {
        int h = bVar.h();
        int k = bVar.k();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < k && i2 < h) {
            if (z != bVar.e(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i != k && i2 != h) {
            return (i - iArr[0]) / 7.0f;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // glide.m_.c.e
    public final f a(glide.m_.c.b bVar, Map<DecodeHintType, ?> map) {
        g[] b2;
        glide.m_.c.k.d dVar;
        if (map != null && map.containsKey(DecodeHintType.PURE_BARCODE)) {
            dVar = this.a.b(b(bVar.a()), map);
            b2 = b;
        } else {
            glide.m_.c.k.f e = new c(bVar.a()).e(map);
            glide.m_.c.k.d b3 = this.a.b(e.a(), map);
            b2 = e.b();
            dVar = b3;
        }
        if (dVar.d() instanceof glide.m_.c.r.c.f) {
            ((glide.m_.c.r.c.f) dVar.d()).a(b2);
        }
        f fVar = new f(dVar.h(), dVar.e(), b2, BarcodeFormat.QR_CODE);
        List<byte[]> a = dVar.a();
        if (a != null) {
            fVar.h(ResultMetadataType.BYTE_SEGMENTS, a);
        }
        String b4 = dVar.b();
        if (b4 != null) {
            fVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, b4);
        }
        if (dVar.i()) {
            fVar.h(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.g()));
            fVar.h(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.f()));
        }
        return fVar;
    }

    @Override // glide.m_.c.e
    public void reset() {
    }
}
