package f.b.a.u;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: PointFParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class y implements j0<PointF> {
    public static final y a = new y();

    @Override // f.b.a.u.j0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(JsonReader jsonReader, float f2) {
        JsonReader.Token U = jsonReader.U();
        if (U == JsonReader.Token.BEGIN_ARRAY) {
            return p.e(jsonReader, f2);
        }
        if (U == JsonReader.Token.BEGIN_OBJECT) {
            return p.e(jsonReader, f2);
        }
        if (U == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.P()) * f2, ((float) jsonReader.P()) * f2);
            while (jsonReader.N()) {
                jsonReader.Y();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + U);
    }
}
