package ms.bd.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i2 {
    public static String a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(c(context2));
        try {
            Iterator<InputMethodInfo> it = ((InputMethodManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")).getInputMethodList().iterator();
            while (it.hasNext()) {
                String packageName = ((InputMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), InputMethodInfo.class, "com.byted.broadcast.lite")).getPackageName();
                if (!TextUtils.isEmpty(packageName) && sb.indexOf(packageName) < 0) {
                    sb.append("[<!>]");
                    sb.append(packageName);
                }
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public static String b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        return new StringBuilder(c(context2)).toString();
    }

    private static String c(Context context) {
        String str;
        try {
            str = SystemHookUtils.getSettingsSecureString(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getContentResolver(), "default_input_method", "com.byted.broadcast.lite");
        } catch (Throwable th) {
            try {
                str = "null_" + th.getMessage();
            } catch (Throwable unused) {
                return "null_";
            }
        }
        if (TextUtils.isEmpty(str)) {
            return "null_";
        }
        if (str.contains("/")) {
            str = str.split("/")[0];
        }
        return str;
    }
}
