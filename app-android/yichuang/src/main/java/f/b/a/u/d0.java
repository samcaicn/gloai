package f.b.a.u;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ShapeDataParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d0 implements j0<f.b.a.s.j.h> {
    public static final d0 a = new d0();
    public static final JsonReader.a b = JsonReader.a.a(new String[]{"c", "v", "i", "o"});

    @Override // f.b.a.u.j0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f.b.a.s.j.h a(JsonReader jsonReader, float f2) {
        if (jsonReader.U() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.c();
        }
        jsonReader.d();
        List<PointF> list = null;
        List<PointF> list2 = null;
        List<PointF> list3 = null;
        boolean z = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(b);
            if (W == 0) {
                z = jsonReader.O();
            } else if (W == 1) {
                list = p.f(jsonReader, f2);
            } else if (W == 2) {
                list2 = p.f(jsonReader, f2);
            } else if (W != 3) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                list3 = p.f(jsonReader, f2);
            }
        }
        jsonReader.L();
        if (jsonReader.U() == JsonReader.Token.END_ARRAY) {
            jsonReader.K();
        }
        if (list != null && list2 != null && list3 != null) {
            if (list.isEmpty()) {
                return new f.b.a.s.j.h(new PointF(), false, Collections.emptyList());
            }
            int size = list.size();
            PointF pointF = list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = list.get(i);
                int i2 = i - 1;
                arrayList.add(new f.b.a.s.a(f.b.a.v.g.a(list.get(i2), list3.get(i2)), f.b.a.v.g.a(pointF2, list2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = list.get(0);
                int i3 = size - 1;
                arrayList.add(new f.b.a.s.a(f.b.a.v.g.a(list.get(i3), list3.get(i3)), f.b.a.v.g.a(pointF3, list2.get(0)), pointF3));
            }
            return new f.b.a.s.j.h(pointF, z, arrayList);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
