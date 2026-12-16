package f.b.a.u;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: ShapeTrimPathParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i0 {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"s", f.g.a.i.e.u, "o", "nm", "m", "hd"});

    public static ShapeTrimPath a(JsonReader jsonReader, f.b.a.d dVar) {
        String str = null;
        ShapeTrimPath.Type type = null;
        f.b.a.s.i.b bVar = null;
        f.b.a.s.i.b bVar2 = null;
        f.b.a.s.i.b bVar3 = null;
        boolean z = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                bVar = d.f(jsonReader, dVar, false);
            } else if (W == 1) {
                bVar2 = d.f(jsonReader, dVar, false);
            } else if (W == 2) {
                bVar3 = d.f(jsonReader, dVar, false);
            } else if (W == 3) {
                str = jsonReader.S();
            } else if (W == 4) {
                type = ShapeTrimPath.Type.forId(jsonReader.Q());
            } else if (W != 5) {
                jsonReader.Y();
            } else {
                z = jsonReader.O();
            }
        }
        return new ShapeTrimPath(str, type, bVar, bVar2, bVar3, z);
    }
}
