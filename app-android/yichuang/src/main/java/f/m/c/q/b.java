package f.m.c.q;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import f.m.c.e;
import f.m.c.f;
import f.m.c.g;
import f.m.c.k.d;
import f.m.c.q.d.i;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: PDF417Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b implements e {
    public static f[] b(f.m.c.b bVar, Map<DecodeHintType, ?> map, boolean z) {
        ArrayList arrayList = new ArrayList();
        f.m.c.q.e.b b = f.m.c.q.e.a.b(bVar, map, z);
        for (g[] gVarArr : b.b()) {
            d i = i.i(b.a(), gVarArr[4], gVarArr[5], gVarArr[6], gVarArr[7], e(gVarArr), c(gVarArr));
            f fVar = new f(i.h(), i.e(), gVarArr, BarcodeFormat.PDF_417);
            fVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, i.b());
            c cVar = (c) i.d();
            if (cVar != null) {
                fVar.h(ResultMetadataType.PDF417_EXTRA_METADATA, cVar);
            }
            arrayList.add(fVar);
        }
        return (f[]) arrayList.toArray(new f[arrayList.size()]);
    }

    public static int c(g[] gVarArr) {
        return Math.max(Math.max(d(gVarArr[0], gVarArr[4]), (d(gVarArr[6], gVarArr[2]) * 17) / 18), Math.max(d(gVarArr[1], gVarArr[5]), (d(gVarArr[7], gVarArr[3]) * 17) / 18));
    }

    public static int d(g gVar, g gVar2) {
        if (gVar == null || gVar2 == null) {
            return 0;
        }
        return (int) Math.abs(gVar.c() - gVar2.c());
    }

    public static int e(g[] gVarArr) {
        return Math.min(Math.min(f(gVarArr[0], gVarArr[4]), (f(gVarArr[6], gVarArr[2]) * 17) / 18), Math.min(f(gVarArr[1], gVarArr[5]), (f(gVarArr[7], gVarArr[3]) * 17) / 18));
    }

    public static int f(g gVar, g gVar2) {
        if (gVar == null || gVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(gVar.c() - gVar2.c());
    }

    @Override // f.m.c.e
    public f a(f.m.c.b bVar, Map<DecodeHintType, ?> map) {
        f[] b = b(bVar, map, false);
        if (b != null && b.length != 0 && b[0] != null) {
            return b[0];
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // f.m.c.e
    public void reset() {
    }
}
