package q.d.b.a.a.a;

import android.content.Context;
import q.d.a.a.a.a;

/* compiled from: OpenIDSDK.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {
    public static void a(Context context) {
        a.b.b = a.c.b.a.b(context.getApplicationContext());
        a.b.a = true;
    }

    public static boolean b() {
        if (a.b.a) {
            return a.b.b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String c(Context context) {
        if (a.b.a) {
            return a.c.b.a.a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
