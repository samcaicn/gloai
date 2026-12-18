package glide.b_.a.u;

import android.graphics.Color;
import android.graphics.Rect;
import cn.sharesdk.framework.InnerShareParams;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: LayerParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class s {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", InnerShareParams.SUBREDDIT, "st", "w", "h", "ip", "op", "tm", "cl", "hd"});
    public static final JsonReader.a b = JsonReader.a.a(new String[]{"d", "a"});

    /* renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f768c = JsonReader.a.a(new String[]{"nm"});

    public static Layer a(glide.b_.a.d dVar) {
        Rect b2 = dVar.b();
        return new Layer(Collections.emptyList(), dVar, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, (String) null, Collections.emptyList(), new glide.b_.a.s.i.l(), 0, 0, 0, 0.0f, 0.0f, b2.width(), b2.height(), (glide.b_.a.s.i.j) null, (glide.b_.a.s.i.k) null, Collections.emptyList(), Layer.MatteType.NONE, (glide.b_.a.s.i.b) null, false);
    }

    public static Layer b(JsonReader jsonReader, glide.b_.a.d dVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        jsonReader.d();
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        Layer.MatteType matteType2 = matteType;
        Layer.LayerType layerType = null;
        String str = null;
        glide.b_.a.s.i.l lVar = null;
        glide.b_.a.s.i.j jVar = null;
        glide.b_.a.s.i.k kVar = null;
        glide.b_.a.s.i.b bVar = null;
        long j = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        float f4 = 1.0f;
        float f5 = 0.0f;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        long j2 = 0;
        String str2 = null;
        String str3 = "UNSET";
        while (jsonReader.N()) {
            switch (jsonReader.W(a)) {
                case 0:
                    str3 = jsonReader.S();
                    break;
                case 1:
                    j2 = jsonReader.Q();
                    break;
                case 2:
                    str = jsonReader.S();
                    break;
                case 3:
                    int Q = jsonReader.Q();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (Q >= layerType.ordinal()) {
                        break;
                    } else {
                        layerType = Layer.LayerType.values()[Q];
                        break;
                    }
                case 4:
                    j = jsonReader.Q();
                    break;
                case 5:
                    i = (int) (jsonReader.Q() * glide.b_.a.v.h.e());
                    break;
                case 6:
                    i2 = (int) (jsonReader.Q() * glide.b_.a.v.h.e());
                    break;
                case 7:
                    i3 = Color.parseColor(jsonReader.S());
                    break;
                case 8:
                    lVar = c.g(jsonReader, dVar);
                    break;
                case 9:
                    matteType2 = Layer.MatteType.values()[jsonReader.Q()];
                    dVar.q(1);
                    break;
                case 10:
                    jsonReader.c();
                    while (jsonReader.N()) {
                        arrayList3.add(u.a(jsonReader, dVar));
                    }
                    dVar.q(arrayList3.size());
                    jsonReader.K();
                    break;
                case 11:
                    jsonReader.c();
                    while (jsonReader.N()) {
                        glide.b_.a.s.j.b a2 = g.a(jsonReader, dVar);
                        if (a2 != null) {
                            arrayList4.add(a2);
                        }
                    }
                    jsonReader.K();
                    break;
                case 12:
                    jsonReader.d();
                    while (jsonReader.N()) {
                        int W = jsonReader.W(b);
                        if (W == 0) {
                            jVar = d.d(jsonReader, dVar);
                        } else if (W != 1) {
                            jsonReader.X();
                            jsonReader.Y();
                        } else {
                            jsonReader.c();
                            if (jsonReader.N()) {
                                kVar = b.a(jsonReader, dVar);
                            }
                            while (jsonReader.N()) {
                                jsonReader.Y();
                            }
                            jsonReader.K();
                        }
                    }
                    jsonReader.L();
                    break;
                case 13:
                    jsonReader.c();
                    ArrayList arrayList5 = new ArrayList();
                    while (jsonReader.N()) {
                        jsonReader.d();
                        while (jsonReader.N()) {
                            if (jsonReader.W(f768c) != 0) {
                                jsonReader.X();
                                jsonReader.Y();
                            } else {
                                arrayList5.add(jsonReader.S());
                            }
                        }
                        jsonReader.L();
                    }
                    jsonReader.K();
                    dVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    break;
                case 14:
                    f4 = (float) jsonReader.P();
                    break;
                case 15:
                    f5 = (float) jsonReader.P();
                    break;
                case 16:
                    i4 = (int) (jsonReader.Q() * glide.b_.a.v.h.e());
                    break;
                case 17:
                    i5 = (int) (jsonReader.Q() * glide.b_.a.v.h.e());
                    break;
                case 18:
                    f2 = (float) jsonReader.P();
                    break;
                case 19:
                    f3 = (float) jsonReader.P();
                    break;
                case 20:
                    bVar = d.f(jsonReader, dVar, false);
                    break;
                case 21:
                    str2 = jsonReader.S();
                    break;
                case 22:
                    z = jsonReader.O();
                    break;
                default:
                    jsonReader.X();
                    jsonReader.Y();
                    break;
            }
        }
        jsonReader.L();
        float f6 = f2 / f4;
        float f7 = f3 / f4;
        ArrayList arrayList6 = new ArrayList();
        if (f6 > 0.0f) {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new glide.b_.a.w.a(dVar, valueOf2, valueOf2, null, 0.0f, Float.valueOf(f6)));
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
        }
        if (f7 <= 0.0f) {
            f7 = dVar.f();
        }
        arrayList2.add(new glide.b_.a.w.a(dVar, valueOf, valueOf, null, f6, Float.valueOf(f7)));
        arrayList2.add(new glide.b_.a.w.a(dVar, valueOf2, valueOf2, null, f7, Float.valueOf(Float.MAX_VALUE)));
        if (str3.endsWith(".ai") || "ai".equals(str2)) {
            dVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList4, dVar, str3, j2, layerType, j, str, arrayList, lVar, i, i2, i3, f4, f5, i4, i5, jVar, kVar, arrayList2, matteType2, bVar, z);
    }
}
