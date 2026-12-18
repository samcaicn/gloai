package glide.b_.a.u;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LottieCompositionMoshiParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class t {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers"});
    public static JsonReader.a b = JsonReader.a.a(new String[]{"id", "layers", "w", "h", "p", "u"});

    /* renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f769c = JsonReader.a.a(new String[]{"list"});

    /* renamed from: d, reason: collision with root package name */
    public static final JsonReader.a f770d = JsonReader.a.a(new String[]{"cm", "tm", "dr"});

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0043. Please report as an issue. */
    public static glide.b_.a.d a(JsonReader jsonReader) {
        HashMap hashMap;
        ArrayList arrayList;
        JsonReader jsonReader2 = jsonReader;
        float e2 = glide.b_.a.v.h.e();
        LongSparseArray<Layer> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        SparseArrayCompat<glide.b_.a.s.c> sparseArrayCompat = new SparseArrayCompat<>();
        glide.b_.a.d dVar = new glide.b_.a.d();
        jsonReader.d();
        int i = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i2 = 0;
        while (jsonReader.N()) {
            switch (jsonReader2.W(a)) {
                case 0:
                    i = jsonReader.Q();
                    break;
                case 1:
                    i2 = jsonReader.Q();
                    break;
                case 2:
                    f2 = (float) jsonReader.P();
                    break;
                case 3:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f3 = ((float) jsonReader.P()) - 0.01f;
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
                case 4:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f4 = (float) jsonReader.P();
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
                case 5:
                    String[] split = jsonReader.S().split("\\.");
                    if (!glide.b_.a.v.h.j(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        dVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
                case 6:
                    e(jsonReader2, dVar, arrayList2, longSparseArray);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
                case 7:
                    b(jsonReader2, dVar, hashMap2, hashMap3);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
                case 8:
                    d(jsonReader2, hashMap4);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
                case 9:
                    c(jsonReader2, dVar, sparseArrayCompat);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
                case 10:
                    f(jsonReader2, dVar, arrayList3);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
                default:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    jsonReader.X();
                    jsonReader.Y();
                    hashMap4 = hashMap;
                    arrayList3 = arrayList;
                    break;
            }
            jsonReader2 = jsonReader;
        }
        dVar.r(new Rect(0, 0, (int) (i * e2), (int) (i2 * e2)), f2, f3, f4, arrayList2, longSparseArray, hashMap2, hashMap3, sparseArrayCompat, hashMap4, arrayList3);
        return dVar;
    }

    public static void b(JsonReader jsonReader, glide.b_.a.d dVar, Map<String, List<Layer>> map, Map<String, glide.b_.a.g> map2) {
        jsonReader.c();
        while (jsonReader.N()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.d();
            String str = null;
            String str2 = null;
            String str3 = null;
            int i = 0;
            int i2 = 0;
            while (jsonReader.N()) {
                int W = jsonReader.W(b);
                if (W == 0) {
                    str = jsonReader.S();
                } else if (W == 1) {
                    jsonReader.c();
                    while (jsonReader.N()) {
                        Layer b2 = s.b(jsonReader, dVar);
                        longSparseArray.put(b2.b(), b2);
                        arrayList.add(b2);
                    }
                    jsonReader.K();
                } else if (W == 2) {
                    i = jsonReader.Q();
                } else if (W == 3) {
                    i2 = jsonReader.Q();
                } else if (W == 4) {
                    str2 = jsonReader.S();
                } else if (W != 5) {
                    jsonReader.X();
                    jsonReader.Y();
                } else {
                    str3 = jsonReader.S();
                }
            }
            jsonReader.L();
            if (str2 != null) {
                glide.b_.a.g gVar = new glide.b_.a.g(i, i2, str, str2, str3);
                map2.put(gVar.d(), gVar);
            } else {
                map.put(str, arrayList);
            }
        }
        jsonReader.K();
    }

    public static void c(JsonReader jsonReader, glide.b_.a.d dVar, SparseArrayCompat<glide.b_.a.s.c> sparseArrayCompat) {
        jsonReader.c();
        while (jsonReader.N()) {
            glide.b_.a.s.c a2 = j.a(jsonReader, dVar);
            sparseArrayCompat.put(a2.hashCode(), a2);
        }
        jsonReader.K();
    }

    public static void d(JsonReader jsonReader, Map<String, glide.b_.a.s.b> map) {
        jsonReader.d();
        while (jsonReader.N()) {
            if (jsonReader.W(f769c) != 0) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                jsonReader.c();
                while (jsonReader.N()) {
                    glide.b_.a.s.b a2 = k.a(jsonReader);
                    map.put(a2.b(), a2);
                }
                jsonReader.K();
            }
        }
        jsonReader.L();
    }

    public static void e(JsonReader jsonReader, glide.b_.a.d dVar, List<Layer> list, LongSparseArray<Layer> longSparseArray) {
        jsonReader.c();
        int i = 0;
        while (jsonReader.N()) {
            Layer b2 = s.b(jsonReader, dVar);
            if (b2.d() == Layer.LayerType.IMAGE) {
                i++;
            }
            list.add(b2);
            longSparseArray.put(b2.b(), b2);
            if (i > 4) {
                glide.b_.a.v.d.c("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.K();
    }

    public static void f(JsonReader jsonReader, glide.b_.a.d dVar, List<glide.b_.a.s.g> list) {
        jsonReader.c();
        while (jsonReader.N()) {
            String str = null;
            jsonReader.d();
            float f2 = 0.0f;
            float f3 = 0.0f;
            while (jsonReader.N()) {
                int W = jsonReader.W(f770d);
                if (W == 0) {
                    str = jsonReader.S();
                } else if (W == 1) {
                    f2 = (float) jsonReader.P();
                } else if (W != 2) {
                    jsonReader.X();
                    jsonReader.Y();
                } else {
                    f3 = (float) jsonReader.P();
                }
            }
            jsonReader.L();
            list.add(new glide.b_.a.s.g(str, f2, f3));
        }
        jsonReader.K();
    }
}
