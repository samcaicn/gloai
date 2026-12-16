package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.faceunity.param.CartoonFilterParam;
import java.util.ArrayList;

/* compiled from: FontCharacterParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"ch", "size", "w", CartoonFilterParam.STYLE, "fFamily", "data"});
    public static final JsonReader.a b = JsonReader.a.a(new String[]{"shapes"});

    public static f.b.a.s.c a(JsonReader jsonReader, f.b.a.d dVar) {
        ArrayList arrayList = new ArrayList();
        jsonReader.d();
        String str = null;
        String str2 = null;
        double d2 = 0.0d;
        double d3 = 0.0d;
        char c2 = 0;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                c2 = jsonReader.S().charAt(0);
            } else if (W == 1) {
                d2 = jsonReader.P();
            } else if (W == 2) {
                d3 = jsonReader.P();
            } else if (W == 3) {
                str = jsonReader.S();
            } else if (W == 4) {
                str2 = jsonReader.S();
            } else if (W != 5) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                jsonReader.d();
                while (jsonReader.N()) {
                    if (jsonReader.W(b) != 0) {
                        jsonReader.X();
                        jsonReader.Y();
                    } else {
                        jsonReader.c();
                        while (jsonReader.N()) {
                            arrayList.add((f.b.a.s.j.j) g.a(jsonReader, dVar));
                        }
                        jsonReader.K();
                    }
                }
                jsonReader.L();
            }
        }
        jsonReader.L();
        return new f.b.a.s.c(arrayList, c2, d2, d3, str, str2);
    }
}
