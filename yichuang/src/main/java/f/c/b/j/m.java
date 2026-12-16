package f.c.b.j;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m {
    public static String a(Context context) {
        if (EnvUtils.a()) {
            return "https://mobilegw.alipaydev.com/mgw.htm";
        }
        if (context == null) {
            return f.c.b.b.a.a;
        }
        String str = f.c.b.b.a.a;
        return TextUtils.isEmpty(str) ? f.c.b.b.a.a : str;
    }
}
