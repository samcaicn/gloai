package glide.r_.a.p;

import android.text.TextUtils;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TierUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d0 {
    public static String a;

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("背景") || str.contains("H")) {
            return "1层";
        }
        List<String> d = d(a);
        if (str.contains("前景") || str.contains("F")) {
            return (d.size() + 1) + "层";
        }
        ControllerService s = MyApp.q().s();
        if (s == null || s.v() != 2) {
            if (!glide.w_.a.m.i.a("djw_is_gl_set")) {
                d.remove("D");
            }
        } else if (!glide.r_.a.n.d.v) {
            d.remove("D");
        }
        glide.w_.a.m.a.b("aaax", "selBgTierRelation:" + a);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= d.size()) {
                break;
            }
            if (TextUtils.equals(str, d.get(i2))) {
                glide.w_.a.m.a.b("aaax", "tierList.get(i):" + d.get(i2));
                i = i2 + 2;
                break;
            }
            i2++;
        }
        return i + "层";
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("背景") || str.contains("H")) {
            return "1层-";
        }
        List<String> d = d(a);
        if (str.contains("前景") || str.contains("F")) {
            return (d.size() + 1) + "层-";
        }
        ControllerService s = MyApp.q().s();
        if (s == null || s.v() != 2) {
            if (!glide.w_.a.m.i.a("djw_is_gl_set")) {
                d.remove("D");
            }
        } else if (!glide.r_.a.n.d.v) {
            d.remove("D");
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= d.size()) {
                break;
            }
            if (TextUtils.equals(str, d.get(i2))) {
                i = i2 + 2;
                break;
            }
            i2++;
        }
        return i + "层-";
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("背景") || str.contains("H")) {
            return "1层";
        }
        List<String> d = d(a);
        if (str.contains("前景") || str.contains("F")) {
            return (d.size() + 1) + "层";
        }
        ControllerService s = MyApp.q().s();
        if (s == null || s.v() != 2) {
            if (!glide.w_.a.m.i.a("djw_is_gl_set")) {
                d.remove("D");
            }
        } else if (!glide.r_.a.n.d.v) {
            d.remove("D");
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= d.size()) {
                break;
            }
            if (TextUtils.equals(str, d.get(i2))) {
                i = i2 + 2;
                break;
            }
            i2++;
        }
        return "0" + i;
    }

    public static List<String> d(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        for (char c : charArray) {
            if (arrayList.size() >= 8) {
                return arrayList;
            }
            arrayList.add(String.valueOf(c));
        }
        return arrayList;
    }

    public static boolean e(String str) {
        return true;
    }
}
