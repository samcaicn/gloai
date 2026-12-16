package f.b.a.u;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* compiled from: AnimatablePathValueParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"k", "x", "y"});

    public static f.b.a.s.i.e a(JsonReader jsonReader, f.b.a.d dVar) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.U() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.c();
            while (jsonReader.N()) {
                arrayList.add(w.a(jsonReader, dVar));
            }
            jsonReader.K();
            r.b(arrayList);
        } else {
            arrayList.add(new f.b.a.w.a(p.e(jsonReader, f.b.a.v.h.e())));
        }
        return new f.b.a.s.i.e(arrayList);
    }

    public static f.b.a.s.i.m<PointF, PointF> b(JsonReader jsonReader, f.b.a.d dVar) {
        jsonReader.d();
        f.b.a.s.i.e eVar = null;
        f.b.a.s.i.b bVar = null;
        f.b.a.s.i.b bVar2 = null;
        boolean z = false;
        while (jsonReader.U() != JsonReader.Token.END_OBJECT) {
            int W = jsonReader.W(a);
            if (W == 0) {
                eVar = a(jsonReader, dVar);
            } else if (W != 1) {
                if (W != 2) {
                    jsonReader.X();
                    jsonReader.Y();
                } else if (jsonReader.U() == JsonReader.Token.STRING) {
                    jsonReader.Y();
                    z = true;
                } else {
                    bVar2 = d.e(jsonReader, dVar);
                }
            } else if (jsonReader.U() == JsonReader.Token.STRING) {
                jsonReader.Y();
                z = true;
            } else {
                bVar = d.e(jsonReader, dVar);
            }
        }
        jsonReader.L();
        if (z) {
            dVar.a("Lottie doesn't support expressions.");
        }
        return eVar != null ? eVar : new f.b.a.s.i.i(bVar, bVar2);
    }
}
