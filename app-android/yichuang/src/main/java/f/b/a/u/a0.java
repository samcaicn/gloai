package f.b.a.u;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: RectangleShapeParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a0 {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"nm", "p", "s", "r", "hd"});

    public static f.b.a.s.j.f a(JsonReader jsonReader, f.b.a.d dVar) {
        String str = null;
        f.b.a.s.i.m<PointF, PointF> mVar = null;
        f.b.a.s.i.f fVar = null;
        f.b.a.s.i.b bVar = null;
        boolean z = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                str = jsonReader.S();
            } else if (W == 1) {
                mVar = a.b(jsonReader, dVar);
            } else if (W == 2) {
                fVar = d.i(jsonReader, dVar);
            } else if (W == 3) {
                bVar = d.e(jsonReader, dVar);
            } else if (W != 4) {
                jsonReader.Y();
            } else {
                z = jsonReader.O();
            }
        }
        return new f.b.a.s.j.f(str, mVar, fVar, bVar, z);
    }
}
