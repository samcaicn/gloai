package f.m.c.p;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: OneDReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class k implements f.m.c.e {
    public static float d(int[] iArr, int[] iArr2, float f2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f3 = i;
        float f4 = f3 / i2;
        float f5 = f2 * f4;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f7 = iArr2[i4] * f4;
            float f8 = iArr[i4];
            float f9 = f8 > f7 ? f8 - f7 : f7 - f8;
            if (f9 > f5) {
                return Float.POSITIVE_INFINITY;
            }
            f6 += f9;
        }
        return f6 / f3;
    }

    public static void e(f.m.c.k.a aVar, int i, int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int l = aVar.l();
        if (i < l) {
            boolean z = !aVar.h(i);
            while (i < l) {
                if (!(aVar.h(i) ^ z)) {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    iArr[i2] = 1;
                    z = !z;
                } else {
                    iArr[i2] = iArr[i2] + 1;
                }
                i++;
            }
            if (i2 != length) {
                if (i2 != length - 1 || i != l) {
                    throw NotFoundException.getNotFoundInstance();
                }
                return;
            }
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static void f(f.m.c.k.a aVar, int i, int[] iArr) {
        int length = iArr.length;
        boolean h = aVar.h(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.h(i) != h) {
                length--;
                h = !h;
            }
        }
        if (length < 0) {
            e(aVar, i + 1, iArr);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // f.m.c.e
    public f.m.c.f a(f.m.c.b bVar, Map<DecodeHintType, ?> map) {
        try {
            return c(bVar, map);
        } catch (NotFoundException e) {
            if ((map != null && map.containsKey(DecodeHintType.TRY_HARDER)) && bVar.e()) {
                bVar.f();
                throw null;
            }
            throw e;
        }
    }

    public abstract f.m.c.f b(int i, f.m.c.k.a aVar, Map<DecodeHintType, ?> map);

    /* JADX WARN: Removed duplicated region for block: B:36:0x007d A[Catch: ReaderException -> 0x00c6, TryCatch #0 {ReaderException -> 0x00c6, blocks: (B:34:0x0077, B:36:0x007d, B:38:0x008e), top: B:33:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f.m.c.f c(f.m.c.b r22, java.util.Map<com.google.zxing.DecodeHintType, ?> r23) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.m.c.p.k.c(f.m.c.b, java.util.Map):f.m.c.f");
    }

    @Override // f.m.c.e
    public void reset() {
    }
}
