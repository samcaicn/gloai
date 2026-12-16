package f.b.a.u;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: DocumentDataParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h implements j0<DocumentData> {
    public static final h a = new h();
    public static final JsonReader.a b = JsonReader.a.a(new String[]{"t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of"});

    @Override // f.b.a.u.j0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData a(JsonReader jsonReader, float f2) {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.d();
        DocumentData.Justification justification2 = justification;
        String str = null;
        String str2 = null;
        float f3 = 0.0f;
        int i = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        int i2 = 0;
        int i3 = 0;
        float f6 = 0.0f;
        boolean z = true;
        while (jsonReader.N()) {
            switch (jsonReader.W(b)) {
                case 0:
                    str = jsonReader.S();
                    break;
                case 1:
                    str2 = jsonReader.S();
                    break;
                case 2:
                    f3 = (float) jsonReader.P();
                    break;
                case 3:
                    int Q = jsonReader.Q();
                    justification2 = DocumentData.Justification.CENTER;
                    if (Q <= justification2.ordinal() && Q >= 0) {
                        justification2 = DocumentData.Justification.values()[Q];
                        break;
                    }
                    break;
                case 4:
                    i = jsonReader.Q();
                    break;
                case 5:
                    f4 = (float) jsonReader.P();
                    break;
                case 6:
                    f5 = (float) jsonReader.P();
                    break;
                case 7:
                    i2 = p.d(jsonReader);
                    break;
                case 8:
                    i3 = p.d(jsonReader);
                    break;
                case 9:
                    f6 = (float) jsonReader.P();
                    break;
                case 10:
                    z = jsonReader.O();
                    break;
                default:
                    jsonReader.X();
                    jsonReader.Y();
                    break;
            }
        }
        jsonReader.L();
        return new DocumentData(str, str2, f3, justification2, i, f4, f5, i2, i3, f6, z);
    }
}
