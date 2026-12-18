package glide.c_.b.j;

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
            return glide.c_.b.b.a_.a;
        }
        String str = glide.c_.b.b.a_.a;
        return TextUtils.isEmpty(str) ? glide.c_.b.b.a_.a : str;
    }
}
