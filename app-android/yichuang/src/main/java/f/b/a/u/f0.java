package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* compiled from: ShapeGroupParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f0 {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"nm", "hd", "it"});

    public static f.b.a.s.j.j a(JsonReader jsonReader, f.b.a.d dVar) {
        ArrayList arrayList = new ArrayList();
        String str = null;
        boolean z = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                str = jsonReader.S();
            } else if (W == 1) {
                z = jsonReader.O();
            } else if (W != 2) {
                jsonReader.Y();
            } else {
                jsonReader.c();
                while (jsonReader.N()) {
                    f.b.a.s.j.b a2 = g.a(jsonReader, dVar);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                jsonReader.K();
            }
        }
        return new f.b.a.s.j.j(str, arrayList, z);
    }
}
