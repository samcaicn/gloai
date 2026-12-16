package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: IntegerParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o implements j0<Integer> {
    public static final o a = new o();

    @Override // f.b.a.u.j0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(JsonReader jsonReader, float f2) {
        return Integer.valueOf(Math.round(p.g(jsonReader) * f2));
    }
}
