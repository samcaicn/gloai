package f.m.c.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import java.util.Map;

/* compiled from: UPCAReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class l extends p {
    public final p h = new e();

    public static f.m.c.f q(f.m.c.f fVar) {
        String f2 = fVar.f();
        if (f2.charAt(0) == '0') {
            return new f.m.c.f(f2.substring(1), null, fVar.e(), BarcodeFormat.UPC_A);
        }
        throw FormatException.getFormatInstance();
    }

    @Override // f.m.c.p.k, f.m.c.e
    public f.m.c.f a(f.m.c.b bVar, Map<DecodeHintType, ?> map) {
        return q(this.h.a(bVar, map));
    }

    @Override // f.m.c.p.p, f.m.c.p.k
    public f.m.c.f b(int i, f.m.c.k.a aVar, Map<DecodeHintType, ?> map) {
        return q(this.h.b(i, aVar, map));
    }

    @Override // f.m.c.p.p
    public int k(f.m.c.k.a aVar, int[] iArr, StringBuilder sb) {
        return this.h.k(aVar, iArr, sb);
    }

    @Override // f.m.c.p.p
    public f.m.c.f l(int i, f.m.c.k.a aVar, int[] iArr, Map<DecodeHintType, ?> map) {
        return q(this.h.l(i, aVar, iArr, map));
    }

    @Override // f.m.c.p.p
    public BarcodeFormat p() {
        return BarcodeFormat.UPC_A;
    }
}
