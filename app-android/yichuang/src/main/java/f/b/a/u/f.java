package f.b.a.u;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: ColorParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f implements j0<Integer> {
    public static final f a = new f();

    @Override // f.b.a.u.j0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(JsonReader jsonReader, float f2) {
        boolean z = jsonReader.U() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.c();
        }
        double P = jsonReader.P();
        double P2 = jsonReader.P();
        double P3 = jsonReader.P();
        double P4 = jsonReader.P();
        if (z) {
            jsonReader.K();
        }
        if (P <= 1.0d && P2 <= 1.0d && P3 <= 1.0d && P4 <= 1.0d) {
            P *= 255.0d;
            P2 *= 255.0d;
            P3 *= 255.0d;
            P4 *= 255.0d;
        }
        return Integer.valueOf(Color.argb((int) P4, (int) P, (int) P2, (int) P3));
    }
}
