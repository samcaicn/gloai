package f.b.a.u;

import android.graphics.PointF;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: PolystarShapeParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class z {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd"});

    public static PolystarShape a(JsonReader jsonReader, f.b.a.d dVar) {
        String str = null;
        PolystarShape.Type type = null;
        f.b.a.s.i.b bVar = null;
        f.b.a.s.i.m<PointF, PointF> mVar = null;
        f.b.a.s.i.b bVar2 = null;
        f.b.a.s.i.b bVar3 = null;
        f.b.a.s.i.b bVar4 = null;
        f.b.a.s.i.b bVar5 = null;
        f.b.a.s.i.b bVar6 = null;
        boolean z = false;
        while (jsonReader.N()) {
            switch (jsonReader.W(a)) {
                case 0:
                    str = jsonReader.S();
                    break;
                case 1:
                    type = PolystarShape.Type.forValue(jsonReader.Q());
                    break;
                case 2:
                    bVar = d.f(jsonReader, dVar, false);
                    break;
                case 3:
                    mVar = a.b(jsonReader, dVar);
                    break;
                case 4:
                    bVar2 = d.f(jsonReader, dVar, false);
                    break;
                case 5:
                    bVar4 = d.e(jsonReader, dVar);
                    break;
                case 6:
                    bVar6 = d.f(jsonReader, dVar, false);
                    break;
                case 7:
                    bVar3 = d.e(jsonReader, dVar);
                    break;
                case 8:
                    bVar5 = d.f(jsonReader, dVar, false);
                    break;
                case 9:
                    z = jsonReader.O();
                    break;
                default:
                    jsonReader.X();
                    jsonReader.Y();
                    break;
            }
        }
        return new PolystarShape(str, type, bVar, mVar, bVar2, bVar3, bVar4, bVar5, bVar6, z);
    }
}
