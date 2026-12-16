package f.b.a.u;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: ScaleXYParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c0 implements j0<f.b.a.w.d> {
    public static final c0 a = new c0();

    @Override // f.b.a.u.j0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f.b.a.w.d a(JsonReader jsonReader, float f2) {
        boolean z = jsonReader.U() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.c();
        }
        float P = (float) jsonReader.P();
        float P2 = (float) jsonReader.P();
        while (jsonReader.N()) {
            jsonReader.Y();
        }
        if (z) {
            jsonReader.K();
        }
        return new f.b.a.w.d((P / 100.0f) * f2, (P2 / 100.0f) * f2);
    }
}
