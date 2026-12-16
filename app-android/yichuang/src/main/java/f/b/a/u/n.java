package f.b.a.u;

import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* compiled from: GradientStrokeParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"nm", "g", "o", "t", "s", f.g.a.i.e.u, "w", "lc", "lj", "ml", "hd", "d"});
    public static final JsonReader.a b = JsonReader.a.a(new String[]{"p", "k"});

    /* renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f766c = JsonReader.a.a(new String[]{"n", "v"});

    public static f.b.a.s.j.e a(JsonReader jsonReader, f.b.a.d dVar) {
        f.b.a.s.i.c cVar;
        ArrayList arrayList = new ArrayList();
        String str = null;
        GradientType gradientType = null;
        f.b.a.s.i.c cVar2 = null;
        f.b.a.s.i.d dVar2 = null;
        f.b.a.s.i.f fVar = null;
        f.b.a.s.i.f fVar2 = null;
        f.b.a.s.i.b bVar = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        float f2 = 0.0f;
        f.b.a.s.i.b bVar2 = null;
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
                        if (W != 0) {
                            cVar = cVar2;
                            if (W != 1) {
                                jsonReader.X();
                                jsonReader.Y();
                            } else {
                                cVar2 = d.g(jsonReader, dVar, i);
                            }
                        } else {
                            cVar = cVar2;
                            i = jsonReader.Q();
                        }
                        cVar2 = cVar;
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
                    bVar = d.e(jsonReader, dVar);
                    break;
                case 7:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.Q() - 1];
                    break;
                case 8:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.Q() - 1];
                    break;
                case 9:
                    f2 = (float) jsonReader.P();
                    break;
                case 10:
                    z = jsonReader.O();
                    break;
                case 11:
                    jsonReader.c();
                    while (jsonReader.N()) {
                        jsonReader.d();
                        String str2 = null;
                        f.b.a.s.i.b bVar3 = null;
                        while (jsonReader.N()) {
                            int W2 = jsonReader.W(f766c);
                            if (W2 != 0) {
                                f.b.a.s.i.b bVar4 = bVar2;
                                if (W2 != 1) {
                                    jsonReader.X();
                                    jsonReader.Y();
                                } else {
                                    bVar3 = d.e(jsonReader, dVar);
                                }
                                bVar2 = bVar4;
                            } else {
                                str2 = jsonReader.S();
                            }
                        }
                        f.b.a.s.i.b bVar5 = bVar2;
                        jsonReader.L();
                        if (str2.equals("o")) {
                            bVar2 = bVar3;
                        } else {
                            if (str2.equals("d") || str2.equals("g")) {
                                dVar.t(true);
                                arrayList.add(bVar3);
                            }
                            bVar2 = bVar5;
                        }
                    }
                    f.b.a.s.i.b bVar6 = bVar2;
                    jsonReader.K();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    bVar2 = bVar6;
                    break;
                default:
                    jsonReader.X();
                    jsonReader.Y();
                    break;
            }
        }
        return new f.b.a.s.j.e(str, gradientType, cVar2, dVar2, fVar, fVar2, bVar, lineCapType, lineJoinType, f2, arrayList, bVar2, z);
    }
}
