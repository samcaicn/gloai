package f.b.a.u;

import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* compiled from: ShapeStrokeParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h0 {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d"});
    public static final JsonReader.a b = JsonReader.a.a(new String[]{"n", "v"});

    public static ShapeStroke a(JsonReader jsonReader, f.b.a.d dVar) {
        char c2;
        ArrayList arrayList = new ArrayList();
        String str = null;
        f.b.a.s.i.b bVar = null;
        f.b.a.s.i.a aVar = null;
        f.b.a.s.i.d dVar2 = null;
        f.b.a.s.i.b bVar2 = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float f2 = 0.0f;
        boolean z = false;
        while (jsonReader.N()) {
            switch (jsonReader.W(a)) {
                case 0:
                    str = jsonReader.S();
                    break;
                case 1:
                    aVar = d.c(jsonReader, dVar);
                    break;
                case 2:
                    bVar2 = d.e(jsonReader, dVar);
                    break;
                case 3:
                    dVar2 = d.h(jsonReader, dVar);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.Q() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.Q() - 1];
                    break;
                case 6:
                    f2 = (float) jsonReader.P();
                    break;
                case 7:
                    z = jsonReader.O();
                    break;
                case 8:
                    jsonReader.c();
                    while (jsonReader.N()) {
                        jsonReader.d();
                        String str2 = null;
                        f.b.a.s.i.b bVar3 = null;
                        while (jsonReader.N()) {
                            int W = jsonReader.W(b);
                            if (W == 0) {
                                str2 = jsonReader.S();
                            } else if (W != 1) {
                                jsonReader.X();
                                jsonReader.Y();
                            } else {
                                bVar3 = d.e(jsonReader, dVar);
                            }
                        }
                        jsonReader.L();
                        str2.hashCode();
                        switch (str2.hashCode()) {
                            case 100:
                                if (str2.equals("d")) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                            case 103:
                                if (str2.equals("g")) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                            case 111:
                                if (str2.equals("o")) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                        }
                        c2 = 65535;
                        switch (c2) {
                            case 0:
                            case 1:
                                dVar.t(true);
                                arrayList.add(bVar3);
                                break;
                            case 2:
                                bVar = bVar3;
                                break;
                        }
                    }
                    jsonReader.K();
                    if (arrayList.size() != 1) {
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    jsonReader.Y();
                    break;
            }
        }
        return new ShapeStroke(str, bVar, arrayList, aVar, dVar2, bVar2, lineCapType, lineJoinType, f2, z);
    }
}
