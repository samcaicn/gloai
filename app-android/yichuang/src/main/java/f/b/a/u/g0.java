package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: ShapePathParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g0 {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"nm", "ind", "ks", "hd"});

    public static f.b.a.s.j.k a(JsonReader jsonReader, f.b.a.d dVar) {
        int i = 0;
        String str = null;
        f.b.a.s.i.h hVar = null;
        boolean z = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                str = jsonReader.S();
            } else if (W == 1) {
                i = jsonReader.Q();
            } else if (W == 2) {
                hVar = d.k(jsonReader, dVar);
            } else if (W != 3) {
                jsonReader.Y();
            } else {
                z = jsonReader.O();
            }
        }
        return new f.b.a.s.j.k(str, i, hVar, z);
    }
}
