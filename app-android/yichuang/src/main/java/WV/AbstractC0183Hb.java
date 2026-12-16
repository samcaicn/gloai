package WV;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0183Hb {
    public static Object a(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(AbstractC0183Hb.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static boolean b(String str, String[] strArr) {
        List asList = Arrays.asList(strArr);
        if (!asList.contains(str)) {
            String str2 = Build.TYPE;
            if ((!"eng".equals(str2) && !"userdebug".equals(str2)) || !asList.contains(str.concat(":dev"))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static C0157Gb c(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C0157Gb(obj);
    }
}
