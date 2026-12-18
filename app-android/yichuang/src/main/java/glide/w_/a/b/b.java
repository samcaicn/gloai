package glide.w_.a.b;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.six.common.bean.UserBean;
import glide.w_.a.d.d;
import glide.w_.a.m.i;

/* compiled from: AppConfigManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static boolean a = false;
    public static boolean b = false;
    public static boolean c = false;
    public static boolean d = false;
    public static boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f416f = false;
    public static boolean g = false;
    public static int h = 0;
    public static int i = 0;
    public static int j = 3;
    public static int k = 20;
    public static boolean l;

    public static boolean A() {
        return s() || q() || p() || r() || o();
    }

    public static boolean B() {
        UserBean j2 = j();
        return j2.getVipId() == 138 || j2.getVipId() == 141;
    }

    public static boolean C() {
        return "C1013".equals(glide.w_.a.m.c.n());
    }

    public static void D() {
        i.n("userToken");
        i.n("user_info");
        i.m("user_id", "");
        q.a.a.c.c().l(new d());
    }

    public static void E() {
        i.j("key_is_agree_protocol", true);
    }

    public static void F(int i2) {
        i.k("key_app_open_count_new", i2);
    }

    public static void G(String str) {
        i.m("key_app_audit", str);
    }

    public static void H(String str) {
        UserBean j2 = j();
        j2.setDiscountCode(str);
        i.m("user_info", new Gson().toJson(j2));
    }

    public static void I(String str) {
        i.m("equipmentToken", str);
    }

    public static void J(String str) {
        glide.w_.a.m.a.b("aaae", "id:" + str);
        i.m("live_user_id", str);
    }

    public static void K(String str) {
        UserBean j2 = j();
        j2.setPwd(str);
        i.m("user_info", new Gson().toJson(j2));
    }

    public static void L(int i2) {
        i.k("use_cdk", i2);
    }

    public static void M(String str) {
        i.m("user_id", str);
    }

    public static void N(UserBean userBean) {
        M(userBean.getId());
        i.m("user_info", new Gson().toJson(userBean));
    }

    public static void O(String str) {
        i.m("userToken", str);
    }

    public static int a() {
        return i.d("key_app_open_count_new", 0);
    }

    public static String b() {
        return i.i("key_app_audit", "");
    }

    public static String c() {
        return i.i("equipmentToken", "");
    }

    public static String d() {
        return "";
    }

    public static String e() {
        return i.h("live_user_id");
    }

    public static String f() {
        String phone = j().getPhone();
        if (TextUtils.isEmpty(phone) || phone.length() < 11) {
            return "";
        }
        return phone.substring(0, 3) + "****" + phone.substring(7, 11);
    }

    public static String g() {
        return j().getPhone();
    }

    public static int h() {
        return i.d("use_cdk", 0);
    }

    public static String i() {
        return i.i("user_id", "");
    }

    public static UserBean j() {
        String i2 = i.i("user_info", "");
        return !TextUtils.isEmpty(i2) ? (UserBean) new Gson().fromJson(i2, UserBean.class) : new UserBean();
    }

    public static String k() {
        return i.i("userToken", "");
    }

    public static boolean l() {
        return i.b("key_is_agree_protocol", false);
    }

    public static boolean m() {
        return "0".equals(b());
    }

    public static boolean n() {
        return !TextUtils.isEmpty(j().getPhone());
    }

    public static boolean o() {
        return j().getVipType2() == 6;
    }

    public static boolean p() {
        return j().getVipType2() == 1;
    }

    public static boolean q() {
        return j().getVipType2() == 5;
    }

    public static boolean r() {
        return j().getVipType2() == 3;
    }

    public static boolean s() {
        return j().getVipStatus() == 1 || m();
    }

    public static boolean t() {
        return j().getVipType2() == 4;
    }

    public static boolean u() {
        UserBean j2 = j();
        return j2.getVipId() == 139 || j2.getVipId() == 142;
    }

    public static boolean v() {
        UserBean j2 = j();
        return j2.getVipStatus() == 1 || j2.getVipType2() == 6 || j2.getVipType2() == 5 || j2.getVipType2() == 1;
    }

    public static boolean w() {
        return j().getVipStatus() == 1 || o();
    }

    public static boolean x() {
        return s() || q();
    }

    public static boolean y() {
        return s() || q() || p();
    }

    public static boolean z() {
        return s() || q() || p() || f416f || o();
    }
}
