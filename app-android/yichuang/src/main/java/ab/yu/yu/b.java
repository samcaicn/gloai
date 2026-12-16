package ab.yu.yu;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class b {
    public static boolean a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            ab.yu.yu.ab.a.b("DebugUtil", e.toString());
            return false;
        }
    }

    public static boolean b(Context context) {
        String d = c.d(context);
        return !TextUtils.isEmpty(d) && d.split("\\.").length == 4;
    }
}
