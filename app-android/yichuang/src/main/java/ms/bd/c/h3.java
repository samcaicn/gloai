package ms.bd.c;

import android.content.Context;
import android.util.DisplayMetrics;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h3 {
    private static int a;

    public static String a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null) {
            try {
                new DisplayMetrics();
                a = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics().densityDpi;
            } catch (Throwable unused) {
            }
        }
        return "" + a;
    }
}
