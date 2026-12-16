package f.c.c.a.a.b;

import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b {
    public static String a(String str) {
        String str2;
        try {
            str2 = f.a(str);
        } catch (Throwable unused) {
            str2 = BuildConfig.FLAVOR;
        }
        if (!f.c.c.a.a.a.b.d(str2)) {
            return str2;
        }
        return c.a(".SystemConfig" + File.separator + str);
    }
}
