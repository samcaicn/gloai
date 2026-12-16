package f.c.b.j;

import android.content.Context;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i {
    public static String a(Context context) {
        String c2 = j.c(context, "pref_trade_token", BuildConfig.FLAVOR);
        d.c(BuildConfig.FLAVOR, "PayResultUtil::fetchTradeToken > tradeToken:" + c2);
        return c2;
    }

    public static String b(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(";");
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith("result={") && split[i].endsWith("}")) {
                String[] split2 = split[i].substring(8, split[i].length() - 1).split("&");
                int i2 = 0;
                while (true) {
                    if (i2 >= split2.length) {
                        break;
                    }
                    if (split2[i2].startsWith("trade_token=\"") && split2[i2].endsWith("\"")) {
                        str2 = split2[i2].substring(13, split2[i2].length() - 1);
                        break;
                    }
                    if (split2[i2].startsWith("trade_token=")) {
                        str2 = split2[i2].substring(12);
                        break;
                    }
                    i2++;
                }
            }
        }
        return str2;
    }

    public static void c(Context context, String str) {
        try {
            String b = b(str);
            d.c(BuildConfig.FLAVOR, "PayResultUtil::saveTradeToken > tradeToken:" + b);
            if (TextUtils.isEmpty(b)) {
                return;
            }
            j.b(context, "pref_trade_token", b);
        } catch (Throwable th) {
            f.c.b.a.k.a.d("biz", "SaveTradeTokenError", th);
            d.b(th);
        }
    }
}
