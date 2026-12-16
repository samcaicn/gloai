package f.b.a.u;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: GradientFillParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"nm", "g", "o", "t", "s", f.g.a.i.e.u, "r", "hd"});
    public static final JsonReader.a b = JsonReader.a.a(new String[]{"p", "k"});

    public static f.b.a.s.j.d a(JsonReader jsonReader, f.b.a.d dVar) {
        Path.FillType fillType = Path.FillType.WINDING;
        String str = null;
        GradientType gradientType = null;
        f.b.a.s.i.c cVar = null;
        f.b.a.s.i.d dVar2 = null;
        f.b.a.s.i.f fVar = null;
        f.b.a.s.i.f fVar2 = null;
        boolean z = false;
        while (jsonReader.N()) {
            switch (jsonReader.W(a)) {
                case 0:
                    str = jsonReader.S();
                    break;
                case 1:
                    int i = -1;
                    jsonReader.d();
                    while (jsonReader.N()) {
                        int W = jsonReader.W(b);
                        if (W == 0) {
                            i = jsonReader.Q();
                        } else if (W != 1) {
                            jsonReader.X();
                            jsonReader.Y();
                        } else {
                            cVar = d.g(jsonReader, dVar, i);
                        }
                    }
                    jsonReader.L();
                    break;
                case 2:
                    dVar2 = d.h(jsonReader, dVar);
                    break;
                case 3:
                    gradientType = jsonReader.Q() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    fVar = d.i(jsonReader, dVar);
                    break;
                case 5:
                    fVar2 = d.i(jsonReader, dVar);
                    break;
                case 6:
                    fillType = jsonReader.Q() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    z = jsonReader.O();
                    break;
                default:
                    jsonReader.X();
                    jsonReader.Y();
                    break;
            }
        }
        return new f.b.a.s.j.d(str, gradientType, fillType, cVar, dVar2, fVar, fVar2, null, null, z);
    }
}
