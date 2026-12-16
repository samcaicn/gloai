package ab.yu.Vb;

import ab.yu.Hx.e;
import ab.yu.yu.c;
import ab.yu.yu.yu.h;
import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    private static boolean a = false;
    private static final String b = "a";

    public static boolean a() {
        return a;
    }

    public static boolean b(String str) {
        h hVar = h.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_install");
        return hVar.a(sb.toString(), 0) < 5;
    }

    public static void c(String str) {
        a(str, "_down");
    }

    public static void d(String str) {
        a(str, "_install");
    }

    public static void e(String str) {
        h.INSTANCE.b(str + "_down", 0);
        h.INSTANCE.b(str + "_install", 0);
    }

    public static void a(Context context) {
        h.INSTANCE.a(context);
        String f = c.f();
        String d = c.d(context);
        if (TextUtils.isEmpty(f)) {
            f = "";
        }
        if (TextUtils.isEmpty(d)) {
            d = "";
        }
        String str = (String) h.INSTANCE.a(h.a.LAST_SDK_VERSION, (h.a) "");
        String str2 = (String) h.INSTANCE.a(h.a.LAST_TV_VERSION, (h.a) "");
        ab.yu.yu.ab.a.a(b, "sdk:" + f + ",tvVersion:" + d);
        ab.yu.yu.ab.a.a(b, "lastsdk:" + str + ",lastTvVersion:" + str2);
        if (str.equals(f) && str2.equals(d)) {
            return;
        }
        ab.yu.yu.ab.a.a(b, "需要重置插件");
        h hVar = h.INSTANCE;
        h.a aVar = h.a.LAST_SDK_VERSION;
        if (TextUtils.isEmpty(f)) {
            f = "";
        }
        hVar.a(aVar, f);
        h hVar2 = h.INSTANCE;
        h.a aVar2 = h.a.LAST_TV_VERSION;
        if (TextUtils.isEmpty(d)) {
            d = "";
        }
        hVar2.a(aVar2, d);
        a = true;
    }

    public static boolean a(String str) {
        h hVar = h.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_down");
        return hVar.a(sb.toString(), 0) < 5;
    }

    private static void a(String str, String str2) {
        int a2 = h.INSTANCE.a(str + str2, 0);
        if (a2 < 5) {
            int i = a2 + 1;
            h.INSTANCE.b(str + str2, i);
            if (i == 5) {
                ab.yu.yu.ab.a.b(b, str + "  熔断");
                if ("_down".equals(str2)) {
                    e.a().a(str);
                }
                if ("_install".equals(str2)) {
                    e.a().b(str);
                }
            }
        }
    }
}
