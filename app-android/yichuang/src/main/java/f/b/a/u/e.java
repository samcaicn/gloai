package f.b.a.u;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: CircleShapeParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e {
    public static JsonReader.a a = JsonReader.a.a(new String[]{"nm", "p", "s", "hd", "d"});

    public static f.b.a.s.j.a a(JsonReader jsonReader, f.b.a.d dVar, int i) {
        boolean z = i == 3;
        String str = null;
        f.b.a.s.i.m<PointF, PointF> mVar = null;
        f.b.a.s.i.f fVar = null;
        boolean z2 = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                str = jsonReader.S();
            } else if (W == 1) {
                mVar = a.b(jsonReader, dVar);
            } else if (W == 2) {
                fVar = d.i(jsonReader, dVar);
            } else if (W == 3) {
                z2 = jsonReader.O();
            } else if (W != 4) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                z = jsonReader.Q() == 3;
            }
        }
        return new f.b.a.s.j.a(str, mVar, fVar, z, z2);
    }
}
