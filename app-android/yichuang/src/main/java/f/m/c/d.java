package f.m.c;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import f.m.c.p.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: MultiFormatReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d implements e {
    public Map<DecodeHintType, ?> a;
    public e[] b;

    @Override // f.m.c.e
    public f a(b bVar, Map<DecodeHintType, ?> map) {
        d(map);
        return b(bVar);
    }

    public final f b(b bVar) {
        e[] eVarArr = this.b;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                try {
                    return eVar.a(bVar, this.a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public f c(b bVar) {
        if (this.b == null) {
            d(null);
        }
        return b(bVar);
    }

    public void d(Map<DecodeHintType, ?> map) {
        this.a = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(BarcodeFormat.UPC_A) && !collection.contains(BarcodeFormat.UPC_E) && !collection.contains(BarcodeFormat.EAN_13) && !collection.contains(BarcodeFormat.EAN_8) && !collection.contains(BarcodeFormat.CODABAR) && !collection.contains(BarcodeFormat.CODE_39) && !collection.contains(BarcodeFormat.CODE_93) && !collection.contains(BarcodeFormat.CODE_128) && !collection.contains(BarcodeFormat.ITF) && !collection.contains(BarcodeFormat.RSS_14) && !collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new i(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new f.m.c.r.a());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new f.m.c.l.a());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new f.m.c.i.b());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new f.m.c.q.b());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new f.m.c.o.a());
            }
            if (z && z2) {
                arrayList.add(new i(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new i(map));
            }
            arrayList.add(new f.m.c.r.a());
            arrayList.add(new f.m.c.l.a());
            arrayList.add(new f.m.c.i.b());
            arrayList.add(new f.m.c.q.b());
            arrayList.add(new f.m.c.o.a());
            if (z2) {
                arrayList.add(new i(map));
            }
        }
        this.b = (e[]) arrayList.toArray(new e[arrayList.size()]);
    }

    @Override // f.m.c.e
    public void reset() {
        e[] eVarArr = this.b;
        if (eVarArr != null) {
            for (e eVar : eVarArr) {
                eVar.reset();
            }
        }
    }
}
