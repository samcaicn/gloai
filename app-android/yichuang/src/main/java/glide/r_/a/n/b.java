package glide.r_.a.n;

import android.text.TextUtils;
import com.luxin.yichuang.bean.AddPendantBean;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AddPendantConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static String a;
    public static int b;
    public static List<AddPendantBean> c = new ArrayList();

    public static void a(AddPendantBean addPendantBean) {
        if (d.d || d.e) {
            c.clear();
        }
        c.add(addPendantBean);
    }

    public static void b() {
        c.clear();
        a = "";
        b = 1;
    }

    public static AddPendantBean c(String str) {
        for (AddPendantBean addPendantBean : c) {
            if (TextUtils.equals(addPendantBean.getLocalPath(), str)) {
                return addPendantBean;
            }
        }
        return null;
    }

    public static boolean d(AddPendantBean addPendantBean) {
        Iterator<AddPendantBean> it = c.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(glide.a(it.next()), glide.a(addPendantBean))) {
                return true;
            }
        }
        return false;
    }

    public static AddPendantBean e(String str) {
        for (AddPendantBean addPendantBean : c) {
            if (TextUtils.equals(addPendantBean.getBuyGjJson(), str)) {
                return addPendantBean;
            }
        }
        return null;
    }

    public static String f(AddPendantBean addPendantBean) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= c.size()) {
                break;
            }
            if (TextUtils.equals(glide.a(c.get(i2)), glide.a(addPendantBean))) {
                i = i2 + 1;
                break;
            }
            i2++;
        }
        if (i >= 10) {
            return String.valueOf(i);
        }
        return "0" + i;
    }

    public static void g(AddPendantBean addPendantBean) {
        for (AddPendantBean addPendantBean2 : c) {
            if (TextUtils.equals(glide.a(addPendantBean2), glide.a(addPendantBean))) {
                c.remove(addPendantBean2);
                return;
            }
        }
    }
}
