package glide.c_.b.j;

import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l {
    public static String a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }

    public static Map<String, String> b() {
        com.alipay.sdk.app.k b = com.alipay.sdk.app.k.b(com.alipay.sdk.app.k.c.a());
        HashMap hashMap = new HashMap();
        hashMap.put("resultStatus", Integer.toString(b.a()));
        hashMap.put("memo", b.b());
        hashMap.put("result", BuildConfig.FLAVOR);
        return hashMap;
    }

    public static Map<String, String> c(String str) {
        Map<String, String> b = b();
        try {
            return d(str);
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("biz", "FormatResultEx", th);
            return b;
        }
    }

    public static Map<String, String> d(String str) {
        String[] split = str.split(";");
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, a(str2, substring));
        }
        return hashMap;
    }
}
