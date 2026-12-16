package f.b.a.u;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: JsonUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class p {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"x", "y"});

    /* compiled from: JsonUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PointF a(JsonReader jsonReader, float f2) {
        jsonReader.c();
        float P = (float) jsonReader.P();
        float P2 = (float) jsonReader.P();
        while (jsonReader.U() != JsonReader.Token.END_ARRAY) {
            jsonReader.Y();
        }
        jsonReader.K();
        return new PointF(P * f2, P2 * f2);
    }

    public static PointF b(JsonReader jsonReader, float f2) {
        float P = (float) jsonReader.P();
        float P2 = (float) jsonReader.P();
        while (jsonReader.N()) {
            jsonReader.Y();
        }
        return new PointF(P * f2, P2 * f2);
    }

    public static PointF c(JsonReader jsonReader, float f2) {
        jsonReader.d();
        float f3 = 0.0f;
        float f4 = 0.0f;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                f3 = g(jsonReader);
            } else if (W != 1) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                f4 = g(jsonReader);
            }
        }
        jsonReader.L();
        return new PointF(f3 * f2, f4 * f2);
    }

    @ColorInt
    public static int d(JsonReader jsonReader) {
        jsonReader.c();
        int P = (int) (jsonReader.P() * 255.0d);
        int P2 = (int) (jsonReader.P() * 255.0d);
        int P3 = (int) (jsonReader.P() * 255.0d);
        while (jsonReader.N()) {
            jsonReader.Y();
        }
        jsonReader.K();
        return Color.argb(255, P, P2, P3);
    }

    public static PointF e(JsonReader jsonReader, float f2) {
        int i = a.a[jsonReader.U().ordinal()];
        if (i == 1) {
            return b(jsonReader, f2);
        }
        if (i == 2) {
            return a(jsonReader, f2);
        }
        if (i == 3) {
            return c(jsonReader, f2);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.U());
    }

    public static List<PointF> f(JsonReader jsonReader, float f2) {
        ArrayList arrayList = new ArrayList();
        jsonReader.c();
        while (jsonReader.U() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.c();
            arrayList.add(e(jsonReader, f2));
            jsonReader.K();
        }
        jsonReader.K();
        return arrayList;
    }

    public static float g(JsonReader jsonReader) {
        JsonReader.Token U = jsonReader.U();
        int i = a.a[U.ordinal()];
        if (i == 1) {
            return (float) jsonReader.P();
        }
        if (i == 2) {
            jsonReader.c();
            float P = (float) jsonReader.P();
            while (jsonReader.N()) {
                jsonReader.Y();
            }
            jsonReader.K();
            return P;
        }
        throw new IllegalArgumentException("Unknown value for token of type " + U);
    }
}
