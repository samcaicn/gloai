package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: FloatParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i implements j0<Float> {
    public static final i a = new i();

    @Override // f.b.a.u.j0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float a(JsonReader jsonReader, float f2) {
        return Float.valueOf(p.g(jsonReader) * f2);
    }
}
