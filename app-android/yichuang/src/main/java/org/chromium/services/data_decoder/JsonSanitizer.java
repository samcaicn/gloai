package org.chromium.services.data_decoder;

import J.N;
import WV.AbstractC1319jy;
import WV.AbstractC1606oR;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.MalformedJsonException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JsonSanitizer {
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x002c. Please report as an issue. */
    public static String a(String str) {
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        StringWriter stringWriter = new StringWriter(str.length());
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                switch (AbstractC1319jy.a[jsonReader.peek().ordinal()]) {
                    case 1:
                        i++;
                        if (i < 200) {
                            jsonReader.beginArray();
                            jsonWriter.beginArray();
                        } else {
                            throw new IllegalStateException("Too much nesting");
                        }
                    case 2:
                        i--;
                        jsonReader.endArray();
                        jsonWriter.endArray();
                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                        i++;
                        if (i < 200) {
                            jsonReader.beginObject();
                            jsonWriter.beginObject();
                        } else {
                            throw new IllegalStateException("Too much nesting");
                        }
                    case 4:
                        i--;
                        jsonReader.endObject();
                        jsonWriter.endObject();
                    case 5:
                        String nextName = jsonReader.nextName();
                        b(nextName);
                        jsonWriter.name(nextName);
                    case 6:
                        String nextString = jsonReader.nextString();
                        b(nextString);
                        jsonWriter.value(nextString);
                    case 7:
                        String nextString2 = jsonReader.nextString();
                        try {
                            jsonWriter.value(Long.parseLong(nextString2));
                        } catch (NumberFormatException unused) {
                            jsonWriter.value(Double.parseDouble(nextString2));
                        }
                    case 8:
                        jsonWriter.value(jsonReader.nextBoolean());
                    case 9:
                        jsonReader.nextNull();
                        jsonWriter.nullValue();
                    case 10:
                        z = true;
                }
            } catch (Throwable th) {
                AbstractC1606oR.a(jsonReader);
                AbstractC1606oR.a(jsonWriter);
                throw th;
            }
        }
        String stringWriter2 = stringWriter.toString();
        AbstractC1606oR.a(jsonReader);
        AbstractC1606oR.a(jsonWriter);
        return stringWriter2;
    }

    public static void b(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (!Character.isLowSurrogate(charAt) && (!Character.isHighSurrogate(charAt) || ((i = i + 1) < length && Character.isLowSurrogate(str.charAt(i))))) {
                i++;
            } else {
                throw new MalformedJsonException("Invalid escape sequence");
            }
        }
    }

    public static void sanitize(long j, String str) {
        try {
            N.VJO(137, j, a(str));
        } catch (IOException | IllegalStateException e) {
            N.VJO(136, j, e.getMessage());
        }
    }
}
