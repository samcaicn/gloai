package f.h.b.a.d;

import android.content.Context;

/* compiled from: MonitorHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h {
    public static String a;

    public static String a(Context context) {
        if (a == null) {
            String replace = f.h.b.a.b.j.h.b(context).replace(context.getPackageName(), "p").replace(":", "_");
            a = replace;
            a = replace.replace(".", "_");
        }
        return a;
    }
}
