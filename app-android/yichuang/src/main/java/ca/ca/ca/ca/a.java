package ca.ca.ca.ca;

import android.content.SharedPreferences;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: outline */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static String a(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static void a(SharedPreferences sharedPreferences, String str, String str2) {
        ((SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite")).edit().putString(str, str2).apply();
    }
}
