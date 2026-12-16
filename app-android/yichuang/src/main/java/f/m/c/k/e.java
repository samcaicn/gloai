package f.m.c.k;

import com.google.zxing.NotFoundException;

/* compiled from: DefaultGridSampler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e extends h {
    @Override // f.m.c.k.h
    public b c(b bVar, int i, int i2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return d(bVar, i, i2, j.b(f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17));
    }

    @Override // f.m.c.k.h
    public b d(b bVar, int i, int i2, j jVar) {
        if (i > 0 && i2 > 0) {
            b bVar2 = new b(i, i2);
            int i3 = i * 2;
            float[] fArr = new float[i3];
            for (int i4 = 0; i4 < i2; i4++) {
                float f2 = i4 + 0.5f;
                for (int i5 = 0; i5 < i3; i5 += 2) {
                    fArr[i5] = (i5 / 2) + 0.5f;
                    fArr[i5 + 1] = f2;
                }
                jVar.f(fArr);
                h.a(bVar, fArr);
                for (int i6 = 0; i6 < i3; i6 += 2) {
                    try {
                        if (bVar.e((int) fArr[i6], (int) fArr[i6 + 1])) {
                            bVar2.m(i6 / 2, i4);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
