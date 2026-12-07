package com.yunke.login;
public class m1 {
    private static com.yunke.common.net.entity.APPUser a;

    public m1()
    {
        return;
    }

    public static com.yunke.common.net.entity.APPUser a()
    {
        com.yunke.common.net.entity.APPUser v0_0 = com.yunke.login.m1.a;
        if (v0_0 == null) {
            v0_0 = new com.yunke.common.net.entity.APPUser();
        }
        return v0_0;
    }

    public static com.yunke.common.net.entity.APPUser b()
    {
        return com.yunke.login.m1.a;
    }

    public static void c(android.content.Context p3)
    {
        String v3_0 = com.yunke.common.utils.b0.a();
        com.yunke.login.m1.a = v3_0;
        if (v3_0 == null) {
            String v3_9 = com.yunke.common.utils.b0.h("LOGIN_CACHE", "");
            if (!android.text.TextUtils.isEmpty(v3_9)) {
                com.yunke.common.net.entity.APPUser v1_2 = new StringBuilder();
                v1_2.append("---当前mUser == null，去初始化一下-");
                v1_2.append(v3_9);
                com.yunke.util.j.c("Store", v1_2.toString());
                String v3_2 = ((com.yunke.common.net.entity.UserEntity) new com.google.gson.Gson().fromJson(v3_9, com.yunke.common.net.entity.UserEntity));
                if ((v3_2 != null) && ((!android.text.TextUtils.isEmpty(v3_2.getUserId())) && (!android.text.TextUtils.isEmpty(v3_2.getToken())))) {
                    com.yunke.common.net.entity.APPUser v1_11 = new com.yunke.common.net.entity.APPUser();
                    com.yunke.login.m1.a = v1_11;
                    v1_11.setUserId(v3_2.getUserId());
                    com.yunke.login.m1.a.setToken(v3_2.getToken());
                    if (!android.text.TextUtils.isEmpty(v3_2.getCompany())) {
                        com.yunke.login.m1.a.setCompany(v3_2.getCompany());
                    }
                }
            }
        }
        String v3_6 = new com.google.gson.Gson();
        com.yunke.common.i.h(((com.yunke.common.net.entity.UserEntity) v3_6.fromJson(v3_6.toJson(com.yunke.login.m1.a()), com.yunke.common.net.entity.UserEntity)));
        return;
    }

    public static void d(com.yunke.common.net.entity.APPUser p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("---setAPPUser--");
        com.yunke.util.GsonUtils v1_1 = com.yunke.util.GsonUtils.a;
        v0_1.append(v1_1.d(p3));
        com.yunke.util.j.c("Store", v0_1.toString());
        com.yunke.login.m1.a = p3;
        com.yunke.common.utils.b0.u(p3);
        com.yunke.common.utils.b0.s("LOGIN_CACHE", v1_1.d(p3));
        com.yunke.common.i.g(com.yunke.login.m1.a);
        return;
    }

    private static void e(android.app.Activity p2, boolean p3)
    {
        int v0 = com.yunke.login.y0.b();
        if (v0 == 1) {
            com.yunke.login.y0.a(p2, p3);
            return;
        } else {
            if (v0 == 2) {
                com.yunke.login.y0.h(p2, p3);
                return;
            } else {
                if (v0 == 3) {
                    com.yunke.login.y0.g(p2, p3);
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public static void f(android.app.Activity p1, int p2, boolean p3)
    {
        android.view.Window v2_0 = p1.getWindow();
        v2_0.clearFlags(201326592);
        v2_0.getDecorView().setSystemUiVisibility(1024);
        p1.getWindow().setStatusBarColor(0);
        com.yunke.login.m1.e(p1, p3);
        return;
    }
}
