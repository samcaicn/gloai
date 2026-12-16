package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: AnimatableTextPropertiesParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"a"});
    public static JsonReader.a b = JsonReader.a.a(new String[]{"fc", "sc", "sw", "t"});

    public static f.b.a.s.i.k a(JsonReader jsonReader, f.b.a.d dVar) {
        jsonReader.d();
        f.b.a.s.i.k kVar = null;
        while (jsonReader.N()) {
            if (jsonReader.W(a) != 0) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                kVar = b(jsonReader, dVar);
            }
        }
        jsonReader.L();
        return kVar == null ? new f.b.a.s.i.k(null, null, null, null) : kVar;
    }

    public static f.b.a.s.i.k b(JsonReader jsonReader, f.b.a.d dVar) {
        jsonReader.d();
        f.b.a.s.i.a aVar = null;
        f.b.a.s.i.a aVar2 = null;
        f.b.a.s.i.b bVar = null;
        f.b.a.s.i.b bVar2 = null;
        while (jsonReader.N()) {
            int W = jsonReader.W(b);
            if (W == 0) {
                aVar = d.c(jsonReader, dVar);
            } else if (W == 1) {
                aVar2 = d.c(jsonReader, dVar);
            } else if (W == 2) {
                bVar = d.e(jsonReader, dVar);
            } else if (W != 3) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                bVar2 = d.e(jsonReader, dVar);
            }
        }
        jsonReader.L();
        return new f.b.a.s.i.k(aVar, aVar2, bVar, bVar2);
    }
}
