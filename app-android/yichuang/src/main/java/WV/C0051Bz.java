package WV;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.chromium.content_public.common.ResourceRequestBody;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Bz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0051Bz {
    public String a;
    public int c;
    public BK d;
    public HashMap e;
    public boolean k;
    public int b = 0;
    public int f = 0;
    public ResourceRequestBody g = null;
    public String h = null;
    public String i = null;
    public String j = null;

    public C0051Bz(int i, String str) {
        this.a = str;
        this.c = i;
    }

    public static String a(String str, String str2, String str3, boolean z) {
        StringBuilder sb = new StringBuilder("data:");
        sb.append(str2);
        if (str3 != null && !str3.isEmpty()) {
            sb.append(";charset=".concat(str3));
        }
        if (z) {
            sb.append(";base64");
        }
        sb.append(",");
        sb.append(str);
        return sb.toString();
    }

    public static C0051Bz b(String str, String str2, boolean z, String str3, String str4, String str5) {
        if (!str3.toLowerCase(Locale.US).startsWith("data:")) {
            C0051Bz c0051Bz = new C0051Bz(0, a("", str2, str5, z));
            c0051Bz.b = 2;
            c0051Bz.c = 1;
            c0051Bz.h = str3;
            if (str4 == null) {
                str4 = "about:blank";
            }
            c0051Bz.i = str4;
            c0051Bz.j = a(str, str2, str5, z);
            return c0051Bz;
        }
        C0051Bz c0051Bz2 = new C0051Bz(0, a(str, str2, str5, z));
        c0051Bz2.b = 2;
        c0051Bz2.c = 1;
        return c0051Bz2;
    }

    public final String c(String str, boolean z) {
        if (this.e == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : this.e.entrySet()) {
            if (sb.length() > 0) {
                sb.append(str);
            }
            sb.append(((String) entry.getKey()).toLowerCase(Locale.US));
            sb.append(":");
            sb.append((String) entry.getValue());
        }
        if (z) {
            sb.append(str);
        }
        return sb.toString();
    }
}
