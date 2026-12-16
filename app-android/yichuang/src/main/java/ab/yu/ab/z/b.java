package ab.yu.ab.z;

import java.net.URLEncoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class b {
    public static String a(String str) {
        try {
            return URLEncoder.encode(str, "utf-8").replace("%3A", ":").replace("%2F", "/").replace("+", "%20");
        } catch (Exception e) {
            ab.yu.ab.yu.b.d(e.toString());
            return str;
        }
    }
}
