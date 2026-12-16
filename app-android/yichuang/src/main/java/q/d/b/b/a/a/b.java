package q.d.b.b.a.a;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {
    public static Method a;

    public static final boolean a() {
        Context context = null;
        try {
            if (a == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                a = method;
                method.setAccessible(true);
            }
            context = (Context) a.invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e("OpenIdHelper", "ActivityThread:currentApplication --> " + e.toString());
        }
        if (context == null) {
            return false;
        }
        return f.d().g(context, false);
    }

    public static String b(Context context) {
        f d = f.d();
        return d.a(context.getApplicationContext(), d.b);
    }
}
