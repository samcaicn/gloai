package glide.r_.a.n;

import android.text.TextUtils;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import glide.r_.a.n.g.s;
import glide.w_.a.m.f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AddTemplateConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public static int a = 0;
    public static int b = -1;
    public static int c = -1;

    /* renamed from: f, reason: collision with root package name */
    public static TemplateEntity f374f;
    public static boolean j;
    public static int k;
    public static boolean m;
    public static List<BgBean> d = new ArrayList();
    public static List<BgBean.ProductBean> e = new ArrayList();
    public static List<String> g = new ArrayList();
    public static List<PendantCustomEntity> h = new ArrayList();
    public static List<BgBean.RelevancePendantBean> i = new ArrayList();
    public static List<AddBgBean> l = new ArrayList();

    public static boolean a(AddBgBean addBgBean) {
        String str;
        int i2;
        int i3 = a;
        if (i3 == 1) {
            str = "添加场景最多只能选择" + glide.w_.a.h.c.d + "个场景";
        } else if (i3 == 2) {
            str = "添加前景最多只能选择" + glide.w_.a.h.c.d + "个前景";
        } else if (i3 == 3) {
            str = "替换场景最多只能选择" + glide.w_.a.h.c.d + "个场景";
        } else if (i3 != 4) {
            str = "";
        } else {
            str = "替换前景最多只能选择" + glide.w_.a.h.c.d + "个前景";
        }
        if (glide.w_.a.h.c.d > 1 && (((i2 = a) == 1 || i2 == 3) && !glide.w_.a.b.b.s() && !glide.w_.a.b.b.o())) {
            int p = s.i().p("");
            glide.w_.a.m.a.b("aaat", "AppConfigManager.maxSumBg:" + glide.w_.a.b.b.k + ",addBgBeanList.size():" + l.size() + ",allBg:" + p);
            if ((glide.w_.a.b.b.k - p) - l.size() <= 0) {
                glide.r_.a.g.e.i();
                return false;
            }
        }
        if (l.size() >= glide.w_.a.h.c.d) {
            glide.w_.a.m.b.f(str);
            return false;
        }
        if (m) {
            l.add(0, addBgBean);
        } else {
            l.add(addBgBean);
        }
        return true;
    }

    public static void b(String str) {
        if (m(str)) {
            g.add(str);
        }
    }

    public static void c() {
        a = 0;
        b = -1;
        c = -1;
        f374f = null;
        d.clear();
        g.clear();
        e.clear();
        h.clear();
        l.clear();
        m = false;
        j = false;
    }

    public static void d() {
        l.clear();
    }

    public static void e() {
    }

    public static AddBgBean f(BgBean bgBean) {
        for (AddBgBean addBgBean : l) {
            if (addBgBean.getBgBean() != null && TextUtils.equals(glide.a(addBgBean.getBgBean()), glide.a(bgBean))) {
                return addBgBean;
            }
        }
        return null;
    }

    public static AddBgBean g(String str) {
        for (AddBgBean addBgBean : l) {
            if (TextUtils.equals(addBgBean.getAddBgOrQgLocalPath(), str) || TextUtils.equals(addBgBean.getAddBgOrQgDownloadPath(), str)) {
                return addBgBean;
            }
        }
        return null;
    }

    public static AddBgBean h(String str, int i2) {
        for (AddBgBean addBgBean : l) {
            if (TextUtils.equals(addBgBean.getAddBgOrQgLocalPath(), str) || TextUtils.equals(addBgBean.getAddBgOrQgDownloadPath(), str)) {
                if (addBgBean.getHotListBean() != null && addBgBean.getHotListBean().getId() == i2) {
                    return addBgBean;
                }
            }
        }
        return null;
    }

    public static AddBgBean i(String str, String str2) {
        for (AddBgBean addBgBean : l) {
            if ((TextUtils.equals(addBgBean.getAddBgOrQgLocalPath(), str) || TextUtils.equals(addBgBean.getAddBgOrQgDownloadPath(), str)) && TextUtils.equals(addBgBean.getBgBeanJson(), str2)) {
                return addBgBean;
            }
        }
        return null;
    }

    public static AddBgBean j(String str, int i2) {
        for (AddBgBean addBgBean : l) {
            if (TextUtils.equals(addBgBean.getAddBgOrQgLocalPath(), str) || TextUtils.equals(addBgBean.getAddBgOrQgDownloadPath(), str)) {
                if (addBgBean.getTgScMainBean() != null && addBgBean.getTgScMainBean().getId() == i2) {
                    return addBgBean;
                }
            }
        }
        return null;
    }

    public static String k(AddBgBean addBgBean) {
        int indexOf = l.indexOf(addBgBean) + 1;
        if (indexOf >= 10) {
            return String.valueOf(indexOf);
        }
        return "0" + indexOf;
    }

    public static String l(LiveThemeBean liveThemeBean) {
        String str;
        if (liveThemeBean == null) {
            return "";
        }
        String str2 = glide.w_.a.b.a.h;
        if (liveThemeBean.getId() > 100000) {
            str = str2 + File.separator + liveThemeBean.getName().trim() + liveThemeBean.getId();
        } else {
            str = str2 + File.separator + liveThemeBean.getName().trim();
        }
        glide.w_.a.m.a.b("aaat", "主题路径" + str);
        return str;
    }

    public static boolean m(String str) {
        return (TextUtils.isEmpty(str) || !str.contains(CommonApp.e().getPackageName()) || str.contains("material") || str.contains("live_theme") || str.contains("default_template")) ? false : true;
    }

    public static void n(int i2) {
        a = i2;
    }

    public static void o(List<BgBean> list) {
        d.clear();
        d.addAll(list);
    }

    public static void p(List<BgBean.ProductBean> list) {
    }

    public static void q(boolean z) {
    }

    public static void r(List<BgBean.RelevancePendantBean> list) {
        i.clear();
        if (list != null) {
            i.addAll(list);
        }
    }

    public static void s(int i2) {
        b = i2;
    }

    public static boolean t(LiveThemeBean liveThemeBean) {
        if (liveThemeBean == null) {
            return false;
        }
        File file = new File(l(liveThemeBean));
        return file.exists() && file.listFiles() != null;
    }
}
