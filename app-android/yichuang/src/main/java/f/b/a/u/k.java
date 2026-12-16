package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: FontParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"fFamily", "fName", "fStyle", "ascent"});

    public static f.b.a.s.b a(JsonReader jsonReader) {
        jsonReader.d();
        String str = null;
        String str2 = null;
        String str3 = null;
        float f2 = 0.0f;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                str = jsonReader.S();
            } else if (W == 1) {
                str2 = jsonReader.S();
            } else if (W == 2) {
                str3 = jsonReader.S();
            } else if (W != 3) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                f2 = (float) jsonReader.P();
            }
        }
        jsonReader.L();
        return new f.b.a.s.b(str, str2, str3, f2);
    }
}
