package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: KeyframesParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class r {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"k"});

    public static <T> List<f.b.a.w.a<T>> a(JsonReader jsonReader, f.b.a.d dVar, float f2, j0<T> j0Var) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.U() == JsonReader.Token.STRING) {
            dVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.d();
        while (jsonReader.N()) {
            if (jsonReader.W(a) != 0) {
                jsonReader.Y();
            } else if (jsonReader.U() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.c();
                if (jsonReader.U() == JsonReader.Token.NUMBER) {
                    arrayList.add(q.b(jsonReader, dVar, f2, j0Var, false));
                } else {
                    while (jsonReader.N()) {
                        arrayList.add(q.b(jsonReader, dVar, f2, j0Var, true));
                    }
                }
                jsonReader.K();
            } else {
                arrayList.add(q.b(jsonReader, dVar, f2, j0Var, false));
            }
        }
        jsonReader.L();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends f.b.a.w.a<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            f.b.a.w.a<T> aVar = list.get(i2);
            i2++;
            f.b.a.w.a<T> aVar2 = list.get(i2);
            aVar.f782f = Float.valueOf(aVar2.f781e);
            if (aVar.f779c == null && (t = aVar2.b) != null) {
                aVar.f779c = t;
                if (aVar instanceof f.b.a.q.c.h) {
                    ((f.b.a.q.c.h) aVar).i();
                }
            }
        }
        f.b.a.w.a<T> aVar3 = list.get(i);
        if ((aVar3.b == null || aVar3.f779c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
