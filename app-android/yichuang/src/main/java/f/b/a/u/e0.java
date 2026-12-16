package f.b.a.u;

import android.graphics.Path;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: ShapeFillParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e0 {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"nm", "c", "o", "fillEnabled", "r", "hd"});

    public static f.b.a.s.j.i a(JsonReader jsonReader, f.b.a.d dVar) {
        String str = null;
        f.b.a.s.i.a aVar = null;
        f.b.a.s.i.d dVar2 = null;
        int i = 1;
        boolean z = false;
        boolean z2 = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                str = jsonReader.S();
            } else if (W == 1) {
                aVar = d.c(jsonReader, dVar);
            } else if (W == 2) {
                dVar2 = d.h(jsonReader, dVar);
            } else if (W == 3) {
                z = jsonReader.O();
            } else if (W == 4) {
                i = jsonReader.Q();
            } else if (W != 5) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                z2 = jsonReader.O();
            }
        }
        return new f.b.a.s.j.i(str, z, i == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVar, dVar2, z2);
    }
}
