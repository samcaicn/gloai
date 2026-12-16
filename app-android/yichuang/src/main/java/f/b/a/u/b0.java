package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: RepeaterParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b0 {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"nm", "c", "o", "tr", "hd"});

    public static f.b.a.s.j.g a(JsonReader jsonReader, f.b.a.d dVar) {
        String str = null;
        f.b.a.s.i.b bVar = null;
        f.b.a.s.i.b bVar2 = null;
        f.b.a.s.i.l lVar = null;
        boolean z = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                str = jsonReader.S();
            } else if (W == 1) {
                bVar = d.f(jsonReader, dVar, false);
            } else if (W == 2) {
                bVar2 = d.f(jsonReader, dVar, false);
            } else if (W == 3) {
                lVar = c.g(jsonReader, dVar);
            } else if (W != 4) {
                jsonReader.Y();
            } else {
                z = jsonReader.O();
            }
        }
        return new f.b.a.s.j.g(str, bVar, bVar2, lVar, z);
    }
}
