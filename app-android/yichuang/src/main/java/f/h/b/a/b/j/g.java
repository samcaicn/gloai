package f.h.b.a.b.j;

import android.util.Log;
import cn.sharesdk.onekeyshare.BuildConfig;

/* compiled from: LogUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {
    public static void a(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        if (str2.length() <= 3072) {
            Log.d(str, str2);
            return;
        }
        while (str2.length() > 3072) {
            String substring = str2.substring(0, 3072);
            str2 = str2.replace(substring, BuildConfig.FLAVOR);
            Log.d(str, substring);
        }
        Log.d(str, str2);
    }
}
